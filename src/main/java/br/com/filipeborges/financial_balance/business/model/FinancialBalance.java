package br.com.filipeborges.financial_balance.business.model;

import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@EqualsAndHashCode
@ToString
public class FinancialBalance {
    private final Balance monthBalance;
    private final Map<LocalDate, Balance> dailyBalance;

    public FinancialBalance() {
        this.monthBalance = new Balance();
        this.dailyBalance = new HashMap<>();
    }

    public BigDecimal getMonthTotal() {
        return monthBalance.getTotal();
    }

    public BigDecimal getMonthTotalIncoming() {
        return monthBalance.getTotalIncoming();
    }

    public BigDecimal getMonthTotalOutComing() {
        return monthBalance.getTotalOutcoming();
    }

    public List<IncomingOutcoming> getMonthListIncomingOutcoming() {
        return monthBalance.getListIncomingOutcoming();
    }

    public List<IncomingOutcoming> getMonthListIncoming() {
        return monthBalance.getListIncomingOutcoming()
                .stream()
                .filter(IncomingOutcoming::isIncoming)
                .toList();
    }

    public List<IncomingOutcoming> getMonthListOutcoming() {
        return monthBalance.getListIncomingOutcoming()
                .stream()
                .filter(IncomingOutcoming::isOutcoming)
                .toList();
    }

    public BigDecimal getDailyTotal(LocalDate date) {
        return dailyBalance.containsKey(date) ? dailyBalance.get(date).getTotal() : BigDecimal.ZERO;
    }

    public BigDecimal getDailyTotalIncoming(LocalDate date) {
        return dailyBalance.containsKey(date) ? dailyBalance.get(date).getTotalIncoming() : BigDecimal.ZERO;
    }

    public BigDecimal getDailyTotalOutcoming(LocalDate date) {
        return dailyBalance.containsKey(date) ? dailyBalance.get(date).getTotalOutcoming() : BigDecimal.ZERO;
    }

    public List<IncomingOutcoming> getDailyListIncomingOutcoming(LocalDate date) {
        return dailyBalance.containsKey(date) ? dailyBalance.get(date).getListIncomingOutcoming() : List.of();
    }

    public List<IncomingOutcoming> getDailyListIncoming(LocalDate date) {
        return dailyBalance.containsKey(date)
                ? dailyBalance.get(date).getListIncomingOutcoming()
                    .stream()
                    .filter(IncomingOutcoming::isIncoming)
                    .toList()
                : List.of();
    }

    public List<IncomingOutcoming> getDailyListOutcoming(LocalDate date) {
        return dailyBalance.containsKey(date)
                ? dailyBalance.get(date).getListIncomingOutcoming()
                    .stream()
                    .filter(IncomingOutcoming::isOutcoming)
                    .toList()
                : List.of();
    }

    public void addIncomingOutcoming(IncomingOutcoming incomingOutcoming) {
        dailyBalance.computeIfAbsent(incomingOutcoming.getDate(), date -> new Balance())
                .addIncomingOutcoming(incomingOutcoming);
        monthBalance.addIncomingOutcoming(incomingOutcoming);
    }
}
