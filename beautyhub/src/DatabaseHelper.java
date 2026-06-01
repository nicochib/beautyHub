import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelper {
    
    private static final String DB_URL = "jdbc:sqlite:beautyhub.db";
    public static Connection connect() {
        try {
            return DriverManager.getConnection(DB_URL);
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }

    public static void initialiseDatabase() {
        String createMembersTable = """
        CREATE TABLE  IF NOT EXISTS members (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            firstName TEXT NOT NULL,
            lastName TEXT NOT NULL,
            email TEXT NOT NULL UNIQUE, 
            address TEXT,
            password TEXT NOT NULL
            );
            """;
            try (Connection conn = connect();
                 Statement stmt = conn.createStatement()) {
                stmt.execute(createMembersTable);
                System.out.println("database ready." );
            }  catch (SQLException e) {
                System.out.println("Error creating table: " + e.getMessage());
            }
    }
    public static void saveMember (Member member) {
        String sql = "INSERT INTO members (firstName, lastName, email, address, password) VALUES (?,?,?,?,?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, member.getFirstName());
            pstmt.setString(1, member.getLastName());
            pstmt.setString(1, member.getEmail());
            pstmt.setString(1, member.getAddress());
            pstmt.setString(1, member.getPassword());
            pstmt.executeUpdate();
        }  catch (SQLException e) {
            System.out.println("Error saving member: " + e.getMessage());
        }
    }

    public static java.util.List<Member> loadMembers() {
        java.util.List<Member> members = new java.util.ArrayList<>();
        String sql = "SELECT * FROM members";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement(); 
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()){
                Member m = new Member(
                    rs.getString("FirstName"),
                    rs.getString("LastName"),
                    rs.getString("Email"),
                    rs.getString("Address"),
                    rs.getString("Password")
                );
                members.add(m);
            }
        } catch (SQLException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }

        return members;
    }
}
