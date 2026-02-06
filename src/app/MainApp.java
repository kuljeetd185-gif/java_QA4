package app;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class MainApp extends Application {


@Override
public void start(Stage stage) {


LoginView login = new LoginView(stage);


Scene scene = new Scene(login.getView(), 400, 300);
stage.setTitle("Expense Tracker");
stage.setScene(scene);
stage.show();
}


public static void main(String[] args) {
launch();
}
}