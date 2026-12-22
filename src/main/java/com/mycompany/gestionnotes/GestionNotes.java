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
        int choix;
        do {
            System.out.println();
            System.out.println("GESTION DE NOTES");
            System.out.println("1 Ajouter un élève");
            System.out.println("2 Ajouter une note à un élève");
            System.out.println("3 Afficher les élèves et les moyennes");
            System.out.println("0 Quitter");
            choix = lireEntier("Ton choix : ");

            switch (choix) {
                case 1:
                    ajouterEleve();
                    break;
                case 2:
                    ajouterNoteEleve();
                    break;
                case 3:
                    afficherEleves();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Erreur : ce choix n'existe pas.");
            }
        } while (choix != 0);
    }

    static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            try {
                int valeur = Integer.parseInt(clavier.nextLine().trim());
                if (valeur >= 0) {
                    return valeur;
                }
                System.out.println("Erreur :le nombre doit être positif");
            } catch (NumberFormatException ex) {
                System.out.println("Erreur: tape un nombre entier");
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
                System.out.println("Erreur: la note doit être entre 0 et 20");
            } catch (NumberFormatException ex) {
                System.out.println("Erreur: tape un nombre, par exemple 12,5");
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
            System.out.println("Erreur :ce champ ne peut pas être vide");
        }
    }

    static void ajouterEleve() {
        String nom = lireTexte("Nom: ");
        String prenom = lireTexte("Prénom :");
        Eleve eleve = new Eleve(nom, prenom);

        int nombre = lireEntier("Combien notes ? ");
        for (int i = 1; i <= nombre; i++) {
            eleve.ajouterNote(lireNote("Note " + i + " : "));
        }
        eleves.add(eleve);
        System.out.println("Élève ajouté");
    }

    static void ajouterNoteEleve() {
        if (eleves.isEmpty()) {
            System.out.println("Aucun élève pour le moment");
            return;
        }
        for (int i = 0; i < eleves.size(); i++) {
            System.out.println((i + 1) + ". " + eleves.get(i).getNomComplet());
        }
        int numero = lireEntier("Numéro de l'élève :");
        if (numero < 1 || numero > eleves.size()) {
            System.out.println("Erreur :cet élève n'existe pas");
            return;
        }
        eleves.get(numero - 1).ajouterNote(lireNote("Note :"));
        System.out.println("Note ajoutée");
    }

    static void afficherEleves() {
        if (eleves.isEmpty()) {
            System.out.println("Aucun élève pour le moment");
            return;
        }
        System.out.println("Liste des élèves:");
        for (Eleve e : eleves) {
            if (e.getNombreNotes() == 0) {
                System.out.println("- " + e.getNomComplet() + " :aucune note");
            } else {
                System.out.println("- " + e.getNomComplet() + " : moyenne"
                        + String.format("%.2f", e.getMoyenne()) + " /20");
            }
        }
    }
}
