# TPPressing – Gestion d'un pressing en Java

Projet réalisé dans le cadre du cours de programmation objet en Java (EPF, 2e année, groupe HB).

**Auteurs :** Appoline HENNER-DEBLADIS et Maxenn LUCAS
**Dépôt suivi avec Git/GitHub dans le cadre du TP CN3.**

## Contexte

Un pressing reçoit des vêtements de ses clients et propose plusieurs types de nettoyage.
Le programme permet de gérer les clients, d'enregistrer les dépôts de vêtements, de calculer
le prix de chaque prestation et de suivre la récupération des vêtements. Les données sont
sauvegardées dans des fichiers texte pour être retrouvées au lancement suivant.

## Objectifs

- Mettre en pratique la programmation objet : classes, encapsulation, constructeurs surchargés.
- Utiliser l'héritage et une classe abstraite (`Prestation`) avec redéfinition de méthodes.
- Manipuler des tableaux d'objets (ajout trié des clients, recherche).
- Lire et écrire des fichiers texte (`FileReader`, `BufferedReader`, `FileWriter`).
- Utiliser les dates avec `LocalDate` et `LocalDateTime`.

## Fonctionnalités réalisées

- Ajout de clients (avec ou sans email), rangés par ordre alphabétique puis par téléphone.
- Recherche d'un client par nom et téléphone.
- Trois types de prestations, pour trois catégories de vêtements (A léger, B moyen, C lourd) :
  - **Express** : lavage + séchage, repassage en option ;
  - **Standard** : détachage + lavage + séchage + repassage ;
  - **Intensive** : comme la standard, avec une majoration du lavage et du détachage
    selon le type de tache (sueur +10 %, vin +20 %, graisse +30 %, encre +40 %).
- Calcul automatique du prix à partir du tableau des tarifs.
- Dépôt de vêtements (numéro et date/heure automatiques) et retrait (date de récupération enregistrée).
- Liste des dépôts d'une date donnée, et des dépôts d'un client entre deux dates.
- Sauvegarde et chargement des clients (`FichierClients.txt`) et des dépôts (`FichierDepots.txt`).
- Menu interactif dans la console.

## Technologies utilisées

- Java (JDK 21 ou plus récent)
- NetBeans (projet Ant : `build.xml`, dossier `nbproject/`)
- Git et GitHub pour le suivi des versions

## Organisation des fichiers

```
src/tppressing/
    TPPressing.java          programme principal (menu)
    Etablissement.java       gestion des clients, des dépôts et des fichiers
    Client.java              un client
    Depot.java               un dépôt de vêtement
    Prestation.java          classe abstraite commune aux prestations
    PrestationExpress.java
    PrestationStandard.java
    PrestationIntensive.java (hérite de PrestationStandard)
FichierClients.txt           clients enregistrés
FichierDepots.txt            dépôts enregistrés
```

## Ouvrir et exécuter le projet

**Avec NetBeans :** *File → Open Project*, choisir le dossier du dépôt, puis *Run* (F6).

**En ligne de commande**, depuis le dossier du dépôt :

```
javac -d build/classes src/tppressing/*.java
java -cp build/classes tppressing.TPPressing
```

Le programme doit être lancé depuis le dossier qui contient `FichierClients.txt` et
`FichierDepots.txt`. Au lancement, le menu suivant s'affiche :

```
1 : deposer
2 : retirer
3 : lister les depots d'une date
4 : lister les depots d'un client entre deux dates
5 : afficher
0 : quitter
```

Les dates se saisissent au format `aaaa-mm-jj`. En quittant (choix 0), les clients et les
dépôts sont enregistrés dans les fichiers texte.
