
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
