package com.glory.eventmanagementapp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ValidateAd extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
        PrintWriter out = response.getWriter();

        String un = request.getParameter("Ausername");
        String pw = request.getParameter("Ppassword");
        response.setContentType("text/html");

        String u1 = "A101";
        String p1 = "1234";

        String u2 = "A102";
        String p2 = "5678";

        String u3 = "A103";
        String p3 = "ABCD";

        String u4 = "A104";
        String p4 = "abcd";

        if (pw.equalsIgnoreCase(p1) && un.equalsIgnoreCase(u1)){
            RequestDispatcher rd = request.getRequestDispatcher("AdminEvent.html");
            rd.forward(request, response);
        }

        else if (pw.equalsIgnoreCase(p2) && un.equalsIgnoreCase(u2)) {
            RequestDispatcher rd = request.getRequestDispatcher("AdminEVent.html");
            rd.forward(request, response);

        }

        else if (pw.equalsIgnoreCase(p3) && un.equalsIgnoreCase(u3)) {
            RequestDispatcher rd = request.getRequestDispatcher("AdminEvent.html");
            rd.forward(request, response);

        }

        else if (pw.equalsIgnoreCase(p4) && un.equalsIgnoreCase(u4)){
            RequestDispatcher rd = request.getRequestDispatcher("AdminEvent.html");
            rd.forward(request, response);
        }

        else

        {
            out.println("<center><h1> !! Please Enter Valid Username & Password for Admin !! </h1><center>");
            RequestDispatcher rd = request.getRequestDispatcher("Algin.html");
            rd.include(request, response);

        }
        out.close();

    }
}
