/*
 * ============================================================================
 *  Projet      : Station de lavage - TP Conception et Programmation Objet
 *  Fichier     : RendezVous.java
 *  Auteurs     : Sylvain COUTURIER
 *                Noa BILONG
 *                Pierre-Alix BOMET
 *                Gauthier DETROUSSEL
 *                Aymane AHAFID
 *  Partie      : 1ère partie
 *  Description : Rendez-vous d'un client : client concerné, prestation
 *                choisie, prix de la prestation et créneau (date et heure).
 * ============================================================================
 */
package com.mycompany.station;

import java.time.LocalDateTime;

public class RendezVous {

    private Client client;          // client concerné
    private Prestation prestation;  // prestation choisie
    private double prix;            // prix de la prestation
    private LocalDateTime creneau;  // date et heure du rendez-vous (attribut ajouté)

    public RendezVous(Client client, Prestation prestation, LocalDateTime creneau) {
        this.client = client;
        this.prestation = prestation;
        this.creneau = creneau;
        this.prix = prestation.nettoyage();
    }

    public Client getClient() {
        return client;
    }

    public Prestation getPrestation() {
        return prestation;
    }

    public double getPrix() {
        return prix;
    }

    public LocalDateTime getCreneau() {
        return creneau;
    }

    @Override
    public String toString() {
        return "RDV du " + creneau.toLocalDate() + " à " + creneau.toLocalTime()
                + " | " + client.getNom() + " (n°" + client.getNumero() + ")"
                + " | " + prestation
                + " | prix : " + String.format("%.2f", prix) + " €";
    }
}
