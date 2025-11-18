import java.sql.*;

public class LoginValidation 
{
    public static boolean checkLogin(String email, String password) 
    {
        String url = "jdbc:mysql://localhost:3306/student_learning";
        String user = "root";
        String dbPassword = "3Priti";   

        boolean isValid = false;

        try 
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, dbPassword);
            System.out.println("Database Connected Successfully!");

            String query = "SELECT * FROM users WHERE email = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if(rs.next()) 
            {
                isValid = true;
            }

            con.close();
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }

        return isValid;
    }
}
