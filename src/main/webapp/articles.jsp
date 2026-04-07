<%-- 
    Document   : articles
    Created on : Apr 7, 2026, 8:24:39 PM
    Author     : Ihab
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, models.Article" %>
<html>
    <head>
        <title>Gestion des Articles</title>
    </head>
    <body>
        <h1>Liste des Articles</h1>
        <table border="1">
            <tr>
                <th>Nom</th>
                <th>Prix</th>
            </tr>
            <%
                List<Article> articles = (List<Article>) request.getAttribute("articles");
                if (articles != null) {
                    for (Article article : articles) {
            %>
            <tr>
                <td><%= article.getNom()%></td>
                <td><%= article.getPrix()%> DA</td>
            </tr>
            <%
                    }
                }
            %>
        </table>
        <h2>Ajouter un Article</h2>
        <form action="articles" method="post">
            <label>Nom :</label> <input type="text" name="nom" required><br>
            <label>Prix :</label> <input type="number" name="prix" step="0.01" required><br>
            <button type="submit">Ajouter</button>
        </form>
    </body>
</html>