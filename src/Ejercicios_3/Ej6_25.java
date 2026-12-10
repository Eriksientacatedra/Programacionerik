package Ejercicios_3;

/*
 
 6.25 Suma de dos arrays ★☆☆ SumarArrays.java

Pide los cinco valores de dos arrays y calcula un tercero en el que cada elemento sea la suma de los
que ocupan la misma posición en los otros dos. Escribe un método que reciba dos arrays y devuelva el
array suma.
 
*/

import java.util.Arrays;

public class Ej6_25 {

	public static void main(String[] args) {
		int[] array1 = {1,2,3,4,5};
		int[] array2 = {10,20,30,40,50};
		int[] array3 = new int[5];
		
		array3=sumatron(array1,array2);
		
		System.out.print("Resultado: "+Arrays.toString(array3));
		
	} // final main //
	
	public static int[] sumatron(int[] array1,int[] array2) {
		int[] array3 = new int[5];
		
		for(int i=0;i<array3.length;i++) {
			array3[i]=array1[i]+array2[i];
		}
		
		return array3;
	}
	
}
