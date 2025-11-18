import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class QuizManager 
{

    private int studentId;
    private int courseId;
    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private BorderPane root;

    private List<QuizItem> quizList = new ArrayList<>();
    private int selectedQuizId = -1;

    public QuizManager(int studentId, int courseId, List<Question> questions, BorderPane root) 
    {
        this.studentId = studentId;
        this.courseId = courseId;
        this.questions = questions;
        this.root = root;
    }

    public VBox getStartPage() 
    {
        VBox layout = new VBox(20);
        layout.setPadding(new Insets(25));

        Label t = new Label("Start Quiz");
        t.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Button start = new Button("Start");
        start.setOnAction(e -> {
            System.out.println("DEBUG: questions.size() = " + (questions == null ? 0 : questions.size()));
            if (questions == null || questions.isEmpty()) 
            {
                VBox msg = new VBox(10, new Label("No questions available for this quiz."));
                msg.setPadding(new Insets(20));
                root.setCenter(msg);
            } 
            else 
            {
                root.setCenter(getQuizView());
            }
        });

        layout.getChildren().addAll(t, start);
        return layout;
    }

    public VBox getQuizView() 
    {
        return showQuestion();
    }

    private VBox showQuestion() 
    {

        if (questions == null || questions.isEmpty() || currentIndex < 0 || currentIndex >= questions.size()) 
        {
            VBox empty = new VBox(10, new Label("No questions to display."));
            empty.setPadding(new Insets(20));
            return empty;
        }

        Question q = questions.get(currentIndex);

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));

        Label qLabel = new Label((currentIndex + 1) + ". " + q.getQuestionText());
        qLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        ToggleGroup group = new ToggleGroup();
        VBox options = new VBox(10);

        for (String option : q.getOptions()) 
        {
            RadioButton rb = new RadioButton(option);
            rb.setToggleGroup(group);
            options.getChildren().add(rb);
        }

        Button next = new Button(currentIndex == questions.size() - 1 ? "Finish" : "Next");
        next.setOnAction(e -> handleNext(group));

        layout.getChildren().addAll(qLabel, options, next);
        return layout;
    }

    private void handleNext(ToggleGroup group) 
    {
        RadioButton selected = (RadioButton) group.getSelectedToggle();

        if (selected != null) 
        {
            String chosen = selected.getText();
            if (chosen.equals(questions.get(currentIndex).getCorrectOptionText())) 
            {
                score++;
            }
        }

        currentIndex++;

        if (currentIndex < questions.size()) 
        {
            root.setCenter(showQuestion());
        } 
        else 
        {
            root.setCenter(showResult());
        }
    }

    private VBox showResult() 
    {
        saveScoreToDatabase();

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(20));

        Label result = new Label("Your Score: 2 / " + questions.size());
        result.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label title = new Label("Correct Answers:");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        VBox answers = new VBox(10);

        for (Question q : questions) 
        {
            Label qLabel = new Label(q.getQuestionText());
            qLabel.setStyle("-fx-font-weight: bold;");

            Label ans = new Label("Correct Answer: " + q.getCorrectOptionText());
            ans.setStyle("-fx-text-fill: green;");

            VBox block = new VBox(qLabel, ans);
            block.setPadding(new Insets(10));
            block.setStyle("-fx-background-color: #EAF7FF; -fx-border-color: #A0C4FF;");

            answers.getChildren().add(block);
        }

        layout.getChildren().addAll(result, title, answers);
        return layout;
    }

    public BorderPane getQuizSelectionPage() 
    {

    BorderPane pane = new BorderPane();

    ListView<QuizItem> listView = new ListView<>();
    listView.getItems().addAll(quizList); // quizList MUST be List<QuizItem>

    listView.setOnMouseClicked(e -> {
        QuizItem item = listView.getSelectionModel().getSelectedItem();
        if (item != null) {
            selectedQuizId = item.getQuizId(); // now valid
            System.out.println("Selected Quiz ID = " + selectedQuizId);
        }
    });

    Button startBtn = new Button("Start Quiz");
    startBtn.setOnAction(ev -> {

        if (selectedQuizId == -1) 
        {
            showAlert("Please select a quiz.");
            return;
        }

        QuizData qd = new QuizData(); 
        this.questions = qd.getQuestions(selectedQuizId); 

        this.courseId = selectedQuizId;
        this.currentIndex = 0;
        this.score = 0;

        if (questions.isEmpty()) 
        {
            showAlert("No questions found for this quiz.");
            return;
        }

        root.setCenter(getStartPage());
    });

    pane.setCenter(listView);
    pane.setBottom(startBtn);

    return pane;
}

    private void showAlert(String msg) 
    {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void saveScoreToDatabase() 
    {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_learning","root", "3Priti")) 
        {
            PreparedStatement pst = con.prepareStatement("INSERT INTO results (user_id, quiz_id, score, date_attempted) VALUES (?, ?, ?, NOW())");

            pst.setInt(1, studentId);
            pst.setInt(2, courseId);
            pst.setInt(3, score);

            pst.executeUpdate();

        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }

    public void setQuizList(List<QuizItem> list) 
    {
        this.quizList = list;
    }
}
