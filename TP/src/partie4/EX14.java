package partie4;
import java.util.Scanner;
public class EX14 {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez une chaîne : ");
	        String texte = sc.nextLine().toLowerCase().replaceAll("\\s+", ""); // minuscule + enlever espaces

	        boolean palindrome = true;
	        int n = texte.length();
	        for (int i = 0; i < n / 2; i++) {
	            if (texte.charAt(i) != texte.charAt(n - 1 - i)) {
	                palindrome = false;
	                break;
	            }
	        }

	        if (palindrome) {
	            System.out.println("La chaîne est un palindrome.");
	        } else {
	            System.out.println("La chaîne n'est pas un palindrome.");
	        }

	        sc.close();
	    }

}
