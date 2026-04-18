package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ServletsPractice extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    resp.setContentType("text/html");  // better to use text/html
	    PrintWriter writer = resp.getWriter();
	    writer.append("MY SERVLET PROJECT"+"<br>"+"<h1>Hi this is java servlets</h1>"+"<br>"+
	    "<a href='https:google.com'> Google</a>"+"<br>"+"<h3><marquee>JAVA COURSE</marquee></h3>");
	    
	}

}
