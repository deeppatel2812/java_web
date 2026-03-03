package com.royal.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServlet;

public class FirstServlet extends HttpServlet {
	
	public void init() throws ServletException
	{
		System.out.println("FirstServlet ---init()-----"+this);
	}
	
	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException 
	{	
		System.out.println("=============================================");
		System.out.println("FirstServlet ---init()-----"+this);
//		System.out.println("request:"+request);
//		
//		System.out.println("request.getRemoteHost()--"+request.getRemoteHost());
//		System.out.println("request.getRemoteAddr()--"+request.getRemoteAddr());
//		
		System.out.println("response :"+response);
		
		RequestDispatcher rd = request.getRequestDispatcher("/DiamondServlet");
		rd.forward(request, response);
		
	}
	@Override
	public void destroy()
	{
		System.out.println("FirstServlet---destroy()----"+this);
	}

}
