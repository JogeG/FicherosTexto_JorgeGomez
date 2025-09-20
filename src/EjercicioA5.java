import java.io.*;
import java.util.Scanner;

/*
Crea un programa que pida al usuario el nombre de un fichero de texto,
guarde todas sus líneas en un array y las vuelque a un nuevo fichero llamado
"salida.txt", en orden contrario (de la última a la primera).

src/AD/FicherosTexto/texto

*/

public class EjercicioA5 {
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

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/AD/FicherosTexto/salida.txt"))) {
            for (int i = numLineas - 1; i >= 0; i--) {
                bw.write(lineas[i]);
                bw.newLine();
            }

            System.out.println("Se ha creado el nuevo fichero correctamente.");

        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero.");
        }

        sc.close();
    }
}
