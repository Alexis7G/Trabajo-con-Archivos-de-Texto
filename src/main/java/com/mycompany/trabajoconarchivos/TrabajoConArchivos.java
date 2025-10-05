/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajoconarchivos;

/**
 *
 * @author Usuario
 */
import java.io.*;
public class TrabajoConArchivos {

public static void main(String[] args) {

        // -------- ESCRITURA DEL ARCHIVO --------
        try {
            // Creo o abro el archivo "mis_notas.txt" para escribir
            FileWriter archivo = new FileWriter("mis_notas.txt");
            PrintWriter escribir = new PrintWriter(archivo);

            // Escribo algunas notas personales
            escribir.println("Hoy aprendí cómo manejar archivos en Java.");
            escribir.println("Me pareció interesante cómo se puede leer y escribir fácilmente.");
            escribir.println("Voy entendiendo mejor cómo funcionan los flujos de datos.");

            // Cierro el archivo después de escribir
            escribir.close();

            System.out.println("Archivo creado y escrito correctamente.\n");

        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }

        // -------- LECTURA DEL ARCHIVO --------
        try {
            // Abro el archivo para leerlo
            BufferedReader leer = new BufferedReader(new FileReader("mis_notas.txt"));

            String linea; // Para guardar cada línea que se lee

            System.out.println("Contenido del archivo:\n");

            // Leo línea por línea hasta que no haya más
            while ((linea = leer.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

            // Cierro el archivo después de leer
            leer.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}