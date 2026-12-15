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
		int[] array1= new int[11]; // El array es de los posibles resultados de 0=2 al 10=12

		
		for(int i=0;i<=10000;i++) {
			int suma=lanzamiento();
			array1[suma-2]++;
		}
		
		pintar(array1);
		
		//System.out.print(Arrays.toString(array1));
			
	}
	
	public static int lanzamiento() {
		Random rand = new Random();
		//Numeros aleatorios
				int num1 = rand.nextInt(6)+1;
				int num2 = rand.nextInt(6)+1;
		
			return num1+num2;		
	}
	
	public static void pintar(int[] array) {
		
		for(int i=0;i<array.length;i++) {
			System.out.print(""+(i+2)+": ");
			for(int pp=0;array[i]>=100;pp++) {
				if(array[i]>=100) {
					System.out.print("*");
					array[i]-=100;
				}
			}
			System.out.println("");
		}
		
	}
	
	
}
