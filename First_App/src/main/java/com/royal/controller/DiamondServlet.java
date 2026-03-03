package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DiamondServlet extends HttpServlet 
{

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
    {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        
        String[] colors = {"Red","Blue","Green","Yellow","Orange","Purple","Pink","Brown","Black","White","Gray","Cyan","Magenta","Teal","Lime","Indigo","Violet","Maroon","Olive","Navy","Turquoise","Beige","Coral","Gold","Silver"};

        
        for (int i = 1; i <= 5; i++) 
        {
            for (int k = 5 - i; k >= 1; k--) 
            {
                out.print("&nbsp;&nbsp;");
            }
            for (int j = 1; j <= i; j++)
            {
                
                String color = colors[(i + j) % colors.length];
                out.print("<font color='" + color + "'>*&nbsp;&nbsp;</font>");
            }
            out.println("<br/>");
        }

        
        for (int i = 4; i >= 1; i--) 
        {
            for (int k = 5 - i; k >= 1; k--)
            {
                out.print("&nbsp;&nbsp;");
            }
            for (int j = 1; j <= i; j++) 
            {
                String color = colors[(i + j) % colors.length];
                out.print("<font color='" + color + "'>*&nbsp;&nbsp;</font>");
            }
            out.println("<br/>");
        }
    }
}