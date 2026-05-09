package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/CheckCookieServlet")
public class CheckCookieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
       
        Cookie[] cookies = request.getCookies();
        String langueTrouvee = "Inconnue";

       
        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("ma_langue")) {
                    langueTrouvee = c.getValue();
                    break;
                }
            }
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Lecture du Cookie</h1>");
        out.println("<p>Votre langue enregistrée est : <b>" + langueTrouvee + "</b></p>");
        out.println("<br><a href='exercice6.html'>Retour</a>");
        out.println("</body></html>");
    }
}