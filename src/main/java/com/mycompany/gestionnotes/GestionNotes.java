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
        System.out.print("Combien d'élèves veux-tu ajouter ? ");
        int nombre = Integer.parseInt(clavier.nextLine());

        for (int i = 0; i < nombre; i++) {
            ajouterEleve();
        }
        afficherEleves();
    }

        static void ajouterEleve() {
        System.out.print("Nom : ");
        String nom = clavier.nextLine();
        System.out.print("Prénom : ");
        String prenom = clavier.nextLine();
        Eleve eleve = new Eleve(nom, prenom);

        System.out.print("Combien de notes ? ");
        int nombre = Integer.parseInt(clavier.nextLine());
        for (int i = 1; i <= nombre; i++) {
            System.out.print("Note " + i + " : ");
            double note = Double.parseDouble(clavier.nextLine().replace(',', '.'));
            eleve.ajouterNote(note);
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
