<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.Dao.PostDAO" %>
<%@ page import="com.Db.DBConnect" %>
<%@ page import="com.User.Post" %>
<%@ page import="com.User.UserDetails" %>

<%
    UserDetails user2 = (UserDetails) session.getAttribute("userD");
    if (user2 == null) {
        session.setAttribute("Login-error", "Please Login...");
        response.sendRedirect("login.jsp");
        return;
    }
    
    Integer noteid = null;
    PostDAO post = null;
    Post p = null;
    boolean error = false;
    String errorMsg = "";

    try {
        noteid = Integer.parseInt(request.getParameter("noteid"));
        post = new PostDAO(DBConnect.getConn());
        p = post.getDataById(noteid);
        
        if (p == null) {
            error = true;
            errorMsg = "Note not found!";
        } else if (p.getUser().getId() != user2.getId()) {
            error = true;
            errorMsg = "You are not authorized to edit this note!";
        }
    } catch(Exception e) {
        error = true;
        errorMsg = "An error occurred.";
        e.printStackTrace();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Notes</title>
    <%@ include file="all_component/allcss.jsp" %>
</head>
<body>

<%@ include file="all_component/navbar.jsp" %>

<div class="container mt-4">
    <% if(error) { %>
        <h3 class="text-center text-danger mt-4"><%= errorMsg %></h3>
    <% } else { %>

        <h1 class="text-center mt-4">Edit Your Note</h1>

        <div class="row justify-content-center">
            <div class="col-md-8">
                <form action="NoteEditServlet" method="post">
                    <input type="hidden" name="uid" value="<%= user2.getId() %>">
                    <input type="hidden" name="noteid" value="<%= noteid %>">

                    <div class="mb-3">
                        <label for="title" class="form-label">Enter Title</label>
                        <input type="text" class="form-control" id="title" name="title" required value="<%= p.getTitle() %>">
                    </div>

                    <div class="mb-3">
                        <label for="content" class="form-label">Enter Content</label>
                        <textarea id="content" rows="9" class="form-control" name="content" required><%= p.getContent() %></textarea>
                    </div>

                    <div class="text-center">
                        <button type="submit" class="btn btn-primary">Update Note</button>
                    </div>
                </form>
            </div>
        </div>

    <% } %>
</div>

<%@ include file="all_component/footer.jsp" %>

</body>
</html>
