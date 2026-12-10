package Ejercicios_3;

/*

6.26 Invertir un array ★☆☆ InvertirArray.java
Lee cinco palabras en un array de String, cópialas en otro array en orden inverso y muestra ambos.
● Versión 2. Inviértelo sin un segundo array (repasa el ejercicio 6.14 antes).


*/

import java.util.Arrays;

public class Ej6_26 {

	public static void main(String[] args) {
		String[] Array1 = {"Hola","Como","estas","?"};
		
		Array1=nombrereverso(Array1);
		
		System.out.print("Resultado: "+Arrays.toString(Array1));
		
	} // FINAL MAIN //
	
	public static String[] nombrereverso(String[] array) {
		//Primer metodo con dos arrays
		String[] resultado = new String[4];
		int posicion =0;
		
			for(int i=array.length-1;i>=0;i--) {
				//System.out.println(array[i]);
				resultado[posicion] = array[i];
				posicion++;
			}
		return resultado;
	} // FINAL nombrereverso //
	
	
	public static String[] nombrereverso2(String[] array) {
		//Segundo metodo con 1 solo array
		String salvar = "";
		
			for(int i=array.length-1;i>=0;i--) {
				
			}
		return array;
	} // FINAL nombrereverso2 //
	
	
	
} // FINAL CLASS //
