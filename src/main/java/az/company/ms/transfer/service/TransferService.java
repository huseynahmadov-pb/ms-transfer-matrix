package az.company.ms.transfer.service;

import az.company.ms.transfer.client.CardClient;
import az.company.ms.transfer.dao.entity.TransferEntity;
import az.company.ms.transfer.dao.repository.TransferRepository;
import az.company.ms.transfer.exception.TransferException;
import az.company.ms.transfer.mapper.TransferMapper;
import az.company.ms.transfer.model.dto.CardDto;
import az.company.ms.transfer.model.dto.UpdateCardDto;
import az.company.ms.transfer.model.enums.CardStatus;
import az.company.ms.transfer.model.enums.TransferStatus;
import az.company.ms.transfer.model.request.CreateTransferRequest;
import az.company.ms.transfer.util.CardUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransferService {
    private final TransferRepository transferRepository;
    private final CardClient cardClient;

    public void createTransfer(CreateTransferRequest request) {
        log.info("ActionLog.createTransfer.start senderCard: {} receiverCard: {} amount: {} currency: {}",
                CardUtil.maskPan(request.getSenderCard()),
                CardUtil.maskPan(request.getReceiverCard()),
                request.getAmount(),
                request.getCurrency());

        request.setAmount(
                request.getAmount()
                        .multiply(BigDecimal.valueOf(request.getCurrency().getExchangeRate()))
        );


        CardDto senderCard = cardClient.getCardInfo(request.getSenderCard());
        if (senderCard.getMonthlyLimit().compareTo(request.getAmount()) < 0) {
            request.setAmount(request.getAmount().multiply(BigDecimal.valueOf(1.01)));
        }

        CardDto receiverCard = cardClient.getCardInfo(request.getReceiverCard());

        validateTransferRequest(senderCard, receiverCard, request);
        TransferEntity entity = TransferMapper.toEntity(request);

        try {
            cardClient.updateCardInfo(
                    UpdateCardDto.builder()
                            .cardNumber(senderCard.getNumber())
                            .balance(senderCard.getBalance().subtract(request.getAmount()))
                            .monthlyLimit(senderCard.getMonthlyLimit().subtract(request.getAmount()))
                            .build()

            );

            cardClient.updateCardInfo(
                    UpdateCardDto.builder()
                            .cardNumber(receiverCard.getNumber())
                            .balance(receiverCard.getBalance().add(request.getAmount()))
                            .build()
            );
            entity.setStatus(TransferStatus.SUCCESS);
        } catch (Exception exception) {
            log.error("ActionLog.createTransfer.error updatingCardInfo senderCard: {} receiverCard: {}",
                    CardUtil.maskPan(request.getSenderCard()),
                    CardUtil.maskPan(request.getReceiverCard()), exception);
            entity.setStatus(TransferStatus.FAILED);
        }

        transferRepository.save(entity);

        log.info("ActionLog.createTransfer.end senderCard: {} receiverCard: {}",
                CardUtil.maskPan(request.getSenderCard()),
                CardUtil.maskPan(request.getReceiverCard()));

    }

    private void validateTransferRequest(CardDto senderCard,
                                         CardDto receiverCard,
                                         CreateTransferRequest request) {
        if (senderCard.getBalance().compareTo(request.getAmount()) < 0) {
            log.error("ActionLog.createTransfer.error Insufficient Funds senderCard: {}",
                    CardUtil.maskPan(request.getSenderCard()));
            throw new TransferException("Insufficient funds on card: " + request.getSenderCard());
        }

        if (senderCard.getStatus() != CardStatus.ACTIVE) {
            log.error("ActionLog.createTransfer.error Card Not Active senderCard: {}",
                    CardUtil.maskPan(request.getSenderCard()));
            throw new TransferException("Card is not active: " + request.getSenderCard());
        }

        if (receiverCard.getStatus() != CardStatus.ACTIVE) {
            log.error("ActionLog.createTransfer.error Card Not Active receiverCard: {}",
                    CardUtil.maskPan(request.getReceiverCard()));
            throw new TransferException("Card is not active: " + request.getReceiverCard());
        }
    }
}
