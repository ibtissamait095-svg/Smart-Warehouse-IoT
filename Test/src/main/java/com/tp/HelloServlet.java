package com.tp;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class HelloServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Résultat du TP</title></head>");
        out.println("<body>");
        out.println("<h1>Réponse de la Servlet</h1>");
        
        if (name != null && age != null) {
            out.println("<p>Hello <b>" + name + "</b>, you are <b>" + age + "</b> years old.</p>");
        } else {
            out.println("<p>Veuillez remplir le formulaire pour voir les données.</p>");
        }
        
        out.println("<br><a href='index.html'>Retour au formulaire</a>");
        out.println("</body>");
        out.println("</html>");
    }
}