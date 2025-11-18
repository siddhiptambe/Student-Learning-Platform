import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class ContentWindow {

    public static void open(String courseName, String apiURL) {
        Stage stage = new Stage();
        stage.setTitle(courseName + " Content");

        Label title = new Label(courseName);
        title.setFont(Font.font("Arial", 24));
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #2B32B2;");

        String articleText = Content.getFormattedContent(apiURL);

        TextFlow textFlow = new TextFlow();
        textFlow.setLineSpacing(6);
        textFlow.setPadding(new Insets(15));

        for (String line : articleText.split("\n")) 
        {
            Text t = new Text(line + "\n");
            if (line.startsWith("===")) 
            {          
                t.setFont(Font.font("Arial", 20));
                t.setStyle("-fx-font-weight: bold; -fx-fill: #1A237E;");
            } 
            else if (line.startsWith("--")) 
            {     
                t.setFont(Font.font("Arial", 18));
                t.setStyle("-fx-font-weight: bold; -fx-fill: #3949AB;");
            } 
            else if (line.startsWith("•")) 
            {      
                t.setFont(Font.font("Arial", 16));
                t.setStyle("-fx-font-weight: bold; -fx-fill: #5C6BC0;");
            } 
            else 
            {
                t.setFont(Font.font("Arial", 14));
            }
            textFlow.getChildren().add(t);
        }

        ScrollPane scrollPane = new ScrollPane(textFlow);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent;");

        VBox root = new VBox(15, title, scrollPane);
        root.setPadding(new Insets(20));
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #E0EAFC, #CFDEF3);" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(three-pass-box, #0000004D;"
        );

        Scene scene = new Scene(root, 900, 600);
        stage.setScene(scene);
        stage.show();
    }
}
