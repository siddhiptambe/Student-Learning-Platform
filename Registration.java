import java.sql.*;

public class Registration 
{
    public static boolean insertUser(String name, String email, String password, String course, int year) 
    {
        String url = "jdbc:mysql://localhost:3306/student_learning";
        String user = "root";
        String dbPassword = "3Priti";  

        boolean success = false;

        try 
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, dbPassword);
            System.out.println("Connected to Database!");

            String query = "INSERT INTO users (name, email, password, course, year) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, course);
            ps.setInt(5, year);

            int rows = ps.executeUpdate();
            if(rows > 0) 
            {
                success = true;
            }

            con.close();
        } 
        catch(SQLIntegrityConstraintViolationException e) 
        {
            System.out.println("Email already exists in the database.");
        } 
        catch(Exception e) 
        {
            e.printStackTrace();
        }

        return success;
    }
}
