/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.david.proyecto.archivo;

/**
 *
 * @author WILLIANS
 */
/**
 * Excepción personalizada que se lanza cuando se detecta que un archivo está vacío.
 * Extiende de la clase Exception para manejar errores específicos de archivos vacíos.
 */
public class ArchivoVacioException extends Exception {
     
    /**
     * Constructor que recibe un mensaje descriptivo del error.
     * @param mensaje Descripción del error que ocurrió.
     */
    public ArchivoVacioException(String mensaje) {
        super(mensaje);
    }
    
    /**
     * Constructor que recibe un mensaje y la causa original de la excepción.
     * @param mensaje Descripción del error.
     * @param causa Excepción original que causó este error.
     */
    public ArchivoVacioException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
