package br.com.filipeborges.financial_balance.business.model;

import javafx.collections.FXCollections;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter(AccessLevel.PACKAGE)
@EqualsAndHashCode
@ToString
@Setter(AccessLevel.PACKAGE)
public class Balance {
    private BigDecimal total;
    private BigDecimal totalIncoming;
    private BigDecimal totalOutcoming;
    private List<IncomingOutcoming> listIncomingOutcoming;

    Balance() {
        total = BigDecimal.ZERO;
        totalIncoming = BigDecimal.ZERO;
        totalOutcoming = BigDecimal.ZERO;
        listIncomingOutcoming = FXCollections.observableArrayList();
    }

    void addIncomingOutcoming(IncomingOutcoming incomingOutcoming) {
        listIncomingOutcoming.add(incomingOutcoming);
        refreshAmounts();
    }

    private void refreshAmounts() {
        refreshTotal();
        refreshTotalIncoming();
        refreshTotalOutcoming();
    }

    private void refreshTotal() {
        var incoming = listIncomingOutcoming.stream()
                .filter(IncomingOutcoming::isIncoming)
                .map(IncomingOutcoming::getAmount)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        var outcoming = listIncomingOutcoming.stream()
                .filter(IncomingOutcoming::isOutcoming)
                .map(IncomingOutcoming::getAmount)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO)
                .negate();

        total = incoming.add(outcoming);
    }

    private void refreshTotalIncoming() {
        totalIncoming = listIncomingOutcoming.stream()
                .filter(IncomingOutcoming::isIncoming)
                .map(IncomingOutcoming::getAmount)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
    }

    private void refreshTotalOutcoming() {
        totalOutcoming = listIncomingOutcoming.stream()
                .filter(IncomingOutcoming::isOutcoming)
                .map(IncomingOutcoming::getAmount)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);
    }
}
