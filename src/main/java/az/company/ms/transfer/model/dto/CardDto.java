package az.company.ms.transfer.model.dto;

import az.company.ms.transfer.model.enums.CardStatus;
import az.company.ms.transfer.model.enums.Currency;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardDto {
    private String number;
    private String holderName;
    private String relatedCif;
    private LocalDate expiryDate;
    private String cvv;
    private BigDecimal balance;
    private Currency currency;
    private BigDecimal monthlyLimit;
    private CardStatus status;
}
