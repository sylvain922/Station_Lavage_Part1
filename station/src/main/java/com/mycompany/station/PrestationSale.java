/*
 * ============================================================================
 *  Projet      : Station de lavage - TP Conception et Programmation Objet
 *  Fichier     : PrestationSale.java
 *  Auteurs     : Sylvain COUTURIER
 *                Noa BILONG
 *                Pierre-Alix BOMET
 *                Gauthier DETROUSSEL
 *                Aymane AHAFID
 *  Partie      : 1ère partie
 *  Description : Prestation pour véhicule sale : prélavage + lavage +
 *                séchage, nettoyage de l'intérieur toujours inclus.
 * ============================================================================
 */
package com.mycompany.station;

public class PrestationSale extends Prestation {

    public PrestationSale(char categorie) {
        super(categorie);
    }

    /**
     * Prix du prélavage : 5 € en catégorie A, +50 % en B, +75 % en C.
     */
    @Override
    public double prelavage() {
        return PRIX_PRELAVAGE * majorationLavage();
    }

    /**
     * Prix total : prélavage + lavage + séchage + intérieur.
     */
    @Override
    public double nettoyage() {
        return prelavage() + lavage() + sechage() + interieur();
    }

    @Override
    public String getType() {
        return "Prestation véhicule sale";
    }
}
