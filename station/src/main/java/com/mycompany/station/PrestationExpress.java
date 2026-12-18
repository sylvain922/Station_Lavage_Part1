/*
 * ============================================================================
 *  Projet      : Station de lavage - TP Conception et Programmation Objet
 *  Fichier     : PrestationExpress.java
 *  Auteurs     : Sylvain COUTURIER
 *                Noa BILONG
 *                Pierre-Alix BOMET
 *                Gauthier DETROUSSEL
 *                Aymane AHAFID
 *  Partie      : 1ère partie
 *  Description : Prestation express : lavage + séchage, et nettoyage de
 *                l'intérieur seulement si le client le demande.
 * ============================================================================
 */
package com.mycompany.station;

public class PrestationExpress extends Prestation {

    private boolean nettoyageInterieur; // true si l'intérieur doit être nettoyé

    public PrestationExpress(char categorie, boolean nettoyageInterieur) {
        super(categorie);
        this.nettoyageInterieur = nettoyageInterieur;
    }

    public boolean isNettoyageInterieur() {
        return nettoyageInterieur;
    }

    /**
     * Prix total : lavage + séchage (+ intérieur si demandé).
     */
    @Override
    public double nettoyage() {
        double total = lavage() + sechage();
        if (nettoyageInterieur) {
            total = total + interieur();
        }
        return total;
    }

    @Override
    public String getType() {
        return "Prestation express";
    }

    @Override
    public String toString() {
        String ch = super.toString();
        if (nettoyageInterieur) {
            ch += ", avec nettoyage intérieur";
        } else {
            ch += ", sans nettoyage intérieur";
        }
        return ch;
    }
}
