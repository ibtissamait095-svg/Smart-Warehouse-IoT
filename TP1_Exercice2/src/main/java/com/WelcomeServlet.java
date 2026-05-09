package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        
        String nom = (session != null) ? (String) session.getAttribute("nom_stocke") : null;

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        if (nom != null) {
            out.println("<h1>Bienvenue à nouveau, " + nom + " !</h1>");
            out.println("<p>L'Exercice 5 est réussi : la session fonctionne.</p>");
        } else {
            out.println("<h1 style='color:red;'>Erreur : Je ne vous reconnais pas.</h1>");
            out.println("<a href='exercice5.html'>Retourner au formulaire</a>");
        }
        out.println("</body></html>");
    }
}
