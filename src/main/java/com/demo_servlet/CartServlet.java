package com.demo_servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.sql.*;

public class CartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = (String) request.getParameter("id");

        // Establishing the database connection
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sstore", "root", "");

            // Retrieving product details from the database based on the ID
            String selectSql = "SELECT p_name, details, price FROM product WHERE id = ?";
            PreparedStatement selectStmt = conn.prepareStatement(selectSql);
            selectStmt.setString(1, id);
            ResultSet rs = selectStmt.executeQuery();

            // Inserting retrieved product details into the 'cart' table
            if (rs.next()) {
                String p_name = rs.getString("p_name");
                String details = rs.getString("details");
                String price = rs.getString("price");
                
                response.setContentType("text/html");
                response.getWriter().println("<html><body>");
            	response.getWriter().println("<h1>"+p_name+" is add to cart</h1>");

                // Insert the retrieved details into the 'cart' table
                String insertSql = "INSERT INTO cart (id, p_name, details, price) VALUES (?,?, ?, ?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                insertStmt.setString(1, id);
                insertStmt.setString(2, p_name);
                insertStmt.setString(3, details);
                insertStmt.setString(4, price);

                int i = insertStmt.executeUpdate();
                System.out.println(i);
                
                if(i >= 0) {
                	response.getWriter().println(i);
                }
            }
            // Close the connections and statements
            rs.close();
            selectStmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
