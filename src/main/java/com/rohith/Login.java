package com.rohith;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class Login extends HttpServlet
{
	int i=3;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String password = req.getParameter("password");
		
		if(name.equalsIgnoreCase("Alex") && password.equalsIgnoreCase("alex@123"))
		{
			RequestDispatcher cd = req.getRequestDispatcher("welcome.html");
			cd.forward(req, resp);
		}
		else if(i>0)
		{
			RequestDispatcher rd = req.getRequestDispatcher("pop.html");
			rd.forward(req, resp);
			i--;
			RequestDispatcher cd = req.getRequestDispatcher("welcome.html");
			cd.forward(req, resp);
		}
		else {
			RequestDispatcher bd = req.getRequestDispatcher("block.html");
			bd.forward(req, resp);
		}
	}
}
