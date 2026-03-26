package partie4;
import java.util.Scanner;
public class EX12 {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez une chaîne : ");
	        String texte = sc.nextLine().toLowerCase(); // mettre en minuscule pour simplifier

	        int compteur = 0;
	        for (int i = 0; i < texte.length(); i++) {
	            char c = texte.charAt(i);
	            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
	                compteur++;
	            }
	        }

	        System.out.println("Le nombre de voyelles est : " + compteur);

	        sc.close();
	    }

}
