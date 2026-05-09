package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/HelloAnnotationServlet") 
public class HelloAnnotationServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        
        if (name != null && age != null) {
            out.println("Hello " + name + ", you are " + age + " years old.");
        } else {
            out.println("Erreur : Veuillez ajouter ?name=Sara&age=25 à l'URL.");
        }
    }
}