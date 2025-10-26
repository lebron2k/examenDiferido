/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examendiferido;

import java.time.LocalDate;

/**
 *
 * @author bryan
 */
public class prestamoEstudiante extends prestamo {
    private int carnet;
    
    public prestamoEstudiante(String nombrePrestamo, LocalDate fechaPrestamo,LocalDate fechaDevolucion,int carnet,String estado,int equipo)
    {
     super(nombrePrestamo, fechaPrestamo, fechaDevolucion,estado,equipo);
    this.carnet=carnet;
    
    }
    
    
    
    @Override
    public void infoPrestamo()
    {
        System.out.println("El carnet del estudiante es: "+carnet+" \nNombre del prestamo: "+nombrePrestamo+"\nFecha Prestamo: "+fechaPrestamo);
        System.out.println("Fecha Devolucion: "+fechaDevolucion+" Estado: "+estado);
        
    }

    
    
    
}
