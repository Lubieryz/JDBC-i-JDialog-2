import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:serwis.db";

    public static void initialize() {

        String sql = """
                CREATE TABLE IF NOT EXISTS zgloszenia (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    sprzet TEXT NOT NULL,
                    koszt_naprawy REAL NOT NULL
                )
                """;

        try (
                Connection conn = DriverManager.getConnection(URL);
                Statement stmt = conn.createStatement()
        ) {

            stmt.execute(sql);

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    public static Connection connect() throws SQLException {

        return DriverManager.getConnection(URL);
    }

    public static void addRepair(String sprzet, double koszt)
            throws SQLException {

        String sql = """
                INSERT INTO zgloszenia(sprzet, koszt_naprawy)
                VALUES (?, ?)
                """;

        try (
                Connection conn = connect();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, sprzet);
            ps.setDouble(2, koszt);

            ps.executeUpdate();
        }
    }

    public static List<Object[]> getAllRepairs()
            throws SQLException {

        List<Object[]> repairs = new ArrayList<>();

        String sql = """
                SELECT *
                FROM zgloszenia
                ORDER BY id
                """;

        try (
                Connection conn = connect();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                repairs.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("sprzet"),
                        rs.getDouble("koszt_naprawy")
                });
            }
        }

        return repairs;
    }
}