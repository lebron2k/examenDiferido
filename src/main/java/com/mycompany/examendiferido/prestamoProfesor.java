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
public class prestamoProfesor extends prestamo{
    private int carnetProfesor;
    private String areaProfesor;
    
    public prestamoProfesor(String nombrePrestamo, LocalDate fechaPrestamo,LocalDate fechaDevolucion,String areaProfesor,int carnetProfesor,String estado,int equipo)
    {
    super(nombrePrestamo, fechaPrestamo, fechaDevolucion, estado, equipo);
    this.carnetProfesor=carnetProfesor;
    this.areaProfesor=areaProfesor;
    }
    
    @Override
    public void infoPrestamo()
    {
         System.out.println("Carnet del profesor: "+carnetProfesor+" \nNombre del prestamo: "+nombrePrestamo+"\nFecha Prestamo: "+fechaPrestamo);
        System.out.println("Fecha Devolucion: "+fechaDevolucion+" Area del profesor: "+areaProfesor+" Estado: "+estado);
    }

   
   
    
    
    
    
}
