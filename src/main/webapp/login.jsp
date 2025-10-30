<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
<%@include file="all_component/allcss.jsp"%>
</head>
<body>
<%@include file="all_component/navbar.jsp"%>

<div class="container-fluid div-color">
    <div class="row">
        <div class="col-md-4 offset-md-4">
            <div class="card mt-4">
                <div class="card-header text-center text-white bg-custom">
                    <i class="fa fa-sign-in" aria-hidden="true"></i>
                    <h4>Login Page</h4>
                </div>

                <% 
                String invalidMsg = (String) session.getAttribute("login-failed");
                if (invalidMsg != null) {
                %>
                <div class="alert alert-danger" role="alert"><%=invalidMsg%></div>
                <%
                    session.removeAttribute("login-failed");
                }
                %>
                <% 
                String lgMsg=(String)session.getAttribute("logoutMsg");
                if(lgMsg!=null)
                
                {%>
                
                 <div class="alert alert-success" role="alert"><%=lgMsg%></div>
                
                <%
                session.removeAttribute("logoutMsg");
                }
                
                %>
                
                
                
                
                <%
                String withoutLogin=(String)session.getAttribute("Login-error");
                if(withoutLogin!=null)
                {%>
                	 <div class="alert alert-danger" role="alert"><%=withoutLogin%></div>
                <%
                session.removeAttribute("Login-error");
                
                }
                
                %>
                
                
                

                <div class="card-body">
                    <!-- Corrected form -->
                    <form action="loginServlet" method="post">
                        <div class="form-group">
                            <label>Enter Email</label>
                            <input type="email" class="form-control" name="uemail" required>
                        </div>
                        <div class="form-group">
                            <label>Enter Password</label>
                            <input type="password" class="form-control" name="upassword" required>
                        </div>
                        <button type="submit" class="btn btn-primary badge-pill btn-block">Login</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<%@include file="all_component/footer.jsp"%>
</body>
</html>
