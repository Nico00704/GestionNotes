/*
Nicolas Lerouge 22/12 Groupe AA
 */
package com.mycompany.gestionnotes;

/**
 *
 * @author Nicolas
 */

import java.util.ArrayList;

public class Eleve {
    private String nom;
    private String prenom;
    private ArrayList<Double> notes = new ArrayList<>();

    public Eleve(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    public void ajouterNote(double note) {
        notes.add(note);
    }

    public int getNombreNotes() {
        return notes.size();
    }

    public double getMoyenne() {
        if (notes.isEmpty()) {
            return 0;
        }
        double somme = 0;
        for (double note : notes) {
            somme = somme + note;
        }
        return somme / notes.size();
    }
}

