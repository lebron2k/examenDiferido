/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examendiferido;

/**
 *
 * @author bryan
 */
public class equipo {
    private int equipoID;
    private String tipo;
    private int cantidad;
    private String marca;
    private int vecesPrestado;
    
    public equipo(String tipo, int cantidad,String marca,int equipoID,int vecesPrestado)
    {
    this.cantidad=cantidad;
    this.tipo=tipo;
    this.marca=marca;
    this.equipoID=equipoID;
    this.vecesPrestado=vecesPrestado;
    
    }

    public int getVecesPrestado() {
        return vecesPrestado;
    }

    public void setVecesPrestado(int vecesPrestado) {
        this.vecesPrestado = vecesPrestado;
    }
    

    public int getEquipoID() {
        return equipoID;
    }

    public void setEquipoID(int equipoID) {
        this.equipoID = equipoID;
    }
    

    public int getCantidad() {
        return cantidad;
    }

    public String getMarca() {
        return marca;
    }

    public String getNombre() {
        return tipo;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setNombre(String nombre) {
        this.tipo = tipo;
    }
    
    
}
