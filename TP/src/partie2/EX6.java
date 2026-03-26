package partie2;
import java.util.Scanner;
public class EX6 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int[] tab = new int[10];

	        for (int i = 0; i < 10; i++) {
	            System.out.print("Entrez l'élément " + (i + 1) + " : ");
	            tab[i] = sc.nextInt();
	        }

	        System.out.print("Entrez le nombre à rechercher : ");
	        int nombre = sc.nextInt();

	        int position = -1; // -1 signifie "non trouvé"
	        for (int i = 0; i < 10; i++) {
	            if (tab[i] == nombre) {
	                position = i;
	                break; // arreter
	            }
	        }

	        if (position != -1) {
	            System.out.println("Le nombre " + nombre + " se trouve à la position : " + (position + 1));
	        } else {
	            System.out.println("Le nombre " + nombre + " n'est pas dans le tableau.");
	        }

	        sc.close();
	    }
}
