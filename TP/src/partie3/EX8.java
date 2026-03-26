package partie3;
import java.util.Scanner;
public class EX8 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int[][] matrice = new int[3][3];

	        // Lire les éléments
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print("Entrez l'élément [" + i + "][" + j + "] : ");
	                matrice[i][j] = sc.nextInt();
	            }
	        }

	        // Afficher la matrice
	        System.out.println("\nLa matrice est :");
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print(matrice[i][j] + "\t");
	            }
	            System.out.println();
	        }

	        sc.close();
	    }
	
}
