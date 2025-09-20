import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/*
Crea un programa que pida al usuario el nombre de un fichero de texto,
cuente cuántas líneas contiene, cree un array y guarde todas ellas,
para luego mostrarlas en pantalla en orden contrario (de la última a la primera).

src/AD/FicherosTexto/texto

*/

public class EjercicioA4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe la ruta del fichero que quieras: ");
        String nombreFichero = sc.nextLine();

        int numLineas = 0;


        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {
            while (br.readLine() != null) {
                numLineas++;
            }
        } catch (IOException e) {
            System.out.println("No se ha encontrado ese fichero.");
            sc.close();
            return;
        }


        String[] lineas = new String[numLineas];

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {
            String linea;
            int i = 0;
            while ((linea = br.readLine()) != null) {
                lineas[i] = linea;
                i++;
            }
        } catch (IOException e) {
            System.out.println("No se ha encontrado ese fichero.");
            sc.close();
            return;
        }

        System.out.println("\nContenido del fichero en orden inverso:");

        for (int i = numLineas - 1; i >= 0; i--) {
            System.out.println(lineas[i]);
        }

        sc.close();
    }
}

