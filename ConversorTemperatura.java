package cl.skilnest.ejemplos;
/**
 * 
 * La clase ConversorTemperatura permite convertir una temperatura
 * ingresada en grados Celsius a grados Fahrenheit.
 * <p>
 * El programa solicita la temperatura en Celsius al usuario,
 * realiza la conversión y muestra el resultado por consola.
 * </p>
 * 
 * @author Andrea Correa
 * @version 1.0
 */

import java.util.Scanner;

public class ConversorTemperatura {
	
	 /**
     * Método principal que ejecuta el programa de conversión.
     * 
     * 
     */

	public static void main(String[] args) {
		
		// Crear objeto Scanner para leer datos desde consola
		Scanner scanner = new Scanner(System.in);
		
	    // Solicitar temperatura en Celsius
		System.out.println("Ingresa los grados Celsius a convertir: ");
		double temperaturaCelsius = scanner.nextDouble();
		
		 // Punto de interrupción sugerido en la siguiente línea
		double temperaturaFahrenheit = (temperaturaCelsius * 9/5 ) + 32 ; 
		
		 // Mostrar el resultado
		System.out.println("Son " + temperaturaFahrenheit + " °F equivalen a  " + temperaturaCelsius + "°C");
		
		 // Cerrar el Scanner
        scanner.close();
		

	}

}
