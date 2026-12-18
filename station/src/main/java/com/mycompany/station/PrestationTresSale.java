/*
 * ============================================================================
 *  Projet      : Station de lavage - TP Conception et Programmation Objet
 *  Fichier     : PrestationTresSale.java
 *  Auteurs     : Sylvain COUTURIER
 *                Noa BILONG
 *                Pierre-Alix BOMET
 *                Gauthier DETROUSSEL
 *                Aymane AHAFID
 *  Partie      : 1ère partie
 *  Description : Prestation pour véhicule très sale : mêmes phases que pour
 *                un véhicule sale, mais le prélavage et le lavage subissent
 *                un surcoût dépendant du type de salissure (produit utilisé).
 * ============================================================================
 */
package com.mycompany.station;

public class PrestationTresSale extends PrestationSale {

    // Libellés des types de salissure (indice = type - 1)
    public static final String[] SALISSURES = {
        "taches de nourriture",
        "taches de boue",
        "taches de transpiration",
        "taches de graisse"
    };

    // Surcoût du produit pour chaque type de salissure (indice = type - 1).
    // Ce surcoût s'applique au prélavage ET au lavage.
    private static final double[] SURCOUTS = {3.0, 4.0, 5.0, 6.0};

    private int typeSalissure; // 1 : nourriture, 2 : boue, 3 : transpiration, 4 : graisse

    public PrestationTresSale(char categorie, int typeSalissure) {
        super(categorie);
        this.typeSalissure = typeSalissure;
    }

    public int getTypeSalissure() {
        return typeSalissure;
    }

    /**
     * Surcoût du produit à utiliser pour le type de salissure
     * (0 si le type est inconnu).
     */
    public double surcout() {
        if (typeSalissure >= 1 && typeSalissure <= SURCOUTS.length) {
            return SURCOUTS[typeSalissure - 1];
        }
        return 0;
    }

    /**
     * Prix du prélavage d'un véhicule sale + surcoût du produit.
     */
    @Override
    public double prelavage() {
        return super.prelavage() + surcout();
    }

    /**
     * Prix du lavage selon la catégorie + surcoût du produit.
     */
    @Override
    public double lavage() {
        return super.lavage() + surcout();
    }

    // nettoyage() est hérité de PrestationSale :
    // prélavage + lavage + séchage + intérieur (avec les méthodes redéfinies ci-dessus)

    @Override
    public String getType() {
        return "Prestation véhicule très sale";
    }

    @Override
    public String toString() {
        String libelle = "type inconnu";
        if (typeSalissure >= 1 && typeSalissure <= SALISSURES.length) {
            libelle = SALISSURES[typeSalissure - 1];
        }
        return super.toString() + ", salissure " + typeSalissure + " (" + libelle + ")";
    }
}
