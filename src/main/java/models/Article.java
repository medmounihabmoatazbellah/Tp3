/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ihab
 */
package models;
import java.io.Serializable;
public class Article implements Serializable {
 private String nom;
 private double prix;
 public Article() {}
 public Article(String nom, double prix) {
 this.nom = nom;
 this.prix = prix;
 }
 public String getNom() {
 return nom;
 }
 public void setNom(String nom) {
 this.nom = nom;
 }
 public double getPrix() {
 return prix;
 }
 public void setPrix(double prix) {
 this.prix = prix;
 }
}