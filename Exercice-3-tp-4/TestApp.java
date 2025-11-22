
public class TestApp {

	public static void main(String[] args) {

		
        Categorie[] categories = new Categorie[2];
        categories[0] = new Categorie("Ordinateur Portable", "O PR");
        categories[1] = new Categorie("Ordinateur Poste", "O PO");

        
        Article[] articles = new Article[4];
        articles[0] = new Article(14, "DELL INSPIRON", categories[0]);
        articles[1] = new Article(4, "SONY VAIO", categories[0]);
        articles[2] = new Article(74, "TERRA", categories[1]);
        articles[3] = new Article(785, "HP Compaq", categories[1]);

        
        for (int i = 0; i < categories.length; i++) {
            Categorie cat = categories[i];
            System.out.println(cat.getLibelle() + " :");

            for (int j = 0; j < articles.length; j++) {
                if (articles[j].getCategorie().getId() == cat.getId()) {
                    System.out.println("  - " + articles[j]);
                }
            }

            System.out.println();
        }
	}

}




/*

Microsoft Windows [version 10.0.19045.6466]
(c) Microsoft Corporation. Tous droits réservés.

C:\Users\USER\Desktop\java-tp-4\Exercice-3-tp-4>javac Article.java

C:\Users\USER\Desktop\java-tp-4\Exercice-3-tp-4>java Main
Error: Could not find or load main class Main
Caused by: java.lang.ClassNotFoundException: Main

C:\Users\USER\Desktop\java-tp-4\Exercice-3-tp-4>javac TestApp.java

C:\Users\USER\Desktop\java-tp-4\Exercice-3-tp-4>java TestApp
Ordinateur Portable :
  - 1 14 DELL INSPIRON
  - 2 4 SONY VAIO

Ordinateur Poste :
  - 3 74 TERRA
  - 4 785 HP Compaq


C:\Users\USER\Desktop\java-tp-4\Exercice-3-tp-4>


*/
