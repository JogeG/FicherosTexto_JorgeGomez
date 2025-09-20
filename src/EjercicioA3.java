import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/*
Crea un programa que pida al usuario el nombre de un fichero de texto y muestre
en pantalla la cantidad de líneas de texto que contiene.

src/AD/FicherosTexto/texto

*/

public class EjercicioA3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe la ruta del fichero que quieras ver cuantas lineas tiene: ");
        String nombreFichero = sc.nextLine();

        int contadorLineas = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {
            while (br.readLine() != null) {
                contadorLineas++;
            }
            System.out.println("Este fichero tiene " + contadorLineas + " líneas");

        } catch (IOException e) {
            System.out.println("No se ha encontrado ese fichero.");
        } finally {
            sc.close();
        }

    }
}

