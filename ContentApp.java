import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class ContentApp {

    private String title;
    private String url;

    public ContentApp(String title, String url) {
        this.title = title;
        this.url = url;
    }

    public void start(Stage primaryStage) {

        Label heading = new Label("Student Learning Platform - " + title);
        heading.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        String articleText = Content.getFormattedContent(url);

        TextFlow textFlow = new TextFlow(new Text(articleText));
        textFlow.setStyle("-fx-font-size: 14px; -fx-padding: 20;");

        ScrollPane scrollPane = new ScrollPane(textFlow);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent;");

        VBox layout = new VBox(15, heading, scrollPane);
        layout.setStyle("-fx-padding: 20; -fx-alignment: top-center;"
                + "-fx-background-color: linear-gradient(to bottom right, #74ebd5, #ACB6E5);");

        Scene scene = new Scene(layout, 900, 700);

        primaryStage.setScene(scene);
        primaryStage.setTitle(title);
        primaryStage.show();
    }
}
