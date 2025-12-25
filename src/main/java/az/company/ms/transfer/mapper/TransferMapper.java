package az.company.ms.transfer.mapper;

import az.company.ms.transfer.dao.entity.TransferEntity;
import az.company.ms.transfer.model.enums.TransferStatus;
import az.company.ms.transfer.model.request.CreateTransferRequest;

public class TransferMapper {
    public static TransferEntity toEntity(CreateTransferRequest request) {
        return TransferEntity.builder()
                .senderCard(request.getSenderCard())
                .receiverCard(request.getReceiverCard())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status(TransferStatus.PENDING)
                .build();
    }
}
