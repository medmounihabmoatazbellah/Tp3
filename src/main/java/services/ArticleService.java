/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import jakarta.ejb.Stateless;
import java.util.ArrayList;
import java.util.List;
import models.Article;

@Stateless
public class ArticleService {

    private List<Article> articles = new ArrayList<>();

    public void ajouterArticle(Article article) {
        articles.add(article);
    }

    public void supprimerArticle(String nom) {
        articles.removeIf(article -> article.getNom().equals(nom));
    }

    public List<Article> listerArticles() {
        return articles;
    }
}
