<%@ page import="java.sql.*" %>
<%@ page import="java.io.*" %>

<%
    Connection conn = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.jdbc.Driver");
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sstore", "root", "");

        String query = "SELECT img FROM product WHERE id = ?";
        pstmt = conn.prepareStatement(query);
        pstmt.setInt(1, 23); // Replace 1 with the actual ID of the image you want to retrieve.
        rs = pstmt.executeQuery();

        if (rs.next()) {
            Blob blob = rs.getBlob("img");
            byte[] imageData = blob.getBytes(1, (int) blob.length());
            response.setContentType("image/png"); // Set the appropriate content type for your image
            OutputStream o = response.getOutputStream();
            o.write(imageData);
            o.flush();
            o.close();
        }

    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        if (rs != null) {
            rs.close();
        }
        if (pstmt != null) {
            pstmt.close();
        }
        if (conn != null) {
            conn.close();
        }
    }
%>
