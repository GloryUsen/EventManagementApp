package com.glory.eventmanagementapp;

import java.io.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        PrintWriter out = response.getWriter();
        String un = request.getParameter("AUsername");
        String pw = request.getParameter("APassword");
        response.setContentType("text/html");

        // Sets Of Admins and Their Passwords
        String u1 = "A101";
        String p1 = "1234";

        String u2 = "A102";
        String p2 = "5678";

        String u3 = "A103";
        String p3 = "ABCD";

        String u4 = "A104";
        String p4 = "abcd";

        // Using if-else ladder to check Entries
        if (pw.equalsIgnoreCase(p1) && un.equalsIgnoreCase(u1)){
            RequestDispatcher rd = request.getRequestDispatcher("AdminEvent.html");
            rd.forward(request, response);
        }

        else if (pw.equalsIgnoreCase(p2) && un.equalsIgnoreCase(u2)){
            RequestDispatcher rd = request.getRequestDispatcher("AdminEvent.html");
            rd.forward(request, response);
        }

        else if (pw.equalsIgnoreCase(p3) && un.equalsIgnoreCase(u3)){
            RequestDispatcher rd = request.getRequestDispatcher("AdminEvent.html");
            rd.forward(request, response);
        }

        else if (pw.equalsIgnoreCase(p4) && un.equalsIgnoreCase(u4)){
            RequestDispatcher rd = request.getRequestDispatcher("AdminEvent.html");
            rd.forward(request, response);
        }

                   // If The Credentials are Incorrect, stay on that page only

        else {
            out.println("<center><h1>!! Please Enter Valid Username & Password For Admin !!</h1></center>");
            RequestDispatcher rd = request.getRequestDispatcher("ALogin.html");
            rd.include(request, response);
        }

    }



}