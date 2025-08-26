package com.nt;

import java.io.IOException;
import java.util.Iterator;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class InboxServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		String username=null;
		Cookie[] ck=req.getCookies();
		if(ck!=null){
			for(Cookie c:ck) {
				String key=c.getName();
				if(key.equals("user")) {
					username=c.getValue();
				}
			}
		}
		if(username == null || username=="") {
			req.setAttribute("errormsg", "login first");
			RequestDispatcher rd=req.getRequestDispatcher("inbox.jsp");
			rd.forward(req, res);
		}else {
			req.setAttribute("loginUser", username);
			RequestDispatcher rd=req.getRequestDispatcher("inbox.jsp");
			rd.forward(req, res);
		}
	
	}

}
