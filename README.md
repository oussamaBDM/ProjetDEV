# Le Jeu de la Dame

## Binôme
Projet réalisé par :
* **Oussama**
* **Birame**

## Présentation du projet
**Le Jeu de la Dame** est un jeu de plateau interactif alliant la stratégie classique des dames à un défi de culture générale. Deux joueurs s'affrontent sur un plateau de 8x8 cases : l'armée des **Blancs (♟)** contre l'armée des **Noirs (♙)**.

### Le concept unique :
Pour avoir le droit de déplacer un pion, le joueur doit impérativement :
1. **Répondre correctement** à une question de quiz à choix multiples.
2. **Répondre rapidement** : le joueur dispose de moins de **20 secondes** pour valider sa réponse, sans quoi le tour est perdu.

### Fonctionnalités :
* **Déplacements stratégiques** : Gestion des pions et promotion en **Reine** lorsque le bout du plateau est atteint.
* **Difficulté évolutive** : Les questions deviennent de plus en plus complexes au fil de la progression (Niveaux Facile, Moyen, Difficile).
* **Système de chrono** : Intégration de la fonction getTime() pour valider la réactivité des joueurs.
* **Thèmes personnalisés** : Chargement dynamique de questions via des fichiers CSV (Mathématique, Culture Générale).
* **Animations ASCII** : Visuels immersifs pour le menu, les victoires et les défaites.

## Capture (shots)

Pour ce qui est des shots donc des captures nous avons décider de les nommés c+ un nombre.
Le 'c' designe capture et l enombre l'ordre dans lequel le jeu se déroule.


## Utilisation du logiciel

Afin d'utiliser le projet, tapez les commandes suivantes depuis le répertoire `src` :

### 1. Compilation
```bash
ijava compile Jeu.java
ijava execute Jeu
```

## Répetoire