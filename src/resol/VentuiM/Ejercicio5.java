package resol.TuApellidoM;

import java.util.Scanner;

public class Ejercicio5 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");
        int numero = sc.nextInt(); // [cite: 25]

        if (numero >= 0) {
            String binario = convertirABinario(numero); // [cite: 26]
            System.out.println("El número en binario es: " + binario);
        } else {
            System.out.println("El número debe ser positivo.");
        }
    }

    public static String convertirABinario(int decimal) { // [cite: 26]
        if (decimal == 0) return "0";
        String binario = "";
        
        while (decimal > 0) { // Logica manual [cite: 27]
            int resto = decimal % 2; // [cite: 28]
            binario = resto + binario; // Leer restos en orden inverso [cite: 29]
            decimal /= 2; // [cite: 28]
        }
        return binario;
    }
}