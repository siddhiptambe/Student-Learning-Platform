import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginApp extends Application 
{
    @Override
    public void start(Stage primaryStage) 
    {
        Scene scene = new Scene(getLoginPage(primaryStage), 430, 420);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Login - Student Learning Platform");
        primaryStage.show();
    }

    public static StackPane getLoginPage(Stage primaryStage) 
    {
        Label title = new Label("Student Learning Platform");
        title.setStyle("-fx-font-size: 26px;-fx-font-weight: bold;-fx-text-fill: #0D47A1;");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setStyle(
                "-fx-pref-width: 260px;" +
                "-fx-padding: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;" +
                "-fx-background-color: white;" +
                "-fx-border-color: #90A4AE;"
        );

        PasswordField passField = new PasswordField();
        passField.setPromptText("Enter your password");
        passField.setStyle(
                "-fx-pref-width: 260px;" +
                "-fx-padding: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;" +
                "-fx-background-color: white;" +
                "-fx-border-color: #90A4AE;"
        );

        Label messageLabel = new Label();

        Button loginBtn = new Button("Login");
        loginBtn.setStyle(
                "-fx-background-color: #1E88E5;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 10 80;"
        );

        loginBtn.setOnMouseEntered(e -> loginBtn.setStyle(
                "-fx-background-color: #1565C0;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 10 80;"
        ));
        loginBtn.setOnMouseExited(e -> loginBtn.setStyle(
                "-fx-background-color: #1E88E5;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 10 80;"
        ));

        loginBtn.setOnAction(e -> {
            String email = emailField.getText();
            String password = passField.getText();

            if (email.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please fill in all fields.");
                messageLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            try 
            {
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/student_learning",
                        "root",
                        "3Priti"
                );

                PreparedStatement pst = con.prepareStatement(
                        "SELECT User_id, Name FROM Users WHERE Email=? AND Password=?"
                );
                pst.setString(1, email);
                pst.setString(2, password);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) 
                {
                    int loggedInUserId = rs.getInt("User_id");
                    String loggedInUserName = rs.getString("Name");

                    Dashboard dashboard = new Dashboard(loggedInUserId);
                    dashboard.start(primaryStage);
                } 
                else 
                {
                    messageLabel.setText("Invalid email or password!");
                    messageLabel.setStyle("-fx-text-fill: red;");
                }

                con.close();
            } 
            catch (Exception ex) 
            {
                ex.printStackTrace();
                messageLabel.setText("Error connecting to database.");
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        });

        Hyperlink registerLink = new Hyperlink("Not registered? Register here");
        registerLink.setStyle("-fx-text-fill: #0D47A1; -fx-font-size: 13px;");

        registerLink.setOnAction(e -> {
            Scene regScene = new Scene(RegistrationApp.getRegistrationPage(primaryStage), 430, 420);
            primaryStage.setScene(regScene);
        });

        VBox layout = new VBox(12, title, emailField, passField, loginBtn, messageLabel, registerLink);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));
        layout.setStyle("-fx-font-size: 14px;");

        StackPane root = new StackPane(layout);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #b2fff1ff, #cfd6f7ff);");

        return root;
    }

    public static void main(String[] args) 
    {
        launch(args);
    }
}
