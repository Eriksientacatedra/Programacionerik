package Ejercicios_3;

/*

6.31 Buscar un elemento ★☆☆ BuscarElemento.java

Lee un array de nombres y busca el que diga el usuario, sin distinguir mayúsculas. Si está, muestra su
posición; si no, indícalo.


● Versión 2. Muestra todas las posiciones donde aparece.

*/

import java.util.Scanner;
import java.util.Arrays;

public class Eje6_31 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Introducca un nombre: ");
		String nombre = scanner.nextLine().toLowerCase();
		System.out.println("");
		
		comprobar(nombre);
		
	}
	
	
	public static void comprobar(String nombre) {
		
		String[] nombres = {"erik", "carlos", "javier", "david", "alejandro","erik"};
		int[] posicion=new int[6];
		
		for(int i = 0; i<nombres.length;i++) {
			if(nombre.equals(nombres[i])) {
				posicion[i]++;
			}
		}
		
		int salvar = 0;
		
		
		System.out.print("");
		
		for(int i = 0; i<posicion.length;i++) {
			if(salvar<posicion[i]) {
				salvar=posicion[i];
			}
			
			
		}
		
		
		
		
	}
	
}
