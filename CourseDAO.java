import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO 
{
    public Connection getConnection() throws Exception 
    {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_learning",
            "root",
            "3Priti"
        );
    }

    public List<Course> getAllCourses() 
    {
        List<Course> list = new ArrayList<>();

        try 
        {
            Connection con = getConnection();
            PreparedStatement pst = con.prepareStatement(
                "SELECT Course_id, Course_name, API_URL FROM Course"
            );

            ResultSet rs = pst.executeQuery();

            while (rs.next()) 
            {
                list.add(
                    new Course(
                        rs.getInt("Course_id"),
                        rs.getString("Course_name"),
                        rs.getString("API_URL")
                    )
                );
            }

            con.close();
        }
        catch (Exception e) 
        {
            e.printStackTrace();
        }

        return list;
    }
}
