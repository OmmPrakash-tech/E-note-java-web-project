package com.Servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.Dao.PostDAO;
import com.Db.DBConnect;
import com.User.Post;
import com.User.UserDetails;

@WebServlet("/deleteServlet")
@SuppressWarnings("serial")
public class deleteServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        UserDetails user = (UserDetails) session.getAttribute("userD");

        if (user == null) {
            session.setAttribute("Login-error", "Please login first.");
            response.sendRedirect("login.jsp");
            return;
        }

        String noteIdParam = request.getParameter("note_id");
        if (noteIdParam == null || noteIdParam.isEmpty()) {
            session.setAttribute("wrongMsg", "Note ID is missing.");
            response.sendRedirect("showNotes.jsp");
            return;
        }

        int noteid = 0;
        try {
            noteid = Integer.parseInt(noteIdParam);
        } catch (NumberFormatException e) {
            session.setAttribute("wrongMsg", "Invalid note ID.");
            response.sendRedirect("showNotes.jsp");
            return;
        }

        PostDAO dao = new PostDAO(DBConnect.getConn());
        Post note = dao.getDataById(noteid);

        if (note == null) {
            session.setAttribute("wrongMsg", "Note not found.");
            response.sendRedirect("showNotes.jsp");
            return;
        }

        if (note.getUser().getId() != user.getId()) {
            session.setAttribute("wrongMsg", "You are not authorized to delete this note.");
            response.sendRedirect("showNotes.jsp");
            return;
        }

        boolean deleted = dao.DeleteNotes(noteid);
        if (deleted) {
            session.setAttribute("DeleteMsg", "Note deleted successfully.");
        } else {
            session.setAttribute("wrongMsg", "Something went wrong while deleting the note.");
        }
        response.sendRedirect("showNotes.jsp");
    }
}
