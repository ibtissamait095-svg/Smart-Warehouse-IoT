package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ValidationServlet")
public class ValidationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        
        String nom = request.getParameter("nom_user");
        String email = request.getParameter("email_user");
        String ageStr = request.getParameter("age_user");

        
        String erreurs = "";

        
        if (nom == null || nom.trim().isEmpty()) {
            erreurs += "<li>Le nom est obligatoire.</li>";
        }

        
        if (email == null || !email.contains("@") || !email.contains(".")) {
            erreurs += "<li>L'email n'est pas valide (doit contenir @ et un point).</li>";
        }

        
        try {
            int age = Integer.parseInt(ageStr);
            if (age <= 0 || age > 120) {
                erreurs += "<li>L'âge doit être entre 1 et 120 ans.</li>";
            }
        } catch (NumberFormatException e) {
            erreurs += "<li>L'âge doit être un nombre entier.</li>";
        }

        
        out.println("<html><body>");
        if (!erreurs.isEmpty()) {
            
            out.println("<h2 style='color:red;'>Oups ! Il y a des erreurs :</h2>");
            out.println("<ul>" + erreurs + "</ul>");
            out.println("<a href='exercice4.html'>Réessayer</a>");
        } else {
            
            out.println("<h2 style='color:green;'>Félicitations !</h2>");
            out.println("<p>Les données de <b>" + nom + "</b> sont valides et prêtes à être enregistrées.</p>");
        }
        out.println("</body></html>");
    }
}