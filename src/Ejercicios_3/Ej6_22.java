package Ejercicios_3;

/*

6.22 Sumar los elementos ★☆☆ SumarArray.java

Pide cuántos números se van a introducir, guárdalos en un array y muestra la suma. El cálculo, en un
método que reciba el array

*/

import java.util.Scanner;
import java.util.Arrays;

public class Ej6_22 {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
			
			double resultado = 0.0;
			int num = 0; 
			System.out.print("Cuantos numeros vas a introduccir??: ");
			num = scanner.nextInt(); 
			double[] suma = new double [num];
			System.out.println("");
			
			for(int i=0;i<suma.length;i++) {
				suma[i]=scanner.nextDouble();
			}
			
			System.out.println("");
			System.out.print("Ya esta: "+Arrays.toString(suma));
			System.out.println("");
			
			resultado = sumatron(suma);
			System.out.print("La suma es en total: "+resultado);
		
		
		scanner.close();
	}// FINAL MAIN //
	
	public static double sumatron(double[] num) {
		double resultado =0.0;
	
		for(double num2 : num) {
			resultado+=num2;
		}
		
		return resultado;
	}
	
	
	
}// FINAL CLASS //
