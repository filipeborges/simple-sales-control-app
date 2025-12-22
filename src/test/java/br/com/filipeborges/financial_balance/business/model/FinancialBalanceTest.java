package br.com.filipeborges.financial_balance.business.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FinancialBalanceTest {
    @Test
    void monthBalanceDefault() {
        var financialBalance = new FinancialBalance();

        assertEquals(BigDecimal.ZERO, financialBalance.getMonthTotal());
        assertEquals(BigDecimal.ZERO, financialBalance.getMonthTotalIncoming());
        assertEquals(BigDecimal.ZERO, financialBalance.getMonthTotalOutComing());
        assertTrue(financialBalance.getMonthListIncoming().isEmpty());
        assertTrue(financialBalance.getMonthListOutcoming().isEmpty());
        assertTrue(financialBalance.getMonthListIncomingOutcoming().isEmpty());
    }

    @Test
    void dailyBalanceDefault() {
        var date = LocalDate.now();
        var financialBalance = new FinancialBalance();

        assertEquals(BigDecimal.ZERO, financialBalance.getDailyTotal(date));
        assertEquals(BigDecimal.ZERO, financialBalance.getDailyTotalIncoming(date));
        assertEquals(BigDecimal.ZERO, financialBalance.getDailyTotalOutcoming(date));
        assertTrue(financialBalance.getDailyListIncomingOutcoming(date).isEmpty());
        assertTrue(financialBalance.getDailyListOutcoming(date).isEmpty());
        assertTrue(financialBalance.getDailyListIncoming(date).isEmpty());
    }

    @Test
    void addIncomingOutcoming() {
        var date1 = LocalDate.now();
        var date2 = LocalDate.now().minusDays(1L);

        var incoming = IncomingOutcoming.builder()
                .amount(BigDecimal.TEN)
                .name("incoming 1")
                .type(IncomingOutcomingType.INCOMING)
                .date(date2)
                .build();

        var outcoming = IncomingOutcoming.builder()
                .amount(BigDecimal.TWO)
                .name("outcoming 1")
                .type(IncomingOutcomingType.OUTCOMING)
                .date(date2)
                .build();

        var incoming2 = IncomingOutcoming.builder()
                .amount(BigDecimal.ONE)
                .name("incoming 2")
                .type(IncomingOutcomingType.INCOMING)
                .date(date1)
                .build();

        var outcoming2 = IncomingOutcoming.builder()
                .amount(BigDecimal.valueOf(5L))
                .name("outcoming 2")
                .type(IncomingOutcomingType.OUTCOMING)
                .date(date1)
                .build();

        var financialBalance = new FinancialBalance();

        financialBalance.addIncomingOutcoming(incoming);
        financialBalance.addIncomingOutcoming(incoming2);
        financialBalance.addIncomingOutcoming(outcoming);
        financialBalance.addIncomingOutcoming(outcoming2);

        assertEquals(BigDecimal.valueOf(4L), financialBalance.getMonthTotal());
        assertEquals(BigDecimal.valueOf(11L), financialBalance.getMonthTotalIncoming());
        assertEquals(BigDecimal.valueOf(7L), financialBalance.getMonthTotalOutComing());
        assertEquals(4, financialBalance.getMonthListIncomingOutcoming().size());
        assertTrue(financialBalance.getMonthListIncomingOutcoming().contains(incoming));
        assertTrue(financialBalance.getMonthListIncomingOutcoming().contains(incoming2));
        assertTrue(financialBalance.getMonthListIncomingOutcoming().contains(outcoming));
        assertTrue(financialBalance.getMonthListIncomingOutcoming().contains(outcoming2));
        assertEquals(2, financialBalance.getMonthListIncoming().size());
        assertTrue(financialBalance.getMonthListIncoming().contains(incoming));
        assertTrue(financialBalance.getMonthListIncoming().contains(incoming2));
        assertEquals(2, financialBalance.getMonthListOutcoming().size());
        assertTrue(financialBalance.getMonthListOutcoming().contains(outcoming));
        assertTrue(financialBalance.getMonthListOutcoming().contains(outcoming2));

        assertEquals(BigDecimal.valueOf(8L), financialBalance.getDailyTotal(date2));
        assertEquals(BigDecimal.TEN, financialBalance.getDailyTotalIncoming(date2));
        assertEquals(BigDecimal.TWO, financialBalance.getDailyTotalOutcoming(date2));
        assertEquals(2, financialBalance.getDailyListIncomingOutcoming(date2).size());
        assertTrue(financialBalance.getDailyListIncomingOutcoming(date2).contains(incoming));
        assertTrue(financialBalance.getDailyListIncomingOutcoming(date2).contains(outcoming));
        assertEquals(1, financialBalance.getDailyListIncoming(date2).size());
        assertTrue(financialBalance.getDailyListIncoming(date2).contains(incoming));
        assertEquals(1, financialBalance.getDailyListOutcoming(date2).size());
        assertTrue(financialBalance.getDailyListOutcoming(date2).contains(outcoming));

        assertEquals(BigDecimal.valueOf(-4L), financialBalance.getDailyTotal(date1));
        assertEquals(BigDecimal.ONE, financialBalance.getDailyTotalIncoming(date1));
        assertEquals(BigDecimal.valueOf(5L), financialBalance.getDailyTotalOutcoming(date1));
        assertEquals(2, financialBalance.getDailyListIncomingOutcoming(date1).size());
        assertTrue(financialBalance.getDailyListIncomingOutcoming(date1).contains(incoming2));
        assertTrue(financialBalance.getDailyListIncomingOutcoming(date1).contains(outcoming2));
        assertEquals(1, financialBalance.getDailyListIncoming(date1).size());
        assertTrue(financialBalance.getDailyListIncoming(date1).contains(incoming2));
        assertEquals(1, financialBalance.getDailyListOutcoming(date1).size());
        assertTrue(financialBalance.getDailyListOutcoming(date1).contains(outcoming2));
    }
}
