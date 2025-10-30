<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%
    UserDetails user1 = (UserDetails)session.getAttribute("userD");
    
    if(user1==null){
    	session.setAttribute("Login-error", "Please Login...");
        response.sendRedirect("login.jsp");
        return;
    }
    
    %>
    
    
    
    
    
    
    
    
    
    
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Notes</title>
<%@ include file="all_component/allcss.jsp" %>
</head>
<body>
    <%@ include file="all_component/navbar.jsp" %>

   <h1 class="text-center mt-4">Add Your Note</h1>

    <div class="container mt-4">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <form action="AddNotesServlet" method="post">
                    <input type="hidden" name="uid" value="<%= user.getId() %>">

                    <div class="mb-3">
                        <label for="title" class="form-label">Enter Title</label>
                        <input type="text" class="form-control" id="title" name="title" required>
                    </div>

                    <div class="mb-3">
                        <label for="content" class="form-label">Enter Content</label>
                        <textarea id="content" rows="9" class="form-control" name="content" required></textarea>
                    </div>

                    <div class="text-center">
                        <button type="submit" class="btn btn-primary">Add Notes</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
    <%@ include file="all_component/footer.jsp" %>
</body>
</html>
