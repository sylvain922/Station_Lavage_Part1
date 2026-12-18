# Projet Station de lavage - 1ère partie

**Auteurs :** Sylvain COUTURIER, Noa BILONG, Pierre-Alix BOMET, Gauthier DETROUSSEL, Aymane AHAFID

## Description
Gestion d'une station de lavage manuel : clients, prestations (express, véhicule sale, véhicule très sale), calcul des prix et rendez-vous sur les 7 jours suivants (ouvert de 10h à 18h, fermé le lundi, créneaux toutes les 30 min).

## Classes
- `Client` : numéro, nom, téléphone, email (facultatif), `placerApres`
- `Prestation` (abstraite), `PrestationExpress`, `PrestationSale`, `PrestationTresSale` : `lavage`, `sechage`, `prelavage`, `nettoyage`
- `RendezVous` : client, prestation, prix, créneau
- `Etablissement` : clients triés (tableau 1D), planning `[16 créneaux][7 jours]`, méthodes `rechercher` et `ajouter`
- `Main` : jeu de tests de la 1ère partie

## Lancer
Ouvrir le dossier `station` dans NetBeans (projet Maven) puis *Run*, ou :
```
mvn compile exec:java
```

## Choix
Surcoût produit des salissures (types 1 à 4) : 3, 4, 5, 6 €, ajouté au prélavage et au lavage.
