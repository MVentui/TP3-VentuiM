public class Ejercicio1 {
    
}
package resol.TuApellidoM;

import java.util.Scanner;

public class Ejercicio1 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10]; // 
        
        System.out.println("Ingresa 10 números enteros:");
        for (int i = 0; i < 10; i++) {
            numeros[i] = sc.nextInt(); // 
        }
        
        double promedio = calcularPromedioPrimos(numeros); // 
        System.out.println("El promedio de los números primos es: " + promedio);
    }

    public static boolean esPrimo(int n) { // 
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static double calcularPromedioPrimos(int[] arr) { // 
        int suma = 0;
        int contador = 0;
        for (int num : arr) {
            if (esPrimo(num)) {
                suma += num;
                contador++;
            }
        }
        return contador == 0 ? 0 : (double) suma / contador;
    }
}