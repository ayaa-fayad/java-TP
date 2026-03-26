package partie1;

	import java.util.Scanner;

	public class EX1 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez un entier : ");
	        int nombre = sc.nextInt();

	        if (nombre > 0) {
	            System.out.println("Positif");
	        } else if (nombre < 0) {
	            System.out.println("Négatif");
	        } else {
	            System.out.println("Nul");
	        }

	        sc.close();
	    }
	}
