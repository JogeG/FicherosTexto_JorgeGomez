import java.io.*;
import java.util.Scanner;

/*
Crea un programa que pida frases al usuario y las guarde en un fichero de texto, cada frase en una línea.

src/AD/FicherosTexto/texto

*/
public class EjercicioA1 {
    public static void main(String[] args) {
        int contador=0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime una frase.");
        System.out.println("Escribe Salir, para dejar de escribir.");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("frases.txt"))) {

            while (contador==0) {
                String frase = sc.nextLine();

                bw.write(frase);
                bw.newLine();

                if (frase.equals("Salir"))break;
                //if (frase.isEmpty()) break;
            }
            System.out.println("Frases guardadas en frases.txt");
        } catch (IOException e) {
            System.out.println("Error, no se guardo la frase.");
        }
    }
}