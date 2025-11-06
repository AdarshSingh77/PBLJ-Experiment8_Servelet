package com.example;

import java.io.IOException;
import java.io.PrintWriter;

// Import the 'javax' version for Tomcat 9
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * This servlet handles the login form submission.
 */
// This annotation maps the URL '/login' to this class
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    // This method handles the HTTP POST request from the form
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Get parameters from the request (from the HTML form)
        String user = request.getParameter("username");
        String pass = request.getParameter("password");
        
        // 2. Set the response content type to HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // 3. Validate credentials (hardcoded for this example)
        if ("admin".equals(user) && "1234".equals(pass)) {
            // Successful login
            out.println("<html><body>");
            out.println("<h2>Welcome, " + user + "!</h2>");
            out.println("<p>You have successfully logged in.</p>");
            out.println("</body></html>");
        } else {
            // Invalid login
            out.println("<html><body>");
            out.println("<h2>Login Failed</h2>");
            out.println("<p>Invalid username or password.</p>");
            out.println("<a href='index.html'>Try Again</a>");
            out.println("</body></html>");
        }
        
        out.close();
    }
}