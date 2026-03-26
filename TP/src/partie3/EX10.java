package partie3;
import java.util.Scanner;
public class EX10 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int[][] matrice = new int[3][3];
	        int[][] transpose = new int[3][3];

	        // Lire les éléments
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print("Entrez l'élément [" + i + "][" + j + "] : ");
	                matrice[i][j] = sc.nextInt();
	            }
	        }

	        // Calculer la transposée
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                transpose[j][i] = matrice[i][j];
	            }
	        }

	        // Afficher la matrice transposée
	        System.out.println("\nLa matrice transposée est :");
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print(transpose[i][j] + "\t");
	            }
	            System.out.println();
	        }

	        sc.close();
	    }
	
}
