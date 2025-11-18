import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class CourseManager 
{

    private final CourseDAO courseDAO = new CourseDAO();

    public List<Course> getAllCourses() 
    {
    List<Course> list = new ArrayList<>();
    try 
    {
        Connection con = courseDAO.getConnection(); // or define getConnection() here
        PreparedStatement pst = con.prepareStatement(
            "SELECT Course_id, Course_name, API_URL FROM Course"
        );
        ResultSet rs = pst.executeQuery();
        while (rs.next()) 
        {
            list.add(new Course(
                rs.getInt("Course_id"),
                rs.getString("Course_name"),
                rs.getString("API_URL")
            ));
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
