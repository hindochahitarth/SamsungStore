package com.demo_servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.sql.*;

public class viewcart extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sstore", "root", "");

            // Retrieving all products from the 'cart' table
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM cart");

            // Displaying the retrieved products
            response.getWriter().println("<html><body>");
            response.getWriter().println("<h2>Products in Cart</h2>");
            response.getWriter().println("<table border=1>");
            response.getWriter().println("<tr><th>Product Name</th><th>Details</th><th>Price</th><th>Action</th></tr>");
            while (rs.next()) {
                String p_name = rs.getString("p_name");
                String details = rs.getString("details");
                int id = rs.getInt("id");
                String price = rs.getString("price");
                out.println("<tr><td>" + p_name + "</td><td>" + details + "</td><td>" + price + "</td><td><a href='delete?id=" + id + "'>Delete</a></td></tr>");
            }
            response.getWriter().println("</table>");
            response.getWriter().println("</body></html>");

            // Close the connections and statements
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

}
