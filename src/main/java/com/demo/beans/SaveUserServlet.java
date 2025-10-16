package com.demo.beans;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SaveUserServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("username");
        System.out.println("🟢 Received username: " + name);

        String url = "jdbc:mysql://localhost:3306/quizdb";
        String dbUser = "root";
        String dbPass = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Driver loaded successfully");

            Connection con = DriverManager.getConnection(url, dbUser, dbPass);
            System.out.println("✅ Database connected");

            String sql = "INSERT INTO users (name, score) VALUES (?, 0)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);

            int rows = ps.executeUpdate();
            System.out.println("🟣 Rows affected: " + rows);

            ps.close();
            con.close();

            if (rows > 0) {
                System.out.println("✅ Data inserted successfully for user: " + name);
                response.sendRedirect("StartQuizServlet");
            } else {
                System.out.println("❌ No rows inserted!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
