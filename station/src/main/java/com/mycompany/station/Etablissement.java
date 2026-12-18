/*
 * ============================================================================
 *  Projet      : Station de lavage - TP Conception et Programmation Objet
 *  Fichier     : Etablissement.java
 *  Auteurs     : Sylvain COUTURIER
 *                Noa BILONG
 *                Pierre-Alix BOMET
 *                Gauthier DETROUSSEL
 *                Aymane AHAFID
 *  Partie      : 1ère partie
 *  Description : Station de lavage : nom, clients (tableau à 1 dimension
 *                trié par ordre lexicographique) et planning des rendez-vous
 *                des 7 jours suivants (tableau à 2 dimensions : une ligne par
 *                créneau horaire, une colonne par jour).
 *                Ouverture : tous les jours sauf le lundi, de 10h à 18h,
 *                un créneau toutes les demi-heures.
 * ============================================================================
 */
package com.mycompany.station;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

import static java.time.temporal.ChronoUnit.DAYS;
import static java.time.temporal.ChronoUnit.MINUTES;

public class Etablissement {

    // Constantes d'organisation
    public static final int MAX_CLIENTS = 100;
    public static final int NB_JOURS = 7;
    public static final LocalTime OUVERTURE = LocalTime.of(10, 0);
    public static final LocalTime FERMETURE = LocalTime.of(18, 0);
    public static final int DUREE_CRENEAU = 30; // en minutes
    public static final int NB_CRENEAUX = (int) (OUVERTURE.until(FERMETURE, MINUTES) / DUREE_CRENEAU); // 16

    // Saisies au clavier (un seul Scanner pour tout le programme)
    private static final Scanner clavier = new Scanner(System.in);

    private String nom;              // nom de l'établissement
    private int nbClients;           // nombre de clients
    private Client[] clients;        // clients, triés par ordre lexicographique
    private RendezVous[][] planning; // [créneau][jour] : rendez-vous des 7 jours suivants
    private LocalDate premierJour;   // date correspondant à la colonne 0 du planning
    private int numeroSuivant;       // prochain numéro de client à attribuer

    /**
     * Crée un établissement sans client, avec un planning vide
     * commençant aujourd'hui.
     */
    public Etablissement(String nom) {
        this.nom = nom;
        this.nbClients = 0;
        this.clients = new Client[MAX_CLIENTS];
        this.planning = new RendezVous[NB_CRENEAUX][NB_JOURS];
        this.premierJour = LocalDate.now();
        this.numeroSuivant = 1;
    }

    public String getNom() {
        return nom;
    }

    public int getNbClients() {
        return nbClients;
    }

    public LocalDate getPremierJour() {
        return premierJour;
    }

    // ========================================================================
    //  Affichage
    // ========================================================================

    @Override
    public String toString() {
        String sep = System.lineSeparator();
        String ch = "===== Etablissement " + nom + " =====" + sep;
        ch += nbClients + " client(s) :" + sep;
        for (int i = 0; i < nbClients; i++) {
            ch += "  " + clients[i] + sep;
        }
        ch += "Planning du " + premierJour + " au " + premierJour.plusDays(NB_JOURS - 1) + " :" + sep;
        int nbRdv = 0;
        for (int j = 0; j < NB_JOURS; j++) {
            for (int i = 0; i < NB_CRENEAUX; i++) {
                if (planning[i][j] != null) {
                    ch += "  " + planning[i][j] + sep;
                    nbRdv++;
                }
            }
        }
        if (nbRdv == 0) {
            ch += "  aucun rendez-vous" + sep;
        }
        return ch;
    }

    // ========================================================================
    //  Gestion des clients
    // ========================================================================

    /**
     * Recherche le client correspondant au nom et au numéro de téléphone donnés.
     *
     * @return le client trouvé, ou null s'il n'y en a pas
     */
    public Client rechercher(String nom, String telephone) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNom().equalsIgnoreCase(nom)
                    && clients[i].getTelephone().equals(telephone)) {
                return clients[i];
            }
        }
        return null;
    }

    /**
     * Ajoute un client (nom et téléphone) dans le tableau des clients.
     *
     * @return le client ajouté, ou null si le tableau est plein
     */
    public Client ajouter(String nom, String telephone) {
        if (nbClients >= MAX_CLIENTS) {
            return null;
        }
        Client c = new Client(numeroSuivant, nom, telephone);
        numeroSuivant++;
        inserer(c);
        return c;
    }

    /**
     * Ajoute un client (nom, téléphone et adresse électronique) dans le
     * tableau des clients.
     *
     * @return le client ajouté, ou null si le tableau est plein
     */
    public Client ajouter(String nom, String telephone, String email) {
        if (nbClients >= MAX_CLIENTS) {
            return null;
        }
        Client c = new Client(numeroSuivant, nom, telephone, email);
        numeroSuivant++;
        inserer(c);
        return c;
    }

    /**
     * Insère un client à sa place dans le tableau (tri par insertion) afin
     * que le tableau reste classé par ordre lexicographique.
     */
    private void inserer(Client c) {
        int i = nbClients - 1;
        while (i >= 0 && clients[i].placerApres(c)) {
            clients[i + 1] = clients[i]; // décalage vers la droite
            i--;
        }
        clients[i + 1] = c;
        nbClients++;
    }

    // ========================================================================
    //  Gestion des créneaux (méthodes de traitement, sans saisie ni affichage)
    // ========================================================================

    /**
     * Heure correspondant à la ligne i du planning (0 -> 10h00, 1 -> 10h30...).
     */
    public LocalTime heureCreneau(int i) {
        return OUVERTURE.plusMinutes((long) i * DUREE_CRENEAU);
    }

    /**
     * Date correspondant à la colonne j du planning.
     */
    public LocalDate jourPlanning(int j) {
        return premierJour.plusDays(j);
    }

    /**
     * Ligne du planning correspondant à une heure, ou -1 si l'heure ne
     * correspond pas à un créneau (hors horaires ou pas sur une demi-heure).
     */
    public int indiceCreneau(LocalTime heure) {
        if (heure.isBefore(OUVERTURE) || !heure.isBefore(FERMETURE)) {
            return -1;
        }
        long minutes = OUVERTURE.until(heure, MINUTES);
        if (minutes % DUREE_CRENEAU != 0 || heure.getSecond() != 0) {
            return -1;
        }
        return (int) (minutes / DUREE_CRENEAU);
    }

    /**
     * Colonne du planning correspondant à une date, ou -1 si la date n'est
     * pas dans les 7 jours du planning.
     */
    public int indiceJour(LocalDate jour) {
        long ecart = premierJour.until(jour, DAYS);
        if (ecart < 0 || ecart >= NB_JOURS) {
            return -1;
        }
        return (int) ecart;
    }

    /**
     * L'établissement est ouvert tous les jours sauf le lundi.
     */
    public boolean estOuvert(LocalDate jour) {
        return jour.getDayOfWeek() != DayOfWeek.MONDAY;
    }

    /**
     * Vérifie qu'un créneau peut être réservé : jour ouvert et dans le
     * planning, heure valide, créneau libre et pas déjà passé.
     */
    public boolean estDisponible(LocalDateTime creneau) {
        int j = indiceJour(creneau.toLocalDate());
        int i = indiceCreneau(creneau.toLocalTime());
        if (i == -1 || j == -1 || !estOuvert(creneau.toLocalDate())) {
            return false;
        }
        if (!creneau.isAfter(LocalDateTime.now())) {
            return false; // créneau déjà passé
        }
        return planning[i][j] == null;
    }

    /**
     * Heures disponibles pour un jour donné (tableau éventuellement vide).
     */
    public LocalTime[] heuresDisponibles(LocalDate jour) {
        LocalTime[] tmp = new LocalTime[NB_CRENEAUX];
        int nb = 0;
        for (int i = 0; i < NB_CRENEAUX; i++) {
            if (estDisponible(LocalDateTime.of(jour, heureCreneau(i)))) {
                tmp[nb] = heureCreneau(i);
                nb++;
            }
        }
        LocalTime[] res = new LocalTime[nb];
        for (int k = 0; k < nb; k++) {
            res[k] = tmp[k];
        }
        return res;
    }

    /**
     * Jours disponibles pour une heure donnée (tableau éventuellement vide).
     */
    public LocalDate[] joursDisponibles(LocalTime heure) {
        LocalDate[] tmp = new LocalDate[NB_JOURS];
        int nb = 0;
        for (int j = 0; j < NB_JOURS; j++) {
            if (estDisponible(LocalDateTime.of(jourPlanning(j), heure))) {
                tmp[nb] = jourPlanning(j);
                nb++;
            }
        }
        LocalDate[] res = new LocalDate[nb];
        for (int k = 0; k < nb; k++) {
            res[k] = tmp[k];
        }
        return res;
    }

    // ========================================================================
    //  Recherche de créneaux (affichage des choix + choix du client)
    // ========================================================================

    /**
     * Recherche un créneau pour un jour donné : affiche toutes les heures
     * disponibles ce jour-là, fait choisir une heure au client et retourne
     * le créneau (date et heure) correspondant.
     *
     * @return le créneau choisi, ou null si aucun créneau n'est disponible
     */
    public LocalDateTime rechercher(LocalDate jour) {
        if (indiceJour(jour) == -1) {
            System.out.println("Le " + jour + " n'est pas dans les 7 jours du planning.");
            return null;
        }
        if (!estOuvert(jour)) {
            System.out.println("L'établissement est fermé le lundi " + jour + ".");
            return null;
        }
        LocalTime[] heures = heuresDisponibles(jour);
        if (heures.length == 0) {
            System.out.println("Aucun créneau disponible le " + jour + ".");
            return null;
        }
        System.out.println("Heures disponibles le " + jour + " :");
        for (int k = 0; k < heures.length; k++) {
            System.out.println("  " + (k + 1) + " - " + heures[k]);
        }
        int choix = saisirEntier("Votre choix (1 à " + heures.length + ") : ", 1, heures.length);
        return LocalDateTime.of(jour, heures[choix - 1]);
    }

    /**
     * Recherche un créneau pour une heure donnée : affiche tous les jours
     * disponibles à cette heure-là, fait choisir un jour au client et
     * retourne le créneau (date et heure) correspondant.
     *
     * @return le créneau choisi, ou null si aucun créneau n'est disponible
     */
    public LocalDateTime rechercher(LocalTime heure) {
        if (indiceCreneau(heure) == -1) {
            System.out.println(heure + " ne correspond pas à un créneau (10h00 à 17h30, toutes les demi-heures).");
            return null;
        }
        LocalDate[] jours = joursDisponibles(heure);
        if (jours.length == 0) {
            System.out.println("Aucun jour disponible à " + heure + ".");
            return null;
        }
        System.out.println("Jours disponibles à " + heure + " :");
        for (int k = 0; k < jours.length; k++) {
            System.out.println("  " + (k + 1) + " - " + jours[k] + " (" + jours[k].getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.FRENCH) + ")");
        }
        int choix = saisirEntier("Votre choix (1 à " + jours.length + ") : ", 1, jours.length);
        return LocalDateTime.of(jours[choix - 1], heure);
    }

    /**
     * Saisit un entier compris entre min et max (redemande tant que la
     * saisie est incorrecte).
     */
    private static int saisirEntier(String message, int min, int max) {
        int val = min - 1;
        while (val < min || val > max) {
            System.out.print(message);
            if (clavier.hasNextInt()) {
                val = clavier.nextInt();
            } else {
                clavier.next(); // on ignore la saisie non numérique
            }
        }
        return val;
    }

    // ========================================================================
    //  Gestion des rendez-vous
    // ========================================================================

    /**
     * Ajoute un rendez-vous pour une prestation express.
     *
     * @return le rendez-vous ajouté, ou null si le créneau n'est pas disponible
     */
    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie, boolean interieur) {
        return placer(new RendezVous(client, new PrestationExpress(categorie, interieur), creneau));
    }

    /**
     * Ajoute un rendez-vous pour une prestation véhicule sale.
     *
     * @return le rendez-vous ajouté, ou null si le créneau n'est pas disponible
     */
    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie) {
        return placer(new RendezVous(client, new PrestationSale(categorie), creneau));
    }

    /**
     * Ajoute un rendez-vous pour une prestation véhicule très sale.
     *
     * @return le rendez-vous ajouté, ou null si le créneau n'est pas disponible
     */
    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie, int typeSalissure) {
        return placer(new RendezVous(client, new PrestationTresSale(categorie, typeSalissure), creneau));
    }

    /**
     * Place un rendez-vous dans le planning si son créneau est disponible.
     */
    private RendezVous placer(RendezVous rdv) {
        LocalDateTime creneau = rdv.getCreneau();
        char cat = rdv.getPrestation().getCategorie();
        if (cat != 'A' && cat != 'B' && cat != 'C') {
            return null; // catégorie de véhicule inconnue
        }
        if (rdv.getClient() == null || !estDisponible(creneau)) {
            return null;
        }
        int i = indiceCreneau(creneau.toLocalTime());
        int j = indiceJour(creneau.toLocalDate());
        planning[i][j] = rdv;
        return rdv;
    }
}
