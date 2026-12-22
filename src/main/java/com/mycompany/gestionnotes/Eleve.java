/*
Nicolas Lerouge 22/12 Groupe AA
 */
package com.mycompany.gestionnotes;

/**
 *
 * @author Nicolas
 */
public class Eleve {
    private String nom;
    private String prenom;

    public Eleve(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }
}

