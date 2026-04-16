<%-- 
    Document   : added_auth
    Created on : 13 Apr 2026, 6:47:11 PM
    Author     : VUKONA
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Author Page</title>
    </head>
    <body>
        <h1>Author Added!</h1>
        <%
            String name = (String)request.getAttribute("name");
        %> 
        <p>
            The author, <%=name%> has been added to the database.
            <br>
            <a href="menu.html">Menu</a>
        </p>
        
    </body>
</html>
