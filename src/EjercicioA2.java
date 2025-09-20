import java.io.*;
import java.util.Scanner;

/*
Crea un programa que pida al usuario el nombre de un fichero de texto y muestre
todo su contenido en pantalla. Tras cada 24 líneas, deberá hacer una pausa hasta que el usuario pulse Intro.

src/AD/FicherosTexto/texto

*/
public class EjercicioA2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe la ruta del fichero que quieras ver: ");
        String nombreFichero = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {
            String linea;
            int contador = 0;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
                contador++;
                if (contador % 24 == 0) {
                    System.out.println("PAUSA - Pulsa Intro para seguir:");
                    sc.nextLine();
                }
            }
        } catch (IOException e) {
            System.out.println("No se ha encontrado ese fichero.");
        }
    }
}

