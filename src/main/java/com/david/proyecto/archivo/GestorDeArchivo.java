/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.david.proyecto.archivo;

/**
 *
 * @author WILLIANS
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Clase responsable de gestionar operaciones de lectura y escritura de archivos de texto.
 * Proporciona métodos para guardar contenido en archivos y leer contenido de archivos.
 */
public class GestorDeArchivo {
    /**
     * Guarda el contenido especificado en un archivo de texto.
     * Si el archivo ya existe, sobrescribe su contenido.
     * 
     * @param nombreArchivo Nombre o ruta del archivo donde se guardará el contenido.
     * @param contenido Texto que se escribirá en el archivo.
     * @throws IOException Si ocurre un error durante la escritura del archivo.
     */
    public void guardar(String nombreArchivo, String contenido) throws IOException {
        // Usamos try-with-resources para asegurar que el BufferedWriter se cierre automáticamente
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
            writer.write(contenido);
            System.out.println("Contenido guardado exitosamente en: " + nombreArchivo);
        }
    }
    
    /**
     * Lee el contenido de un archivo de texto línea por línea y lo devuelve como un String.
     * 
     * @param nombreArchivo Nombre o ruta del archivo a leer.
     * @return String con todo el contenido del archivo, incluyendo saltos de línea.
     * @throws IOException Si ocurre un error durante la lectura del archivo.
     */
    public String leer(String nombreArchivo) throws IOException {
        StringBuilder contenido = new StringBuilder();
        
        // Usamos try-with-resources para asegurar que el BufferedReader se cierre automáticamente
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                contenido.append(linea).append("\n");
            }
        }
        
        return contenido.toString();
    }
}
