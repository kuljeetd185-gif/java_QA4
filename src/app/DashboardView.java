package app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class DashboardView {

    private BorderPane root;
    private TableView<Expense> table;

    public DashboardView(Stage stage) {

        root = new BorderPane();
        table = new TableView<>();

        Button add = new Button("Add Expense");
        Button del = new Button("Delete");
        Button refresh = new Button("Refresh");

        HBox top = new HBox(10, add, del, refresh);
        top.setPadding(new Insets(10));

        TableColumn<Expense, Integer> colId =
                new TableColumn<>("ID");

        colId.setCellValueFactory(e ->
            new javafx.beans.property.SimpleIntegerProperty(
                e.getValue().getId()
            ).asObject()
        );

        TableColumn<Expense, String> colCat =
                new TableColumn<>("Category");

        colCat.setCellValueFactory(e ->
            new javafx.beans.property.SimpleStringProperty(
                e.getValue().getCategory()
            )
        );

        TableColumn<Expense, Double> colAmt =
                new TableColumn<>("Amount");

        colAmt.setCellValueFactory(e ->
            new javafx.beans.property.SimpleDoubleProperty(
                e.getValue().getAmount()
            ).asObject()
        );

        table.getColumns().addAll(colId, colCat, colAmt);

        refreshTable();

        add.setOnAction(e ->
            new ExpenseFormView(stage)
        );

        del.setOnAction(e -> {

            Expense ex =
              table.getSelectionModel().getSelectedItem();

            if (ex != null) {

                ExpenseDAO.deleteExpense(ex.getId());
                refreshTable();
            }
        });

        refresh.setOnAction(e -> refreshTable());

        root.setTop(top);
        root.setCenter(table);
    }

    private void refreshTable() {

        ObservableList<Expense> data =
                FXCollections.observableArrayList();

        data.addAll(
            ExpenseDAO.getAllExpenses()
        );

        table.setItems(data);
    }

    public BorderPane getView() {
        return root;
    }
}
