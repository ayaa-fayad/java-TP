package partie2;
import java.util.Scanner;

public class EX7 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez la taille du tableau : ");
	        int N = sc.nextInt();

	        int[] tab = new int[N];

	        
	        for (int i = 0; i < N; i++) {
	            System.out.print("Entrez l'élément " + (i + 1) + " : ");
	            tab[i] = sc.nextInt();
	        }

	    
	        int max = tab[0];
	        for (int i = 1; i < N; i++) {
	            if (tab[i] > max) {
	                max = tab[i];
	            }
	        }

	        System.out.println("Le plus grand élément du tableau est : " + max);

	        sc.close();
	    }
}
