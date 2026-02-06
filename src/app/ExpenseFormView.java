package app;


import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;


import java.time.LocalDate;


public class ExpenseFormView {


public ExpenseFormView(Stage stage) {


VBox root = new VBox(10);
root.setPadding(new Insets(15));


DatePicker date = new DatePicker(LocalDate.now());
TextField cat = new TextField();
TextField amt = new TextField();
TextField desc = new TextField();


Button save = new Button("Save");


cat.setPromptText("Category");
amt.setPromptText("Amount");
desc.setPromptText("Description");


save.setOnAction(e -> {
ExpenseDAO.addExpense(
date.getValue(),
cat.getText(),
Double.parseDouble(amt.getText()),
desc.getText()
);


DashboardView dash = new DashboardView(stage);
stage.setScene(new Scene(dash.getView(), 700, 500));
});


root.getChildren().addAll(date, cat, amt, desc, save);


stage.setScene(new Scene(root, 400, 350));
}
}
