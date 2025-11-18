import java.util.List;

public class Question {

    private int id;
    private String questionText;
    private List<String> options;
    private String correctOption;

    public Question(int id, String questionText, List<String> options, String correctOption) 
    {
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    public String getQuestionText() 
    {
        return questionText;
    }

    public List<String> getOptions() 
    {
        return options;
    }

    public String getCorrectOptionText() 
    {
        return correctOption;
    }
}

