package br.com.filipeborges.financial_balance.business.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@EqualsAndHashCode
@ToString
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class IncomingOutcoming {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "inc_out_generator")
    @SequenceGenerator(name = "inc_out_generator", sequenceName = "INCOMING_OUTCOMING_SEQ", allocationSize = 1)
    private Long id;
    private String name;
    @Column(name = "datetime")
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
