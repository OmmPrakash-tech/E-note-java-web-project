<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.Dao.PostDAO" %>
<%@ page import="com.Db.DBConnect" %>
<%@ page import="com.User.Post" %>
<%@ page import="java.util.List" %>

<%
UserDetails user3 = (UserDetails) session.getAttribute("userD");

if (user3 == null) {
    session.setAttribute("Login-error", "Please Login...");
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Show Notes</title>
    <%@ include file="all_component/allcss.jsp"%>
</head>
<body>
    <%@ include file="all_component/navbar.jsp"%>
    
    
    <%
    String updateMsg=(String)session.getAttribute("updateMsg");
    if(updateMsg != null){
    	%>
    	<div class="alert alert-success" role="alert"><%=updateMsg %></div>
    	
   
   <%
   session.removeAttribute("updateMsg");
    }
    
    
    
    %>
    
     <%
    String wrongMsg=(String)session.getAttribute("wrongMsg");
    if(wrongMsg != null){
    	%>
    	<div class="alert alert-danger" role="alert"><%=wrongMsg %></div>
    	
   
   <%
   session.removeAttribute("wrongMsg");
    }
    
    
    
    %>
    <div class="container">
        <h2 class="text-center">All Notes</h2>

        <div class="row">
            <div class="col-md-12">
                <%
                PostDAO ob = new PostDAO(DBConnect.getConn());
                List<Post> post = ob.getData(user3.getId());
                for (Post po : post) {
                %>
                <div class="card mt-3">
                    <img src="img/chatgpt-note-img.jpg" alt="Note image"
                        class="card-img-top mt-2 mx-auto" style="max-width: 100px;">
                    <div class="card-body p-4">
                        <h5 class="card-title"><%= po.getTitle() %></h5>
                        <p><%= po.getContent() %></p>
                        <p><b class="text-success">Published By:</b> <%= user3.getName() %></p>
                        <p><b class="text-success">Published Date:</b> <%= po.getPdate() %></p>
                        <div class="container text-center mt-2">
                            <a href="deleteServlet?note_id=<%= po.getId() %>" class="btn btn-danger">Delete</a>
                            <a href="edit.jsp?note_id=<%= po.getId() %>" class="btn btn-primary">Edit</a>
                        </div>
                    </div>
                </div>
                <%
                }
                %>
            </div>
        </div>
    </div>
</body>
</html>

































