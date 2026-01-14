package zadaca24;

import java.util.Scanner;

public class kalkulator {
	

	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        Scanner scan = new Scanner(System.in);

	        System.out.println("Vnesi go prviot broj:");
	        double a = input.nextDouble();

	        System.out.println("Vnesi ja posakuvanata operacija:");
	        String operacija = scan.nextLine();

	        System.out.println("Vnesi ja vtorata brojka:");
	        double b = input.nextDouble();

	        double rezultat = 0;

	        switch (operacija) {
	            case "+":
	                rezultat = a + b;
	                break;
	            case "-":
	                rezultat = a - b;
	                break;
	            case "*":
	                rezultat = a * b;
	                break;
	            case "/":
	                rezultat = a / b;
	                break;
	            default:
	                System.out.println("Nepoznata operacija.");
	                return;
	        }

	        System.out.println("Rezultatot e: " + rezultat);
	    }
}