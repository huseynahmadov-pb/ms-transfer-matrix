package az.company.ms.transfer.model.request;

import az.company.ms.transfer.model.enums.Currency;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateTransferRequest {
    private String senderCard;
    private String receiverCard;
    private BigDecimal amount;
    private Currency currency;
}
