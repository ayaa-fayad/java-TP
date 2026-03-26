package partie3;
import java.util.Scanner;
public class EX9 {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int[][] matrice = new int[3][3];
	        int somme = 0;

	        // Lire les éléments et calculer la somme
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print("Entrez l'élément [" + i + "][" + j + "] : ");
	                matrice[i][j] = sc.nextInt();
	                somme += matrice[i][j];
	            }
	        }

	        System.out.println("La somme de tous les éléments est : " + somme);

	        sc.close();
	    }
	
}
