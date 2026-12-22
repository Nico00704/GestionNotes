/*
Nicolas Lerouge 22/12 Groupe AA
 */

package com.mycompany.gestionnotes;

/**
 *
 * @author Nicolas
 */

import java.util.ArrayList;
import java.util.Scanner;

public class GestionNotes {
    static ArrayList<Eleve> eleves = new ArrayList<>();
    static Scanner clavier = new Scanner(System.in);

    public static void main(String[] args) {
        int nombre = lireEntier("Combien d'élèves veux-tu ajouter ? ");

        for (int i = 0; i < nombre; i++) {
            ajouterEleve();
        }
        afficherEleves();
    }

    static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            try {
                int valeur = Integer.parseInt(clavier.nextLine().trim());
                if (valeur >= 0) {
                    return valeur;
                }
                System.out.println("Erreur : le nombre doit être positif.");
            } catch (NumberFormatException ex) {
                System.out.println("Erreur : tape un nombre entier.");
            }
        }
    }

    static double lireNote(String message) {
        while (true) {
            System.out.print(message);
            try {
                double note = Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));
                if (note >= 0 && note <= 20) {
                    return note;
                }
                System.out.println("Erreur : la note doit être entre 0 et 20.");
            } catch (NumberFormatException ex) {
                System.out.println("Erreur : tape un nombre, par exemple 12,5.");
            }
        }
    }

    static String lireTexte(String message) {
        while (true) {
            System.out.print(message);
            String texte = clavier.nextLine().trim();
            if (!texte.isEmpty()) {
                return texte;
            }
            System.out.println("Erreur : ce champ ne peut pas être vide.");
        }
    }

    static void ajouterEleve() {
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        Eleve eleve = new Eleve(nom, prenom);

        int nombre = lireEntier("Combien de notes ? ");
        for (int i = 1; i <= nombre; i++) {
            eleve.ajouterNote(lireNote("Note " + i + " : "));
        }
        eleves.add(eleve);
    }

    static void afficherEleves() {
        System.out.println("Liste des élèves :");
        for (Eleve e : eleves) {
            if (e.getNombreNotes() == 0) {
                System.out.println("- " + e.getNomComplet() + " : aucune note");
            } else {
                System.out.println("- " + e.getNomComplet() + " : moyenne "
                        + String.format("%.2f", e.getMoyenne()) + "/20");
            }
        }
    }
}
