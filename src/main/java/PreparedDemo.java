import java.sql.*;

public class PreparedDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/java_demo?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "fx2105094975";

        // 使用 try-with-resources 自动关闭资源
        String insertSql = "INSERT INTO students (name, age, major) VALUES (?, ?, ?)";
        String querySql = "SELECT * FROM students WHERE age > ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement insertStmt = conn.prepareStatement(insertSql);
             PreparedStatement queryStmt = conn.prepareStatement(querySql)) {

            // ----- 插入数据 -----
            insertStmt.setString(1, "刘十");
            insertStmt.setInt(2, 22);
            insertStmt.setString(3, "信息安全");
            int affected = insertStmt.executeUpdate();
            System.out.println("插入影响行数：" + affected);

            // ----- 查询数据 -----
            queryStmt.setInt(1, 20);  // 查询年龄大于20的学生
            ResultSet rs = queryStmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String major = rs.getString("major");
                System.out.println(id + " | " + name + " | " + age + " | " + major);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}