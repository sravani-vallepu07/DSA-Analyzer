package database;

import model.DSAProblem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite:dsa_tracer.db";
    private Connection connection;

    // ✅ STATIC BLOCK TO LOAD JDBC DRIVER
    static {
        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println("✔ SQLite JDBC Driver Loaded");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ SQLite JDBC Driver not found");
        }
    }

    public DatabaseManager() {
        initializeDatabase();
    }

    private void initializeDatabase() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            createTables();
            System.out.println("✔ Database connected");
        } catch (SQLException e) {
            System.err.println("❌ Error initializing database: " + e.getMessage());
        }
    }

    private void createTables() {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS dsa_problems (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                description TEXT,
                difficulty TEXT,
                category TEXT,
                solution TEXT,
                time_complexity INTEGER,
                space_complexity INTEGER,
                status TEXT DEFAULT 'not-started',
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """;

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createTableSQL);
        } catch (SQLException e) {
            System.err.println("❌ Error creating tables: " + e.getMessage());
        }
    }

    public boolean insertProblem(DSAProblem problem) {
        String sql = """
            INSERT INTO dsa_problems
            (title, description, difficulty, category, solution,
             time_complexity, space_complexity, status)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, problem.getTitle());
            pstmt.setString(2, problem.getDescription());
            pstmt.setString(3, problem.getDifficulty());
            pstmt.setString(4, problem.getCategory());
            pstmt.setString(5, problem.getSolution());
            pstmt.setInt(6, problem.getTimeComplexity());
            pstmt.setInt(7, problem.getSpaceComplexity());
            pstmt.setString(8, problem.getStatus());

            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Error inserting problem: " + e.getMessage());
            return false;
        }
    }

    public List<DSAProblem> getAllProblems() {
        List<DSAProblem> problems = new ArrayList<>();
        String sql = "SELECT * FROM dsa_problems";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                DSAProblem problem = new DSAProblem();
                problem.setId(rs.getInt("id"));
                problem.setTitle(rs.getString("title"));
                problem.setDescription(rs.getString("description"));
                problem.setDifficulty(rs.getString("difficulty"));
                problem.setCategory(rs.getString("category"));
                problem.setSolution(rs.getString("solution"));
                problem.setTimeComplexity(rs.getInt("time_complexity"));
                problem.setSpaceComplexity(rs.getInt("space_complexity"));
                problem.setStatus(rs.getString("status"));

                problems.add(problem);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error retrieving problems: " + e.getMessage());
        }

        return problems;
    }

    public void close() {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println("❌ Error closing DB");
        }
    }
}
