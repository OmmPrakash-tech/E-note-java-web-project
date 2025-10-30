package com.Servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.Dao.PostDAO;
import com.Db.DBConnect;
import com.User.UserDetails;

@WebServlet("/AddNotesServlet")
public class AddNotesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AddNotesServlet() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Retrieve user from session to ensure it's valid
            HttpSession session = request.getSession();
            UserDetails user = (UserDetails) session.getAttribute("userD");

            if (user == null) {
                session.setAttribute("Login-error", "Please login first.");
                response.sendRedirect("login.jsp");
                return;
            }

            String title = request.getParameter("title");
            String content = request.getParameter("content");

            if (title == null || content == null || title.trim().isEmpty() || content.trim().isEmpty()) {
                session.setAttribute("error", "All fields are required.");
                response.sendRedirect("addNotes.jsp");
                return;
            }

            int uid = user.getId(); // Securely get the user ID from session

            PostDAO dao = new PostDAO(DBConnect.getConn());
            boolean isSuccess = dao.addNotes(title, content, uid);

            if (isSuccess) {
                session.setAttribute("message", "Note added successfully.");
                response.sendRedirect("showNotes.jsp");
            } else {
                session.setAttribute("error", "Failed to add note.");
                response.sendRedirect("addNotes.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("An error occurred: " + e.getMessage());
        }
    }
}
