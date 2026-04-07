<%-- 
    Document   : hello
    Created on : Apr 7, 2026, 7:57:10 PM
    Author     : Ihab
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<html>
    <head>
        <title>Page JSP</title>
    </head>
    <body>
        <h1>Bienvenue sur la page JSP</h1>
        <p>Message depuis la Servlet : <%= request.getAttribute("message")%></p>
    </body>
</html>
