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
public abstract class prestamo {
    protected String nombrePrestamo;
    protected LocalDate fechaPrestamo;
    protected LocalDate fechaDevolucion;
    protected String estado;
    protected int equipo;
    
    public prestamo(String nombrePrestamo, LocalDate fechaPrestamo,LocalDate fechaDevolucion,String estado,int equipo)
    {
 this.nombrePrestamo=nombrePrestamo;
    this.fechaPrestamo=fechaPrestamo;
        this.fechaDevolucion=fechaDevolucion;
        this.estado=estado;
        this.equipo=equipo;
   
    }
    
   public abstract void infoPrestamo();

    public int getEquipo() {
        return equipo;
    }

    public void setEquipo(int equipo) {
        this.equipo = equipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getNombrePrestamo() {
        return nombrePrestamo;
    }

    public void setNombrePrestamo(String nombrePrestamo) {
        this.nombrePrestamo = nombrePrestamo;
    }
   
   
    
}
