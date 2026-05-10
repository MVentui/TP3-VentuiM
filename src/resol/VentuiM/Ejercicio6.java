package resol.TuApellidoM;

import java.util.Scanner;

public class Ejercicio6 {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el mensaje a cifrar: ");
        String mensaje = sc.nextLine();
        System.out.print("Ingrese el desplazamiento: ");
        int desplazamiento = sc.nextInt(); // [cite: 33]

        String cifrado = cifradoCesar(mensaje, desplazamiento);
        System.out.println("Mensaje cifrado: " + cifrado);
    }

    public static String cifradoCesar(String texto, int desplazamiento) {
        StringBuilder resultado = new StringBuilder();
        
        for (int i = 0; i < texto.length(); i++) { // [cite: 31]
            char caracter = texto.charAt(i);
            
            if (Character.isLetter(caracter)) {
                char base = Character.isLowerCase(caracter) ? 'a' : 'A';
                // Suma el desplazamiento y aplica modulo para hacerlo circular [cite: 32, 34]
                caracter = (char) ((caracter - base + desplazamiento) % 26 + base);
            }
            resultado.append(caracter);
        }
        return resultado.toString();
    }
}