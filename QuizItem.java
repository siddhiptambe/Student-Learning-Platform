public class QuizItem 
{
    private int quizId;
    private String quizName; 

    public QuizItem(int quizId, String quizName) 
    {
        this.quizId = quizId;
        this.quizName = quizName;
    }

    public int getQuizId() 
    {
        return quizId;
    }

    public String getQuizName() 
    {
        return quizName;
    }

    @Override
    public String toString() 
    {
        return quizName; 
    }
}
