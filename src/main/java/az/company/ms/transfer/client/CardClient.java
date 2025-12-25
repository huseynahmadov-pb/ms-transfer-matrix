package az.company.ms.transfer.client;

import az.company.ms.transfer.model.dto.CardDto;
import az.company.ms.transfer.model.dto.UpdateCardDto;
import az.company.ms.transfer.util.CardUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
@Slf4j
public class CardClient {
    private final RestTemplate restTemplate;
    @Value("${client.urls.ms-card}")
    private String baseUrl;
    private final ObjectMapper objectMapper;

    public CardDto getCardInfo(String pan) {
        log.info("ActionLog.getCardInfo.start pan: {}", CardUtil.maskPan(pan));
        var response = restTemplate.getForObject(baseUrl + "/{pan}", CardDto.class, pan);
        if (response == null) {
            log.error("ActionLog.getCardInfo.error Card not found pan: {}", CardUtil.maskPan(pan));
            throw new IllegalArgumentException("Card not found for pan: " + pan);
        }

        log.info("ActionLog.getCardInfo.end pan: {}", CardUtil.maskPan(pan));
        return response;
    }

    public void updateCardInfo(UpdateCardDto cardDto) {
        log.info("ActionLog.updateCardInfo.start pan: {}", CardUtil.maskPan(cardDto.getCardNumber()));
        restTemplate.put(baseUrl, cardDto);
        log.info("ActionLog.updateCardInfo.end pan: {}", CardUtil.maskPan(cardDto.getCardNumber()));
    }
}
