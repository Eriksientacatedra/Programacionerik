package Entornos;

public class Cal {
	
	public static void main(String[] args) {
	    System.out.println("SUMAR: " + sumar(10, 5));

	    System.out.println("RESTAR: " + restar(10, 5));

	    System.out.println("MULTIPLICAR: " + multiplicar(10, 5));

	    System.out.println("DIVIDIR: " + dividir(10, 5));

	    System.out.println("¿ES PAR EL 8?: " + esPar(8));

	    System.out.println("¿ES PAR EL 7?: " + esPar(7));
	}
		
	public static int sumar(int a, int b) {
		 return a + b;
		 }
		 public static int restar(int a, int b) {
		 return a - b;
		 }
		 public static int multiplicar(int a, int b) {
		 return a * b;
		 }
		 public static boolean esPar(int numero) {
		 return numero % 2 == 0;
		 }
		 public static int dividir(int a, int b) {
		 return a / b;
		 }}
