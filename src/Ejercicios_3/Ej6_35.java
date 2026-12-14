package Ejercicios_3;

/*
 * 
6.35 Frecuencias de dos dados ★★☆ FrecuenciaDados.java

Simula 10 000 lanzamientos de dos dados y cuenta cuántas veces sale cada suma (de 2 a 12) usando
un array de contadores en el que la suma sea el índice. Muestra los resultados y un histograma con un
asterisco por cada 100 apariciones.

*/

import java.util.Random;
import java.util.Arrays;

public class Ej6_35 {

	public static void main(String[] args) {
		//Arrays
		int[] array1= new int[12]; // El array es de los posibles resultados de 0=2 al 10=12
		int resultado;
		
		for(int i=0;i<=10000;i++) {
			resultado=lanzamiento();
			if( resultado == 2) {
				array1[0]++;
			}
			else if( resultado == 3) {
				array1[1]++;
			}
			else if( resultado == 4) {
				array1[2]++;
			}
			else if( resultado == 5) {
				array1[3]++;
			}
			else if( resultado == 6) {
				array1[4]++;
			}
			else if( resultado == 7) {
				array1[5]++;
			}
			else if( resultado == 8) {
				array1[6]++;
			} //Aqui
			else if( resultado == 3) {
				array1[1]++;
			}
			else if( resultado == 4) {
				array1[2]++;
			}
			else if( resultado == 5) {
				array1[3]++;
			}
			else if( resultado == 6) {
				array1[4]++;
			}
			else if( resultado == 7) {
				array1[5]++;
			}
			else if( resultado == 8) {
				array1[6]++;
			}
			
			
		}
		
		
		
		//System.out.print(Arrays.toString(array1));
			
	}
	
	public static int lanzamiento() {
		Random rand = new Random();
		//Numeros aleatorios
				int num1 = rand.nextInt(6)+1;
				int num2 = rand.nextInt(6)+1;
		
			return num1+num2;
				
	}
	
	public static void pintar() {
		
		
	}
	
	
}
