package resol.TuApellidoM;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Menú Trabajo Práctico 3 ---");
            System.out.println("1. Ejercicio 1 (Primos)");
            System.out.println("2. Ejercicio 2 (Matriz NxN)");
            System.out.println("3. Ejercicio 3 (Cadena y caracteres)");
            System.out.println("4. Ejercicio 4 (Días entre fechas)");
            System.out.println("5. Ejercicio 5 (Binario)");
            System.out.println("6. Ejercicio 6 (Cifrado César)");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) { // 
                case 1: Ejercicio1.ejecutar(); break;
                case 2: Ejercicio2.ejecutar(); break;
                case 3: Ejercicio3.ejecutar(); break;
                case 4: Ejercicio4.ejecutar(); break;
                case 5: Ejercicio5.ejecutar(); break;
                case 6: Ejercicio6.ejecutar(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        
        scanner.close();
    }
}