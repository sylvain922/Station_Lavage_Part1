/*
 * ============================================================================
 *  Projet      : Station de lavage - TP Conception et Programmation Objet
 *  Fichier     : Main.java
 *  Auteurs     : Sylvain COUTURIER
 *                Noa BILONG
 *                Pierre-Alix BOMET
 *                Gauthier DETROUSSEL
 *                Aymane AHAFID
 *  Partie      : 1ère partie
 *  Description : Programme principal de test de la 1ère partie : création
 *                d'instances des différentes classes et appel des méthodes.
 * ============================================================================
 */
package com.mycompany.station;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. Classes de base : Client, prestations, RendezVous
        // --------------------------------------------------------------------
        System.out.println("===== 1. Classes de base =====");
        Client cTest1 = new Client(1, "Dupont", "0699999999");
        Client cTest2 = new Client(2, "Petit", "0677777777", "george.petit@free.fr");
        System.out.println(cTest1);
        System.out.println(cTest2);

        Prestation pEx = new PrestationExpress('A', true);
        Prestation pSale = new PrestationSale('B');
        Prestation pTresSale = new PrestationTresSale('A', 3);
        System.out.println(pEx);
        System.out.println(pSale);
        System.out.println(pTresSale);

        RendezVous rTest = new RendezVous(cTest1, pEx, LocalDateTime.of(2027, 1, 9, 10, 0));
        System.out.println(rTest);

        // --------------------------------------------------------------------
        // 2. Etablissement
        // --------------------------------------------------------------------
        System.out.println();
        System.out.println("===== 2. Etablissement (vide) =====");
        Etablissement station = new Etablissement("Station Efrei Clean");
        System.out.println(station);

        // --------------------------------------------------------------------
        // 3. Gestion des clients
        // --------------------------------------------------------------------
        System.out.println("===== 3. Gestion des clients =====");
        Client martin = station.ajouter("Martin", "0188888888");
        Client dupont = station.ajouter("Dupont", "0699999999");
        Client petit = station.ajouter("Petit", "0677777777", "george.petit@free.fr");
        Client bernard = station.ajouter("Bernard", "0611223344", "bernard@gmail.com");
        Client dupont2 = station.ajouter("Dupont", "0600000000");
        System.out.println("Clients ajoutés (numérotés dans l'ordre d'ajout) :");
        System.out.println("  " + martin);
        System.out.println("  " + dupont);
        System.out.println("  " + petit);
        System.out.println("  " + bernard);
        System.out.println("  " + dupont2);

        System.out.println("placerApres : Martin après Dupont ? " + martin.placerApres(dupont));      // true
        System.out.println("placerApres : Bernard après Petit ? " + bernard.placerApres(petit));      // false

        System.out.println("rechercher(\"dupont\", \"0699999999\") -> " + station.rechercher("dupont", "0699999999"));
        System.out.println("rechercher(\"Dupont\", \"0611111111\") -> " + station.rechercher("Dupont", "0611111111"));
        System.out.println();
        System.out.println("Tableau des clients (trié par ordre lexicographique) :");
        System.out.println(station);

        // --------------------------------------------------------------------
        // 4a. Calcul des prix des prestations
        // --------------------------------------------------------------------
        System.out.println("===== 4a. Prix des prestations =====");
        char[] categories = {'A', 'B', 'C'};
        for (int k = 0; k < categories.length; k++) {
            char cat = categories[k];
            Prestation p1 = new PrestationExpress(cat, false);
            Prestation p2 = new PrestationExpress(cat, true);
            Prestation p3 = new PrestationSale(cat);
            Prestation p4 = new PrestationTresSale(cat, 1);
            Prestation p5 = new PrestationTresSale(cat, 4);
            afficherPrix(p1);
            afficherPrix(p2);
            afficherPrix(p3);
            afficherPrix(p4);
            afficherPrix(p5);
        }
        // Vérification avec les exemples du sujet
        System.out.println("Exemples du sujet : A express avec intérieur = " + pEx.nettoyage()
                + " (attendu 60), B sale = " + pSale.nettoyage()
                + " (attendu 78), A très sale type 3 = " + pTresSale.nettoyage() + " (attendu 75)");

        // --------------------------------------------------------------------
        // 4c. Ajout de rendez-vous
        // --------------------------------------------------------------------
        System.out.println();
        System.out.println("===== 4c. Ajout de rendez-vous =====");
        LocalDate jour1 = prochainJourOuvert(LocalDate.now().plusDays(1));
        LocalDate jour2 = prochainJourOuvert(jour1.plusDays(1));
        LocalDate lundi = LocalDate.now().plusDays(1);
        while (lundi.getDayOfWeek() != DayOfWeek.MONDAY) {
            lundi = lundi.plusDays(1);
        }

        RendezVous r1 = station.ajouter(dupont, LocalDateTime.of(jour1, LocalTime.of(10, 0)), 'A', true);
        RendezVous r2 = station.ajouter(petit, LocalDateTime.of(jour1, LocalTime.of(10, 30)), 'B');
        RendezVous r3 = station.ajouter(martin, LocalDateTime.of(jour2, LocalTime.of(14, 0)), 'C', 2);
        RendezVous r4 = station.ajouter(bernard, LocalDateTime.of(jour2, LocalTime.of(17, 30)), 'B', false);
        System.out.println("Express  : " + r1);
        System.out.println("Sale     : " + r2);
        System.out.println("Très sale: " + r3);
        System.out.println("Express  : " + r4);

        // Cas d'erreur : la méthode doit retourner null
        System.out.println("Créneau déjà pris            -> "
                + station.ajouter(bernard, LocalDateTime.of(jour1, LocalTime.of(10, 0)), 'A'));
        System.out.println("Un lundi (" + lundi + ")    -> "
                + station.ajouter(bernard, LocalDateTime.of(lundi, LocalTime.of(11, 0)), 'A'));
        System.out.println("A 18h00 (fermé)              -> "
                + station.ajouter(bernard, LocalDateTime.of(jour1, LocalTime.of(18, 0)), 'A'));
        System.out.println("A 10h15 (pas un créneau)     -> "
                + station.ajouter(bernard, LocalDateTime.of(jour1, LocalTime.of(10, 15)), 'A'));
        System.out.println("Dans 10 jours (hors planning)-> "
                + station.ajouter(bernard, LocalDateTime.of(LocalDate.now().plusDays(10), LocalTime.of(11, 0)), 'A'));
        System.out.println();
        System.out.println(station);

        // --------------------------------------------------------------------
        // 4b. Recherche de créneaux (interactif)
        // --------------------------------------------------------------------
        System.out.println("===== 4b. Recherche d'un créneau pour un jour donné (" + jour1 + ") =====");
        LocalDateTime creneau1 = station.rechercher(jour1);
        if (creneau1 != null) {
            System.out.println("Créneau choisi : " + creneau1);
            System.out.println("Ajout : " + station.ajouter(dupont2, creneau1, 'A', 1));
        }

        System.out.println();
        System.out.println("===== 4b. Recherche d'un créneau pour une heure donnée (10:00) =====");
        LocalDateTime creneau2 = station.rechercher(LocalTime.of(10, 0));
        if (creneau2 != null) {
            System.out.println("Créneau choisi : " + creneau2);
            System.out.println("Ajout : " + station.ajouter(bernard, creneau2, 'C'));
        }

        System.out.println();
        System.out.println("Recherche un lundi (" + lundi + ") :");
        station.rechercher(lundi);
        System.out.println("Recherche à 9h00 :");
        station.rechercher(LocalTime.of(9, 0));

        System.out.println();
        System.out.println("===== Etat final =====");
        System.out.println(station);
    }

    /**
     * Affiche le détail du prix d'une prestation.
     */
    private static void afficherPrix(Prestation p) {
        System.out.println(String.format("%-70s prélavage %6.2f | lavage %6.2f | séchage %6.2f | TOTAL %6.2f €",
                p.toString(), p.prelavage(), p.lavage(), p.sechage(), p.nettoyage()));
    }

    /**
     * Retourne le premier jour d'ouverture (pas un lundi) à partir de jour.
     */
    private static LocalDate prochainJourOuvert(LocalDate jour) {
        if (jour.getDayOfWeek() == DayOfWeek.MONDAY) {
            return jour.plusDays(1);
        }
        return jour;
    }
}
