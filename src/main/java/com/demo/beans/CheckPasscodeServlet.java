package com.demo.beans;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

//@WebServlet("/CheckPasscodeServlet")
public class CheckPasscodeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String passcode = request.getParameter("passcode");
        boolean isValid = false;

        String url = "jdbc:mysql://localhost:3306/quizdb";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM passcode WHERE code = ?");
            ps.setString(1, passcode.trim());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                isValid = true;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (isValid) {
            // ✅ Valid passcode → move to username entry page
            request.setAttribute("passcode", passcode);
            RequestDispatcher rd = request.getRequestDispatcher("welcome.html");
            rd.forward(request, response);
        } else {
            // ❌ Invalid passcode
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<script type='text/javascript'>");
            out.println("alert('Invalid Passcode!');");
            out.println("window.location.href='index.html';");
            out.println("</script>");
        }
    }
}
