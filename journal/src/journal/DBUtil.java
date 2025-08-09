package journal1;

import java.sql.*;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/journaldb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "sql452";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Validates user credentials and returns the user's role.
     * @param username The username to validate.
     * @param password The password to validate.
     * @return The user's role (e.g., "admin", "user") if login is successful, otherwise null.
     */
    public static String validateLoginAndGetRole(String username, String password) {
        String query = "SELECT role FROM users WHERE username = ? AND password = ?";
        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("role"); // Return the user's role
            }
            return null; // Invalid credentials
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
