package com.tp;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet pour l'Exercice 1 : Récupération et affichage de paramètres
 */
public class HelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Récupération des paramètres "name" et "age" de l'URL
        String name = request.getParameter("name");
        String age = request.getParameter("age");

        // 2. Configuration de la réponse
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        // 3. Affichage du message demandé
        out.println("<html><body>");
        if (name != null && age != null) {
            out.println("<h1>Hello " + name + ", you are " + age + " years old.</h1>");
        } else {
            out.println("<h1>Erreur : paramètres manquants dans l'URL.</h1>");
        }
        out.println("</body></html>");
    }
}