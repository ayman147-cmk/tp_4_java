
public class Etudiant {
	private static int compteur=0;
	private final int id;
	private String nom;
	private String prenom;
	private double[] notes;
	private int nbNotes;
	
	// constructeur 
		public Etudiant(String nom, String prenom) {
			this.id = ++compteur;
			this.nom = nom;
			this.prenom = prenom;
			this.notes = new double[5];
			this.nbNotes = 0;
		}
	// ajouterNote(double note)

	public void ajouterNote(double note) {
	    if (nbNotes == notes.length) {
	        double[] tmp = new double[notes.length * 2];
	        System.arraycopy(notes, 0, tmp, 0, notes.length);
	        notes = tmp;
	    }
	    notes[nbNotes++] = note;
	}
	//calculer moyenne
	public double calculerMoyenne() {
	    if (nbNotes == 0) return 0.0;
	    double somme = 0;
	    for (int i = 0; i < nbNotes; i++) {
	        somme += notes[i];
	    }
	    return somme / nbNotes;
	}
	//methode afficher note 
	
	public void afficherNotes() {
	    System.out.print("Notes de " + nom + " " + prenom + " : ");
	    for (int i = 0; i < nbNotes; i++) {
	        System.out.print(notes[i]);
	        if (i < nbNotes - 1) System.out.print(", ");
	    }
	    System.out.println();
	}
// tostring :
	@Override
	public String toString() {
	    return "Etudiant[id=" + id +
	           ", nom=" + nom +
	           ", prenom=" + prenom +
	           ", moyenne=" + String.format("%.2f", calculerMoyenne()) +
	           "]";
	}
}



/*
package com.example.tp;

public class Main {

	public static void main(String[] args) {
		// creation de 2 etudaiant ( objet)
		Etudiant e1 = new Etudiant("Ayman", "Sakyoud");
		Etudiant e2 = new Etudiant("Mohammed", "Lachgar");
		
		
		// Ajouter des notes 
		e1.ajouterNote(14.5);
		e1.ajouterNote(12.0);
		e1.ajouterNote(16.0);
		e2.ajouterNote(10.0);
		e2.ajouterNote(13.5);
		
		//Afficher des notes et moyesnnes :
		e1.afficherNotes();
		System.out.println(e1);
		
		e2.afficherNotes();
		System.out.println(e2);
	}

}

*/
/*
Notes de Ayman Sakyoud : 14.5, 12.0, 16.0
Etudiant[id=1, nom=Ayman, prenom=Sakyoud, moyenne=14,17]
Notes de Mohammed Lachgar : 10.0, 13.5
Etudiant[id=2, nom=Mohammed, prenom=Lachgar, moyenne=11,75]
*/