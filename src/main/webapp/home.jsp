<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    UserDetails us2 = (UserDetails) session.getAttribute("userD");
    if (us2 == null) {
        session.setAttribute("Login-error", "Please Login...");
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home</title>
    <%@ include file="all_component/allcss.jsp" %>
</head>
<body>

    <div class="container-fluid">
        <%@ include file="all_component/navbar.jsp" %>
        
        <div class="card py-5">
            <div class="card-body text-center">
                <img alt="Notes Image" src="img/premium_photo-1683309567810-4d232ee83d2f.jpeg"
                    class="img-fluid d-block mx-auto" style="max-width: 550px">
                <h1>START WITH YOUR NOTES</h1>
                <a href="addNotes.jsp" class="btn btn-outline-primary">Start Here</a>
            </div>
        </div>
    </div>

    <%@ include file="all_component/footer.jsp" %>

</body>
</html>
