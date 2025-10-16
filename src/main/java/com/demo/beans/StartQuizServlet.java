package com.demo.beans;



import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/StartQuizServlet")
public class StartQuizServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        response.getWriter().println("""
            <html>
                <head>
                    <title>Welcome to the Quiz</title>
                    <style>
                        body {
                            font-family: 'Segoe UI', Tahoma, sans-serif;
                            background: linear-gradient(120deg, #89f7fe, #66a6ff);
                            text-align: center;
                            padding-top: 100px;
                            color: #333;
                        }
                        .container {
                            background: white;
                            border-radius: 15px;
                            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
                            display: inline-block;
                            padding: 40px;
                            min-width: 400px;
                        }
                        h1 {
                            color: #0056b3;
                        }
                        button {
                            background-color: #007bff;
                            color: white;
                            border: none;
                            padding: 10px 20px;
                            border-radius: 8px;
                            cursor: pointer;
                            font-size: 16px;
                        }
                        button:hover {
                            background-color: #0056b3;
                        }
                    </style>
                </head>
                <body>
                    <div class='container'>
                        <h1>🎓 Welcome to the Quiz Portal</h1>
                        <p>Click below to begin your quiz!</p>
                        <form action='quiz.html' method='post'>
                            <button type='submit'>Start Quiz</button>
                        </form>
                    </div>
                </body>
            </html>
        """);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // handle POST same as GET (so both work)
        doGet(request, response);
    }
}
