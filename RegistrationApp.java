import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RegistrationApp extends Application 
{

    public static StackPane getRegistrationPage(Stage primaryStage) 
    {

        Label title = new Label("Create Your Account");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #0D47A1;");

        TextField nameField = styledTextField("Full Name");
        TextField emailField = styledTextField("Email");
        PasswordField passwordField = styledPassword("Password");
        TextField courseField = styledTextField("Course (e.g., BTech)");
        TextField yearField = styledTextField("Year (e.g., 2)");

        Label messageLabel = new Label();

        Button registerBtn = new Button("Register");
        registerBtn.setStyle("-fx-background-color: #1E88E5;-fx-text-fill: white;-fx-font-weight: bold;-fx-background-radius: 10;-fx-padding: 10 80;");

        registerBtn.setOnMouseEntered(e -> registerBtn.setStyle(
                "-fx-background-color: #1565C0;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 10 80;"
        ));
        registerBtn.setOnMouseExited(e -> registerBtn.setStyle(
                "-fx-background-color: #1E88E5;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 10;" +
                "-fx-padding: 10 80;"
        ));

        registerBtn.setOnAction(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();
            String course = courseField.getText();
            String yearText = yearField.getText();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || course.isEmpty() || yearText.isEmpty()) 
            {
                messageLabel.setText("Please fill all fields.");
                messageLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            int year;
            try 
            {
                year = Integer.parseInt(yearText);
            } 
            catch (NumberFormatException ex) 
            {
                messageLabel.setText("Year must be a number.");
                messageLabel.setStyle("-fx-text-fill: red;");
                return;
            }

            boolean success = Registration.insertUser(name, email, password, course, year);

            if (success) 
            {
                messageLabel.setText("Registration successful! You can now log in.");
                messageLabel.setStyle("-fx-text-fill: green;");
            } 
            else 
            {
                messageLabel.setText("Registration failed. Email may already exist.");
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        });

        Hyperlink backLink = new Hyperlink("Already registered? Login");
        backLink.setStyle("-fx-text-fill: #0D47A1; -fx-font-weight: bold;");

        backLink.setOnAction(e -> {
            Scene loginScene = new Scene(LoginApp.getLoginPage(primaryStage), 430, 420);
            primaryStage.setScene(loginScene);
        });

        VBox layout = new VBox(12, title, nameField, emailField, passwordField, courseField, yearField, registerBtn, backLink, messageLabel);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));
        layout.setStyle("-fx-font-size: 14px;");

        StackPane root = new StackPane(layout);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #b2fff1ff, #cfd6f7ff);");

        return root;
    }

    private static TextField styledTextField(String prompt) 
    {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle(
                "-fx-pref-width: 260px;" +
                "-fx-padding: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;" +
                "-fx-background-color: white;" +
                "-fx-border-color: #90A4AE;"
        );
        return tf;
    }

    private static PasswordField styledPassword(String prompt) 
    {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.setStyle(
                "-fx-pref-width: 260px;" +
                "-fx-padding: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;" +
                "-fx-background-color: white;" +
                "-fx-border-color: #90A4AE;"
        );
        return pf;
    }

    @Override
    public void start(Stage primaryStage) 
    {
        primaryStage.setScene(new Scene(getRegistrationPage(primaryStage), 430, 420));
        primaryStage.show();
    }

    public static void main(String[] args) 
    {
        launch(args);
    }
}
