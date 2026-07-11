import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class JdbcDemo {
    public static void main(String[] args)throws  Exception {
        Class.forName("com.mysql.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/java_demo?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "fx2105094975";
        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        String deleteSql = "DELETE FROM students WHERE name = '刘十'";
        stmt.executeUpdate(deleteSql);
        String sql = "select * from students";
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            String major = rs.getString("major");
            System.out.println(id + " | " + name + " | " + age + " | " + major);
        }
        rs.close();
        stmt.close();
        conn.close();
    }
}
