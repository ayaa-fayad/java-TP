package partie4;
import java.util.Scanner;
public class EX11 {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez une chaîne : ");
	        String texte = sc.nextLine();

	        System.out.println("La longueur de la chaîne est : " + texte.length());

	        sc.close();
	    }
	
}
