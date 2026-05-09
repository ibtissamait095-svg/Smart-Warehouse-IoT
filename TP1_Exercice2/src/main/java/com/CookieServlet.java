package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/CookieServlet")
public class CookieServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        
        String langueChoisie = request.getParameter("langue");

       
        Cookie monCookie = new Cookie("ma_langue", langueChoisie);

       
        monCookie.setMaxAge(24 * 60 * 60);

        
        response.addCookie(monCookie);

        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Exercice 6 : Cookie créé !</h2>");
        out.println("<p>Le navigateur a enregistré votre préférence : <b>" + langueChoisie + "</b></p>");
        out.println("<a href='CheckCookieServlet'>Étape suivante : Lire le cookie</a>");
        out.println("</body></html>");
    }
}