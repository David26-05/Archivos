/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.david.proyecto.archivo;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author WILLIANS
 */

/**
 * Clase responsable de validar el contenido de archivos.
 * Contiene métodos para verificar condiciones específicas en archivos.
 */
public class ValidadorArchivo {
    /**
     * Verifica si un archivo contiene contenido o está vacío.
     * 
     * @param nombreArchivo Nombre o ruta del archivo a verificar.
     * @throws ArchivoVacioException Si el archivo está vacío (no contiene texto).
     * @throws IOException Si ocurre un error durante la lectura del archivo.
     */
    public void verificarNoVacio(String nombreArchivo) throws ArchivoVacioException, IOException {
        boolean archivoVacio = true;
        
        // Usamos try-with-resources para manejo seguro de recursos
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            // Verificamos si al menos hay una línea con contenido
            String primeraLinea = reader.readLine();
            if (primeraLinea != null && !primeraLinea.trim().isEmpty()) {
                archivoVacio = false;
            }
        }
        
        if (archivoVacio) {
            throw new ArchivoVacioException("El archivo '" + nombreArchivo + "' está vacío.");
        }
        
        System.out.println("El archivo '" + nombreArchivo + "' contiene contenido válido.");
    }
}
