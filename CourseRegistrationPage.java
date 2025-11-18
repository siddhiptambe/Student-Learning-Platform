import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.sql.*;

public class CourseRegistrationPage 
{
    public static void open(Course course, int studentId) 
    {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Register for Course");

        Label msg = new Label("Do you want to register for: " + course.getName() + "?");
        msg.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Button yesBtn = new Button("Yes");
        Button noBtn = new Button("No");

        yesBtn.setOnAction(e -> {
            registerCourse(studentId, course.getId());
            popup.close();
        });

        noBtn.setOnAction(e -> popup.close());

        HBox buttons = new HBox(20, yesBtn, noBtn);
        buttons.setAlignment(Pos.CENTER);

        VBox layout = new VBox(20, msg, buttons);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        popup.setScene(new Scene(layout, 350, 150));
        popup.showAndWait();
    }

    private static void registerCourse(int studentId, int courseId) 
    {
    try 
    {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_learning",
                "root",
                "3Priti"
        );

        PreparedStatement check = con.prepareStatement("SELECT * FROM User_Course WHERE User_Id=? AND Course_Id=?");
        check.setInt(1, studentId);
        check.setInt(2, courseId);
        ResultSet rs = check.executeQuery();
        if (!rs.next()) 
        { 
            PreparedStatement pst = con.prepareStatement("INSERT INTO User_Course(User_Id, Course_Id) VALUES (?, ?)");
            pst.setInt(1, studentId);
            pst.setInt(2, courseId);
            pst.executeUpdate();
        }
        con.close();
    } 
    catch (Exception e) 
    {
        e.printStackTrace();
    }
}
}
