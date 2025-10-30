package com.Servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Dao.UserDao;
import com.Db.DBConnect;
import com.User.UserDetails;


@SuppressWarnings("serial")
@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	String name = request.getParameter("fname");
    	String email=request.getParameter("uemail");
    	String password=request.getParameter("upassword");
    	
    	UserDetails us=new UserDetails();
    	us.setName(name);
    	us.setEmail(email);
    	us.setPassword(password);
    	
    	UserDao dao=new UserDao(DBConnect.getConn());
    	boolean f=dao.addUser(us);
    	if(f) {
    		HttpSession session=request.getSession();
    		session.setAttribute("reg-success", "Registration Successfully");
    		response.sendRedirect("register.jsp");
//    		HttpSession session=request.getSession();
//    		session.setAttribute("reg-failed", "Something went wrong");
//    		response.sendRedirect("register.jsp");
    	}else {
//    		HttpSession session=request.getSession();
//    		session.setAttribute("reg-success", "Registration Successfully");
//    		response.sendRedirect("register.jsp");
    		HttpSession session=request.getSession();
    		session.setAttribute("reg-failed", "Something went wrong");
    		response.sendRedirect("register.jsp");
    	}
    	
    	
        
    }
}








































