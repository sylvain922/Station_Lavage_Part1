/*
 * ============================================================================
 *  Projet      : Station de lavage - TP Conception et Programmation Objet
 *  Fichier     : Client.java
 *  Auteurs     : Sylvain COUTURIER
 *                Noa BILONG
 *                Pierre-Alix BOMET
 *                Gauthier DETROUSSEL
 *                Aymane AHAFID
 *  Partie      : 1ère partie
 *  Description : Client de l'établissement (numéro, nom, téléphone et,
 *                éventuellement, adresse électronique).
 * ============================================================================
 */
package com.mycompany.station;

public class Client {

    private int numero;        // numéro du client (attribué automatiquement)
    private String nom;        // nom du client
    private String telephone;  // numéro de téléphone
    private String email;      // adresse électronique (null si non renseignée)

    /**
     * Crée un client sans adresse électronique.
     */
    public Client(int numero, String nom, String telephone) {
        this.numero = numero;
        this.nom = nom;
        this.telephone = telephone;
        this.email = null;
    }

    /**
     * Crée un client avec une adresse électronique.
     */
    public Client(int numero, String nom, String telephone, String email) {
        this(numero, nom, telephone);
        this.email = email;
    }

    public int getNumero() {
        return numero;
    }

    public String getNom() {
        return nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    /**
     * Compare deux clients selon l'ordre lexicographique de leur nom
     * (sans tenir compte des majuscules), puis de leur numéro de téléphone
     * en cas d'homonymie.
     *
     * @param autre le client auquel on se compare
     * @return true si le client appelant doit être placé après autre
     *         dans le tableau des clients, false sinon
     */
    public boolean placerApres(Client autre) {
        int comp = this.nom.compareToIgnoreCase(autre.nom);
        if (comp == 0) {
            comp = this.telephone.compareTo(autre.telephone);
        }
        return comp > 0;
    }

    @Override
    public String toString() {
        String ch = "Client n°" + numero + " : " + nom + ", tél. " + telephone;
        if (email != null) {
            ch += ", email " + email;
        }
        return ch;
    }
}
