package paquete;

import java.util.Scanner;

public class ControlVersiones {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce un valor numerico: ");
		int valor = sc.nextInt();
		
		System.out.println("El valor introducido es: "+valor);
	}
}