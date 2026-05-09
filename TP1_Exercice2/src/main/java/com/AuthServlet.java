package com;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/AuthServlet")
public class AuthServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String code = request.getParameter("code_secret");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        if ("admin123".equals(code)) {
            
            RequestDispatcher rd = request.getRequestDispatcher("SuccessServlet");
            rd.forward(request, response);
        } else {
            
            out.println("<h3 style='color:red;'>Code incorrect !</h3>");
            RequestDispatcher rd = request.getRequestDispatcher("exercice7.html");
            rd.include(request, response);
        }
    }
}