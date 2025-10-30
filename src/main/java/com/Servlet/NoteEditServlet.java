package com.Servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Dao.PostDAO;
import com.Db.DBConnect;

@WebServlet("/NoteEditServlet")
@SuppressWarnings("serial")
public class NoteEditServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			Integer noteid = Integer.parseInt(request.getParameter("noteid"));
			String title = request.getParameter("title");
			String content = request.getParameter("content");
			
			PostDAO dao = new PostDAO(DBConnect.getConn());
			boolean isUpdated = dao.PostUpdate(noteid, title, content);
			
			HttpSession session = request.getSession();
			
			if(isUpdated) {
				System.out.println("Data updated successfully");
				session.setAttribute("updateMsg", "Note updated successfully");
			} else {
				System.out.println("Data not updated");
				session.setAttribute("updateMsg", "Note update failed");
			}
			
			response.sendRedirect("showNotes.jsp");
			
		} catch(Exception e) {
			e.printStackTrace();
			HttpSession session = request.getSession();
			session.setAttribute("updateMsg", "Something went wrong!");
			response.sendRedirect("showNotes.jsp");
		}
	}
}
