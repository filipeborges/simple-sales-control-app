package br.com.filipeborges.financial_balance.gui;

import br.com.filipeborges.financial_balance.business.model.FinancialBalance;
import br.com.filipeborges.financial_balance.business.model.IncomingOutcoming;
import br.com.filipeborges.financial_balance.business.model.IncomingOutcomingType;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Circle;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class MainController {
    public Label currentMonthLabel;
    public TableView<IncomingOutcoming> incomingTableView;
    public Label incomingTotalLabel;
    public TableView<IncomingOutcoming> outcomingTableView;
    public Label outcomingTotalLabel;
    public Label monthTotalLabel;
    public Button newIncomingOutcomingBtn;
    public GridPane loadingGridPane;
    public Circle loadingCircle1;
    public Circle loadingCircle2;
    public Circle loadingCircle3;
    public Circle loadingCircle4;

    private FinancialBalance financialBalance;

    public void initialize() {
        createMockFinancialBalance();
        setTableViewData();
        setCurrentMonthLabel();
        setAmountLabels();
    }

    private void refresh() {
        setCurrentMonthLabel();
        setAmountLabels();
    }

    private void createMockFinancialBalance() {
        var financialBalance = new FinancialBalance();
        List.of(
                IncomingOutcoming.builder().name("Name 1").date(LocalDate.now()).amount(BigDecimal.valueOf(23.54d)).type(IncomingOutcomingType.INCOMING).build(),
                IncomingOutcoming.builder().name("Name 2").date(LocalDate.now()).amount(BigDecimal.TEN).type(IncomingOutcomingType.OUTCOMING).build(),
                IncomingOutcoming.builder().name("Name 3").date(LocalDate.now()).amount(BigDecimal.TEN).type(IncomingOutcomingType.INCOMING).build(),
                IncomingOutcoming.builder().name("Name 4").date(LocalDate.now()).amount(BigDecimal.valueOf(23.01d)).type(IncomingOutcomingType.OUTCOMING).build(),
                IncomingOutcoming.builder().name("Name 5").date(LocalDate.now()).amount(BigDecimal.valueOf(23.00d)).type(IncomingOutcomingType.INCOMING).build(),
                IncomingOutcoming.builder().name("Name 6").date(LocalDate.now()).amount(BigDecimal.TEN).type(IncomingOutcomingType.OUTCOMING).build()
        ).forEach(financialBalance::addIncomingOutcoming);

        this.financialBalance = financialBalance;
    }

    private TableColumn<IncomingOutcoming, ?>[] getTableColumns() {
        TableColumn<IncomingOutcoming, String> nameColumn = new TableColumn<>("Nome");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<IncomingOutcoming, LocalDate> dateColumn = new TableColumn<>("Data");
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));

        TableColumn<IncomingOutcoming, LocalDate> amountColumn = new TableColumn<>("Valor");
        amountColumn.setCellValueFactory(new PropertyValueFactory<>("amount"));

        return new TableColumn[] { nameColumn, dateColumn, amountColumn };
    }

    private void setTableViewData() {
        incomingTableView.setItems(
                new FilteredList<>(
                        (ObservableList<IncomingOutcoming>) financialBalance.getMonthListIncomingOutcoming(),
                        IncomingOutcoming::isIncoming
                )
        );
        incomingTableView.getColumns().setAll(getTableColumns());

        outcomingTableView.setItems(
                new FilteredList<>(
                        (ObservableList<IncomingOutcoming>) financialBalance.getMonthListIncomingOutcoming(),
                        IncomingOutcoming::isOutcoming
                )
        );
        outcomingTableView.getColumns().setAll(getTableColumns());
    }

    private void setCurrentMonthLabel() {
        currentMonthLabel.setText("Janeiro/2026");
    }

    private void setAmountLabels() {
        incomingTotalLabel.setText(financialBalance.getMonthTotalIncoming().toString());
        outcomingTotalLabel.setText(financialBalance.getMonthTotalOutComing().toString());
        monthTotalLabel.setText(financialBalance.getMonthTotal().toString());
    }

    public void showLoading() {
        loadingGridPane.setVisible(true);
        AppContext.getBean(ExecutorService.class).submit(this::animate);
    }

    public void hideLoading() {
        loadingGridPane.setVisible(false);
    }

    private void animate() {
        short i = 1;
        try {
            while (loadingGridPane.isVisible()) {
                updateLoadingCircles(buildCircleConfig(i));
                Thread.sleep(250L);
                if (++i > 4) i = 1;
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private double[] buildCircleConfig(short i) {
        return new double[] {
                1d/i * (1 <= i ? 1d : 0d),
                2d/i * (2 <= i ? 1d : 0d),
                3d/i * (3 <= i ? 1d : 0d),
                4d/i * (4 <= i ? 1d : 0d)
        };
    }

    private void updateLoadingCircles(double[] opacity) {
        Platform.runLater(() -> {
            loadingCircle1.setOpacity(opacity[0]);
            loadingCircle2.setOpacity(opacity[1]);
            loadingCircle3.setOpacity(opacity[2]);
            loadingCircle4.setOpacity(opacity[3]);
        });
    }

}
