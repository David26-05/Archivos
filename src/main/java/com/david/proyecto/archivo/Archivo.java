/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.david.proyecto.archivo;
import java.io.IOException;
/**
 *
 * @author WILLIANS
 */
/**
 * Clase principal que demuestra el uso de las clases GestorDeArchivo y ValidadorArchivo.
 * Maneja posibles errores utilizando bloques try-catch.
 */
public class Archivo {

    public static void main(String[] args) {
      // Crear instancias de las clases necesarias
        GestorDeArchivo gestor = new GestorDeArchivo();
        ValidadorArchivo validador = new ValidadorArchivo();
        
        String nombreArchivo = "ejemplo.txt";
        String contenido = "Este es el contenido del archivo.\n"
                        + "Segunda línea del texto.\n"
                        + "Tercera línea con más información.";
        
        try {
            // 1. Escribir contenido en el archivo
            System.out.println("=== ESCRITURA DEL ARCHIVO ===");
            gestor.guardar(nombreArchivo, contenido);
            
            // 2. Leer el contenido del archivo
            System.out.println("\n=== LECTURA DEL ARCHIVO ===");
            String contenidoLeido = gestor.leer(nombreArchivo);
            System.out.println("Contenido leído:");
            System.out.println(contenidoLeido);
            
            // 3. Verificar si el archivo está vacío
            System.out.println("=== VALIDACIÓN DEL ARCHIVO ===");
            validador.verificarNoVacio(nombreArchivo);
            
        } catch (ArchivoVacioException e) {
            System.err.println("Error de validación: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Prueba adicional: archivo vacío
        System.out.println("\n=== PRUEBA CON ARCHIVO VACÍO ===");
        try {
            gestor.guardar("vacio.txt", ""); // Crear archivo vacío
            validador.verificarNoVacio("vacio.txt");
        } catch (ArchivoVacioException e) {
            System.err.println("Correcto: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    }