<%-- 
    Document   : added_book
    Created on : 14 Apr 2026, 6:50:52 AM
    Author     : VUKONA
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Added Book!</h1>
        <%
            String name = (String)request.getAttribute("name");
        %> 
        <p>
            The author, <%=name%> has added a book to the database.
            <br>
            <a href="menu.html">Menu</a>
        </p>
    </body>
</html>
