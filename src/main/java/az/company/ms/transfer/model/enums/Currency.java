package az.company.ms.transfer.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Currency {
    AZN(1.0),
    USD(1.72),
    EUR(2.01);

    private final Double exchangeRate;
}
