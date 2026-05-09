package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/FormServlet") 
public class FormServlet extends HttpServlet {

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
       
        String nom = request.getParameter("name_user");
        String email = request.getParameter("email_user");
        String age = request.getParameter("age_user");

     
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        
        out.println("<html><body>");
        out.println("<h1>Confirmation de l'Exercice 3</h1>");
        out.println("<p>Merci <b>" + nom + "</b>, votre inscription est réussie.</p>");
        out.println("<p>Un email de confirmation a été envoyé à : " + email + "</p>");
        out.println("<p>Âge enregistré : " + age + " ans</p>");
        out.println("<br><a href='exercice3.html'>Retour</a>");
        out.println("</body></html>");
    }
}