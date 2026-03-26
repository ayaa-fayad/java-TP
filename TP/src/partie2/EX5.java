package partie2;
import java.util.Scanner;
public class EX5 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez la taille du tableau : ");
	        int N = sc.nextInt();

	        int[] tab = new int[N];

	        for (int i = 0; i < N; i++) {
	            System.out.print("Entrez l'élément " + (i + 1) + " : ");
	            tab[i] = sc.nextInt();
	        }

	        System.out.println("Les éléments du tableau sont :");
	        for (int i = 0; i < N; i++) {
	            System.out.println(tab[i]);
	        }

	        sc.close();
	    }
}
