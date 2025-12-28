import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RetrieveImageFromDatabase {
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // Establish the database connection
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sstore", "root", "");

            // Retrieve the image from the database
            String query = "SELECT img FROM product WHERE id = ?";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, 1); // Replace yourID with the actual ID of the image you want to retrieve.
            rs = pstmt.executeQuery();

            if (rs.next()) {
                // Get the BLOB data and process it as needed
                Blob blob = rs.getBlob("img");
                byte[] imageData = blob.getBytes(1, (int) blob.length());
                // Process the image data here (e.g., save it to a file, display it, etc.)
                // Example: You can write the byte array to a file
                FileOutputStream fos = new FileOutputStream("retrieved_image.png");
                fos.write(imageData);
                fos.close();
                System.out.println("Image retrieved successfully.");
            } else {
                System.out.println("Image not found for the given ID.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close all resources
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
