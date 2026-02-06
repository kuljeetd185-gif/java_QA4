package app;


import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;


public class LoginView {


private VBox root = new VBox(10);


public LoginView(Stage stage) {


TextField user = new TextField();
PasswordField pass = new PasswordField();
Button login = new Button("Login");


user.setPromptText("Username");
pass.setPromptText("Password");


login.setOnAction(e -> {
DashboardView dash = new DashboardView(stage);
stage.setScene(new Scene(dash.getView(), 700, 500));
});


root.getChildren().addAll(new Label("Login"), user, pass, login);
root.setAlignment(Pos.CENTER);
}


public VBox getView() {
return root;
}
}