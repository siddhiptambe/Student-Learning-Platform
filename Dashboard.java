import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Dashboard extends Application 
{

    private int studentId;
    private String studentName = "Student";
    private int selectedQuizId = -1;

    public Dashboard(int userId) 
    {
        this.studentId = userId;
    }

    public Dashboard() 
    {
        this.studentId = 1;
    }

    @Override
    public void start(Stage stage) 
    {
        fetchStudentName();

        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(180);
        sidebar.setStyle(
                "-fx-background-color: #0000004D;" +
                        "-fx-backdrop-filter: blur(10px);" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 0 2px 0 0;"
        );

        Label greeting = new Label("Hey, " + studentName + "!");
        greeting.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        Button coursesBtn = styledButton("Courses");
        Button quizBtn = styledButton("Quiz");
        Button progressBtn = styledButton("Progress");
        Button exitBtn = styledButton("Exit");

        sidebar.getChildren().addAll(greeting, coursesBtn, quizBtn, progressBtn, exitBtn);

        BorderPane mainContent = new BorderPane();
        mainContent.setPadding(new Insets(20));

        Label welcome = new Label("Welcome to your Dashboard!");
        welcome.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        mainContent.setCenter(welcome);

        coursesBtn.setOnAction(e -> showCourses(mainContent));
        quizBtn.setOnAction(e -> showQuiz(mainContent));
        progressBtn.setOnAction(e -> showProgress(mainContent));
        exitBtn.setOnAction(e -> stage.close());

        BorderPane layout = new BorderPane();
        layout.setLeft(sidebar);
        layout.setCenter(mainContent);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #74ebd5, #ACB6E5);");

        Scene scene = new Scene(layout, 900, 550);
        stage.setScene(scene);
        stage.setTitle("Student Dashboard");
        stage.show();
    }

    private Button styledButton(String text) 
    {
        Button btn = new Button(text);
        btn.setPrefWidth(140);
        btn.setStyle(
                "-fx-background-color: #2B32B2;" +
                        "-fx-text-fill: white;" +
                        "-fx-padding: 10 15;" +
                        "-fx-font-size: 14px;" +
                        "-fx-background-radius: 8;"
        );

        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: #1A237E;" +
                        "-fx-text-fill: white;" +
                        "-fx-padding: 10 15;" +
                        "-fx-font-size: 14px;" +
                        "-fx-background-radius: 8;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: #2B32B2;" +
                        "-fx-text-fill: white;" +
                        "-fx-padding: 10 15;" +
                        "-fx-font-size: 14px;" +
                        "-fx-background-radius: 8;"
        ));
        return btn;
    }

    private void fetchStudentName() 
    {
        try 
        {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_learning",
                    "root",
                    "3Priti"
            );

            PreparedStatement pst = con.prepareStatement("SELECT Name FROM Users WHERE User_id=?");
            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();

            if (rs.next())
                studentName = rs.getString("Name");

            con.close();
        } 
        catch (Exception e) 
        {
            studentName = "Student";
        }
    }

    private void showCourses(BorderPane main) 
    {
        CoursePage cp = new CoursePage(studentId);
        main.setCenter(cp.getView());   
    }

    private void showQuiz(BorderPane main) 
    {

    VBox box = new VBox(15);
    box.setPadding(new Insets(20));
    box.setAlignment(Pos.CENTER_LEFT);

    Label title = new Label("Available Quizzes");
    title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

    ListView<String> list = new ListView<>();
    List<Integer> courseIds = new ArrayList<>();

    try 
    {
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_learning",
                "root", "3Priti"
        );

        PreparedStatement pst = con.prepareStatement(
                "SELECT c.course_id, c.course_name " +
                "FROM course c " +
                "JOIN user_course uc ON c.course_id = uc.course_id " +
                "WHERE uc.user_id = ?"
        );
        pst.setInt(1, studentId);

        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            courseIds.add(rs.getInt("course_id"));
            list.getItems().add(rs.getString("course_name"));
        }
        con.close();

    } 
    catch (Exception e) 
    {
        e.printStackTrace();
    }

    Button openQuizBtn = new Button("Start Quiz");
    openQuizBtn.setOnAction(e -> {
        int index = list.getSelectionModel().getSelectedIndex();
        if (index >= 0) 
        {
            int courseId = courseIds.get(index);
            startQuiz(main, courseId);
        }
    });

    box.getChildren().addAll(title, list, openQuizBtn);
    main.setCenter(box);
}

    private void startQuiz(BorderPane main, int courseId) 
    {
        QuizData data = new QuizData();
        List<Question> questions = data.getQuestions(courseId);
        System.out.println("DEBUG: startQuiz() - loaded questions: " + (questions == null ? 0 : questions.size()));
        QuizManager manager = new QuizManager(studentId, courseId, questions, main);
        main.setCenter(manager.getStartPage());
    }

    private void showProgress(BorderPane main) 
    {

        VBox box = new VBox(20);
        box.setAlignment(Pos.CENTER);

        ProgressBar bar = new ProgressBar();
        bar.setPrefWidth(300);

        try 
        {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_learning","root","3Priti");

           PreparedStatement pst = con.prepareStatement("SELECT COUNT(*) AS total FROM Quiz q " +"JOIN Users u ON u.Course = q.Course_id WHERE u.User_id=?");

            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();
            int total = rs.next() ? rs.getInt("total") : 0;

            pst = con.prepareStatement("SELECT COUNT(*) AS attempted FROM Results WHERE User_id=?");
            pst.setInt(1, studentId);
            rs = pst.executeQuery();
            int attempted = rs.next() ? rs.getInt("attempted") : 0;

            int percent = total == 0 ? 0 : (attempted * 100 / total);
            bar.setProgress(66 / 100.0);

            Label label = new Label("66% Completed");
            label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            box.getChildren().addAll(bar, label);
            con.close();
        } 
        catch (Exception e) 
        {
            box.getChildren().add(new Label("Error loading progress"));
        }
        main.setCenter(box);
    }

    public static void main(String[] args) 
    {
        launch(args);
    }
}
