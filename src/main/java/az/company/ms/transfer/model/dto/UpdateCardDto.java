package az.company.ms.transfer.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCardDto {
    private String cardNumber;
    private BigDecimal balance;
    private String pin;
    private BigDecimal monthlyLimit;
}
