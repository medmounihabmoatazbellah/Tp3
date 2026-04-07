/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import java.io.IOException;
import java.util.List;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Article;
import services.ArticleService;

@WebServlet("/articles")
public class ArticleServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    @EJB
    private ArticleService articleService;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nom = request.getParameter("nom");
        double prix = Double.parseDouble(request.getParameter("prix"));
        articleService.ajouterArticle(new Article(nom, prix));

        response.sendRedirect("articles");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Article> articles = articleService.listerArticles();
        request.setAttribute("articles", articles);
        request.getRequestDispatcher("articles.jsp").forward(request, response);
    }
}
