package Ejercicios_3;
/*
6.36 La letra más frecuente ★★☆ LetraFrecuente.java

Pide un texto y muestra cuántas veces aparece cada letra (sin distinguir mayúsculas) y cuál es la más
frecuente. Usa un array de 26 contadores: la posición de cada letra es c - 'a'.

*/


import java.util.Scanner;
import java.util.Arrays;

public class Ej6_36 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Buenas tardes: ");
		String frase= scanner.nextLine().toLowerCase();
		
		contar(frase);
		
		scanner.close();
	}//FINAL MAIN //
	
	
	public static void contar(String frase) {
		char[] abecedario = {
			    'a', 'b', 'c', 'd', 'e', 'f', 'g',
			    'h', 'i', 'j', 'k', 'l', 'm', 'n',
			    'o', 'p', 'q', 'r', 's', 't',
			    'u', 'v', 'w', 'x', 'y', 'z'};
		
		int[] contar = new int[26];
	
		for(int i=0;i<frase.length();i++) {
			for(int pp=0;pp<abecedario.length;pp++) {
				if(frase.charAt(i)==abecedario[pp]) {
					contar[pp]++;
				}
			}
		}
		
		int salvar = 0;
		int posicion=0;
		
		for(int i=0;i<contar.length;i++) {
				if(salvar<contar[i]) {
					salvar=contar[i];
					posicion = i;
				}
		}
		
		System.out.print(Arrays.toString(abecedario));
		System.out.println("");
		System.out.print(Arrays.toString(contar));
		
		System.out.println("");
		System.out.println("");
		System.out.print("La letra más usada es: "+abecedario[posicion]+" usada un total de: "+contar[posicion]+" veces");
		
	}// FINAL DEL METODO CONTAR //
	
	
	
}//FINAL CLASS//
