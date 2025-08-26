package com.nt;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		String username=req.getParameter("username");
		String password=req.getParameter("password");
		if(username.equals(password)) {
			//valid user
			Cookie ck1=new Cookie("user", username);
			ck1.setMaxAge(5);
			Cookie ck2=new Cookie("role", "hr");
			ck2.setMaxAge(5);
			res.addCookie(ck1);
			res.addCookie(ck2);
			RequestDispatcher rd=req.getRequestDispatcher("success.jsp");
			rd.forward(req, res);
		}else {
			//invalid user
			req.setAttribute("errormsg", "Invalid cred.........");
			RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
			rd.forward(req, res);
		}
		    
	}

}
