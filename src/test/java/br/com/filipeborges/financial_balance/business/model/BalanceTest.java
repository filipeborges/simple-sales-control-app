package br.com.filipeborges.financial_balance.business.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BalanceTest {
    @Test
    void balanceDefault() {
        var balance = new Balance();

        assertEquals(BigDecimal.ZERO, balance.getTotal());
        assertEquals(BigDecimal.ZERO, balance.getTotalIncoming());
        assertEquals(BigDecimal.ZERO, balance.getTotalOutcoming());
        assertTrue(balance.getListIncomingOutcoming().isEmpty());
    }

    @Test
    void addIncomingOutcoming() {
        var incoming = IncomingOutcoming.builder()
                .amount(BigDecimal.TEN)
                .name("incoming 1")
                .type(IncomingOutcomingType.INCOMING)
                .date(LocalDate.now().minusDays(1L))
                .build();

        var outcoming = IncomingOutcoming.builder()
                .amount(BigDecimal.valueOf(2L))
                .name("outcoming 1")
                .type(IncomingOutcomingType.OUTCOMING)
                .date(LocalDate.now().minusDays(1L))
                .build();

        var balance = new Balance();
        balance.addIncomingOutcoming(incoming);
        balance.addIncomingOutcoming(outcoming);

        assertEquals(BigDecimal.valueOf(8L), balance.getTotal());
        assertEquals(BigDecimal.valueOf(2L), balance.getTotalOutcoming());
        assertEquals(BigDecimal.TEN, balance.getTotalIncoming());
        assertEquals(2, balance.getListIncomingOutcoming().size());
        assertEquals(
                incoming,
                balance.getListIncomingOutcoming().stream().filter(IncomingOutcoming::isIncoming).findFirst().get()
        );
        assertEquals(
                outcoming,
                balance.getListIncomingOutcoming().stream().filter(IncomingOutcoming::isOutcoming).findFirst().get()
        );
    }

    @Test
    void addIncomingOutcoming2() {
        var incoming = IncomingOutcoming.builder()
                .amount(BigDecimal.ONE)
                .name("incoming 1")
                .type(IncomingOutcomingType.INCOMING)
                .date(LocalDate.now().minusDays(1L))
                .build();

        var outcoming = IncomingOutcoming.builder()
                .amount(BigDecimal.valueOf(2L))
                .name("outcoming 1")
                .type(IncomingOutcomingType.OUTCOMING)
                .date(LocalDate.now().minusDays(1L))
                .build();

        var outcoming2 = IncomingOutcoming.builder()
                .amount(BigDecimal.valueOf(3L))
                .name("outcoming 2")
                .type(IncomingOutcomingType.OUTCOMING)
                .date(LocalDate.now())
                .build();

        var balance = new Balance();
        balance.addIncomingOutcoming(incoming);
        balance.addIncomingOutcoming(outcoming);
        balance.addIncomingOutcoming(outcoming2);

        assertEquals(BigDecimal.valueOf(-4L), balance.getTotal());
        assertEquals(BigDecimal.valueOf(5L), balance.getTotalOutcoming());
        assertEquals(BigDecimal.ONE, balance.getTotalIncoming());
        assertEquals(3, balance.getListIncomingOutcoming().size());
        assertEquals(
                incoming,
                balance.getListIncomingOutcoming().stream().filter(IncomingOutcoming::isIncoming).findFirst().get()
        );
        balance.getListIncomingOutcoming().stream().filter(IncomingOutcoming::isOutcoming).forEach(incomingOutcoming -> {
            assertTrue(
                    incomingOutcoming.equals(outcoming) || incomingOutcoming.equals(outcoming2)
            );
        });
    }

    @Test
    void addIncomingOutcoming3() {
        var incoming = IncomingOutcoming.builder()
                .amount(BigDecimal.TEN)
                .name("incoming 1")
                .type(IncomingOutcomingType.INCOMING)
                .date(LocalDate.now().minusDays(1L))
                .build();

        var outcoming = IncomingOutcoming.builder()
                .amount(BigDecimal.TEN)
                .name("outcoming 1")
                .type(IncomingOutcomingType.OUTCOMING)
                .date(LocalDate.now())
                .build();

        var balance = new Balance();
        balance.addIncomingOutcoming(incoming);
        balance.addIncomingOutcoming(outcoming);

        assertEquals(BigDecimal.ZERO, balance.getTotal());
        assertEquals(BigDecimal.TEN, balance.getTotalOutcoming());
        assertEquals(BigDecimal.TEN, balance.getTotalIncoming());
        assertEquals(2, balance.getListIncomingOutcoming().size());
        assertEquals(
                incoming,
                balance.getListIncomingOutcoming().stream().filter(IncomingOutcoming::isIncoming).findFirst().get()
        );
        assertEquals(
                outcoming,
                balance.getListIncomingOutcoming().stream().filter(IncomingOutcoming::isOutcoming).findFirst().get()
        );
    }
}
