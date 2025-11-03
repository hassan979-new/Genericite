
# 🧮 Généricité

## 📘 Description

Ce document regroupe plusieurs projets Java illustrant la conception de structures de données génériques, homogènes et hétérogènes, avec encapsulation, affichage structuré, et conversion dynamique :

- Triplet et Quadruplet : structures homogènes avec égalité et affichage

- TripletH : structure hétérogène typée avec conversion en liste

- MultiTuple : structure libre acceptant des éléments variés

## 📂 Project Structure
````
projets/
├── TripletHomogene/
│   ├── Triplet.java
│   ├── Quadruplet.java
│   └── TestTriplet.java
├── TripletHeterogene/
│   ├── TripletH.java
│   ├── MultiTuple.java
│   └── TestTripletH.java
└── README.md
````


## ⚙️ Features

### **1.** TripletHomogene – Structures génériques à type unique
#### Classe Triplet<T>
- Attributs privés : premier, deuxieme, troisieme

- Constructeur Triplet(T, T, T) : initialise les trois éléments

Méthodes :

- getPremier(), getDeuxieme(), getTroisieme() : accesseurs

- affiche() : affiche les trois éléments dans un format structuré

- equals(Object) / hashCode() : comparaison et hachage basés sur les trois éléments

- swap(int, int) : méthode présente mais non implémentée

#### Classe Quadruplet<T>
- Attributs privés : premier, deuxieme, troisieme, quatrieme

- Constructeur Quadruplet(T, T, T, T) : initialise les quatre éléments

Méthodes :

- getPremier() à getQuatrieme() : accesseurs

- affiche() : affiche les quatre éléments

- equals(Object) / hashCode() : comparaison et hachage

#### Classe TestTriplet
- Création et affichage de plusieurs Triplet et Quadruplet

- Comparaison d’objets et vérification de hachage

- Affichage des éléments individuels

### **2.** TripletHeterogene – Structures génériques à types multiples
#### Classe TripletH<A, B, C>
- Contraintes : chaque type doit implémenter Comparable

- Attributs privés : premier, second, troisieme

- Constructeur TripletH(A, B, C) : initialise les trois éléments

Méthodes :

- getPremier(), getSecond(), getTroisieme() : accesseurs

- toList() : retourne les éléments sous forme de List<Object>

- affiche() : affiche les éléments dans un format structuré

#### Classe MultiTuple
- Attribut privé : List<Object> elements

- Constructeur MultiTuple(Object...) : accepte un nombre variable d’éléments

Méthodes :

- getElements() : retourne la liste des éléments

- affiche() : affiche tous les éléments

#### Classe TestTripletH
- Création de plusieurs TripletH avec types variés

- Conversion en liste et affichage

- Création d’un MultiTuple avec éléments hétérogènes


## 🖥️ Example Execution


###  Triplet homogène :
- <img width="480" height="504" alt="image" src="https://github.com/user-attachments/assets/de8859aa-1e20-4262-97d5-91ececebbebf" />
###  Triplet hétérogène : 
- <img width="480" height="504" alt="image" src="https://github.com/user-attachments/assets/276290c0-9c59-4cd3-858a-124b13cdc4c2" />
## 💡 Concepts Practiced

- EGénéricité homogène (Triplet<T>) et hétérogène (TripletH<A,B,C>)

- Encapsulation et immutabilité des structures

- Surcharge des méthodes equals() et hashCode()

- Utilisation de List<Object> pour regrouper des types variés

## 🧑‍💻 Author

- 👤 Agouram Hassan
- 🏫 Programmation orientée objet : java
- 🎓 Instructor	Mr.LACHGAR
- 📅 03	novembre 2025
