/*
 * ============================================================================
 *  Projet      : Station de lavage - TP Conception et Programmation Objet
 *  Fichier     : Prestation.java
 *  Auteurs     : Sylvain COUTURIER
 *                Noa BILONG
 *                Pierre-Alix BOMET
 *                Gauthier DETROUSSEL
 *                Aymane AHAFID
 *  Partie      : 1ère partie
 *  Description : Classe mère (abstraite) de toutes les prestations.
 *                Toute prestation connaît la catégorie du véhicule
 *                (A : citadines, B : berlines, C : monospaces et 4x4).
 * ============================================================================
 */
package com.mycompany.station;

public abstract class Prestation {

    // Tarifs de base (véhicule de catégorie A)
    protected static final double PRIX_LAVAGE = 20.0;
    protected static final double PRIX_SECHAGE = 10.0;
    protected static final double PRIX_PRELAVAGE = 5.0;
    protected static final double PRIX_INTERIEUR_AB = 30.0;
    protected static final double PRIX_INTERIEUR_C = 40.0;

    protected char categorie; // 'A', 'B' ou 'C'

    public Prestation(char categorie) {
        this.categorie = Character.toUpperCase(categorie);
    }

    public char getCategorie() {
        return categorie;
    }

    /**
     * Prix du lavage : 20 € en catégorie A, +50 % en B, +75 % en C.
     */
    public double lavage() {
        return PRIX_LAVAGE * majorationLavage();
    }

    /**
     * Prix du séchage : 10 € en catégorie A, +5 % en B, +10 % en C.
     */
    public double sechage() {
        double prix = PRIX_SECHAGE;
        if (categorie == 'B') {
            prix = prix * 1.05;
        } else if (categorie == 'C') {
            prix = prix * 1.10;
        }
        return prix;
    }

    /**
     * Prix du prélavage. Par défaut, une prestation ne comprend pas de
     * prélavage : la méthode est redéfinie dans les classes concernées.
     */
    public double prelavage() {
        return 0;
    }

    /**
     * Prix du nettoyage de l'intérieur (sièges et moquette) :
     * 30 € en catégories A et B, 40 € en catégorie C.
     */
    public double interieur() {
        if (categorie == 'C') {
            return PRIX_INTERIEUR_C;
        }
        return PRIX_INTERIEUR_AB;
    }

    /**
     * Coefficient de majoration commun au lavage et au prélavage :
     * 1 en catégorie A, 1,5 en B et 1,75 en C.
     */
    protected double majorationLavage() {
        if (categorie == 'B') {
            return 1.5;
        } else if (categorie == 'C') {
            return 1.75;
        }
        return 1.0;
    }

    /**
     * Prix total de la prestation : somme des prix des phases incluses.
     */
    public abstract double nettoyage();

    /**
     * Nom du type de prestation (pour l'affichage).
     */
    public abstract String getType();

    @Override
    public String toString() {
        return getType() + " - catégorie " + categorie;
    }
}
