<%-- 
    Document   : panel
    Created on : 24/07/2026, 5:05:22 p. m.
    Author     : C C
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        
        <%
            if (session.getAttribute("usuario") == null) {
                response.sendRedirect("index.html");
                return;
            }
        %>

        <h1>Bienvenido</h1>
        <p>Usuario: <%= session.getAttribute("usuario") %></p>
        
    </body>
</html>
