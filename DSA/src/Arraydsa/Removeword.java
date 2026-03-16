package Arraydsa;
import java.util.Scanner;

public class Removeword {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the sentence: ");
	        String sentence = sc.nextLine();

	        System.out.print("Enter the word to remove: ");
	        String word = sc.next();

	        String[] words = sentence.split(" ");
	        String result = "";

	        for (String w : words) {
	            if (!w.equals(word)) {
	                result += w + " ";
	            }
	        }

	        System.out.println("Result: " + result.trim());
	        sc.close();
	    }
	}

