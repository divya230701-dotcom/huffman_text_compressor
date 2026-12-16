
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HistoryManager {

    // 1. Save compression record
    public void saveCompression(
            String originalText,
            String compressedData,
            int originalSize,
            int compressedSize) {

        String sql = "INSERT INTO compression_history "
                + "(original_text, compressed_data, original_size, compressed_size) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, originalText);
            ps.setString(2, compressedData);
            ps.setInt(3, originalSize);
            ps.setInt(4, compressedSize);

            ps.executeUpdate();

            System.out.println("Compression history saved successfully!");

        } catch (SQLException e) {
            System.out.println("Could not save compression history.");
            e.printStackTrace();
        }
    }

    // 2. Display all compression records
    public void viewHistory() {

        String sql = "SELECT * FROM compression_history ORDER BY id DESC";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== COMPRESSION HISTORY ==========");

            while (rs.next()) {
                System.out.println("\nRecord ID: " + rs.getInt("id"));
                System.out.println("Original Text: "
                        + rs.getString("original_text"));
                System.out.println("Compressed Data: "
                        + rs.getString("compressed_data"));
                System.out.println("Original Size: "
                        + rs.getInt("original_size") + " bits");
                System.out.println("Compressed Size: "
                        + rs.getInt("compressed_size") + " bits");
                System.out.println("Date: "
                        + rs.getTimestamp("compression_date"));
                System.out.println("-----------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Could not retrieve history.");
            e.printStackTrace();
        }
    }

    // 3. Delete a compression record
    public void deleteHistory(int id) {

        String sql = "DELETE FROM compression_history WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Record deleted successfully!");
            } else {
                System.out.println("Record ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Could not delete record.");
            e.printStackTrace();
        }
    }

// 4. Search compression history by ID
public void searchHistory(int id) {

    String sql = "SELECT * FROM compression_history WHERE id = ?";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("\n========== SEARCH RESULT ==========");
                System.out.println("Record ID: " + rs.getInt("id"));
                System.out.println("Original Text: " + rs.getString("original_text"));
                System.out.println("Compressed Data: " + rs.getString("compressed_data"));
                System.out.println("Original Size: " + rs.getInt("original_size") + " bits");
                System.out.println("Compressed Size: " + rs.getInt("compressed_size") + " bits");
                System.out.println("Date: " + rs.getTimestamp("compression_date"));

            } else {

                System.out.println("Record not found!");

            }
        }

    } catch (SQLException e) {
        System.out.println("Search failed!");
        e.printStackTrace();
    }
}

}
