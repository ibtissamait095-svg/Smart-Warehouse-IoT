package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; // Très important !
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/SessionServlet")
public class SessionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        
        String nomSaisi = request.getParameter("nom_user");

        
        HttpSession session = request.getSession();

        
        session.setAttribute("nom_stocke", nomSaisi);

       
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h3>Étape 1 : Nom enregistré en session !</h3>");
        out.println("<p>Bonjour " + nomSaisi + ", le serveur vous a mémorisé.</p>");
        out.println("<br><a href='WelcomeServlet'>Étape 2 : Vérifier la mémoire (Page de bienvenue)</a>");
        out.println("</body></html>");
    }
}