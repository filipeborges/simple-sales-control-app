package br.com.filipeborges.financial_balance.business.model;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@EqualsAndHashCode
@ToString
@Builder
public class IncomingOutcoming {
    private String name;
    private LocalDate date;
    private BigDecimal amount;
    private IncomingOutcomingType type;

    public boolean isIncoming() {
        return IncomingOutcomingType.INCOMING == type;
    }

    public boolean isOutcoming() {
        return IncomingOutcomingType.OUTCOMING == type;
    }
}
