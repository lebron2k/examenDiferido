/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examendiferido;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.PrintStream;
import java.io.FileOutputStream;

/**
 *
 * @author bryan
 */
public class ExamenDiferido {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<equipo> equipos = new ArrayList<>();
        ArrayList<prestamo> prestamos = new ArrayList<>();

        List<String> tiposValidos = Arrays.asList("laptop", "proyector", "impresora", "kit electronica", "otro");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        int id = 0;
        int vecesPrestado = 0;
        while (true) {
            System.out.println("****SISTEMA DE PRESTAMOS****\n1. Registrar un equipo\n2. Modificar informacion de equipo\n3. Mostrar equipos");
            System.out.println("4. Realizar un prestamo\n5. Devolver un equipo\n6. Top 3 equipos mas solicitados\n7. Prestamos activos");
            System.out.println("8. Porcentaje de uso de los equipos\nIngrese un numero para continuar: ");

            try {
                int menu = scanner.nextInt();
                scanner.nextLine();
                switch (menu) {
                    case 1:
                        System.out.println("Ingrese el tipo del equipo(laptop/ proyector/ impresora/ kit electronica/ otro): ");
                        String nombre = scanner.nextLine();

                        if (tiposValidos.contains(nombre)) {
                            System.out.println("Ingrese la cantidad de unidades del equipo: ");
                            int cantidad = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Ingrese la marca del equipo: ");
                            String marca = scanner.next();
                            scanner.nextLine();
                            id += 1;

                            equipo e = new equipo(nombre, cantidad, marca, id, vecesPrestado);

                            equipos.add(e);
                            System.out.println("SE HA REGISTRADO EL EQUIPO CORRECTAMENTE");
                        }
                        else{System.out.println("Seleccione un equipo del menu de opciones: ");}

                        break;

                    case 2:
                        System.out.println("Ingrese la id del equipo:  ");
                        int equipoID = scanner.nextInt();
                        scanner.nextLine();
                        for (equipo a : equipos) {
                            if (a.getEquipoID() == equipoID) {
                                System.out.println("Ingrese el nuevo tipo del equipo(laptop/ proyector/ impresora/ kit electronica/ otro): ");
                                String equipo = scanner.nextLine().toLowerCase();

                                if (tiposValidos.contains(equipo)) {
                                    a.setNombre(equipo);
                                    System.out.println("Ingrese la nueva marca del equipo");
                                    String nuevaMarca = scanner.next();
                                    scanner.nextLine();
                                    a.setMarca(nuevaMarca);
                                    System.out.println("Ingrese la nueva cantidad de unidades del equipo: ");
                                    int nuevaCantidad = scanner.nextInt();
                                    a.setCantidad(nuevaCantidad);
                                    scanner.nextLine();
                                    System.out.println("Se ha modificado el equipo correctamente.");
                                } else {
                                    System.out.println("Ingrese un tipo de equipo que exista.");
                                }
                               
                                

                            }
                           
                        }

                        break;

                    case 3:

                        for (equipo c : equipos) {
                            System.out.println("\n\nTipo de equipo: " + c.getNombre());

                            System.out.println("Cantidad de unidades: " + c.getCantidad());
                            System.out.println("Marca del equipo: " + c.getMarca());
                            System.out.println("\n\n");

                        }

                        break;

                    case 4:

                        System.out.println("Ingrese su carnet: ");
                        int carnet = scanner.nextInt();
                        scanner.nextLine();
                        if (carnet < 1000) {
                            for (equipo c : equipos) {
                                System.out.println("\n\nTipo de equipo: " + c.getNombre());
                                System.out.println("Id del equipo: " + c.getEquipoID());
                                System.out.println("Cantidad de unidades: " + c.getCantidad());
                                System.out.println("Marca del equipo: " + c.getMarca());
                                System.out.println("\n\n");
                            }

                            System.out.println("Seleccione la id del equipo que quiere prestar: ");
                            int prestamoid = scanner.nextInt();
                            scanner.nextLine();
                            for (equipo p : equipos) {
                                if (p.getEquipoID() == prestamoid && p.getCantidad() > 0)
                                {
                                    System.out.println("Ingrese el nombre del prestamo");
                                    String pEstudiante = scanner.next();
                                    scanner.nextLine();
                                    System.out.println("Ingrese la fecha del prestamo(yyyy-MM-dd): ");
                                    String fechaP = scanner.next();
                                    scanner.nextLine();
                                    LocalDate dateP = LocalDate.parse(fechaP, formato);
                                    System.out.println("Ingrese fecha de devolucion(yyyy-MM-dd): ");
                                    String fechaD = scanner.next();
                                    scanner.nextLine();
                                    LocalDate dateD = LocalDate.parse(fechaD, formato);
                                    String estado = "Activo";
                                    int equipoPrestado = p.getEquipoID();
                                    prestamoEstudiante prestamo = new prestamoEstudiante(pEstudiante, dateP, dateD, carnet, estado, equipoPrestado);
                                    prestamos.add(prestamo);
                                    p.setCantidad(p.getCantidad() - 1);
                                   p.setVecesPrestado(p.getVecesPrestado() + 1);
                                    System.out.println("Prestamo REALIZADO");
                                }
                            }
                        } else if (carnet > 999) {
                            for (equipo c : equipos) {
                                System.out.println("\n\nTipo de equipo: " + c.getNombre());
                                System.out.println("Id del equipo: " + c.getEquipoID());
                                System.out.println("Cantidad de unidades: " + c.getCantidad());
                                System.out.println("Marca del equipo: " + c.getMarca());
                                System.out.println("\n\n");
                            }

                            System.out.println("Seleccione la id del equipo que quiere prestar: ");
                            int prestamoid = scanner.nextInt();
                            scanner.nextLine();
                            for (equipo p : equipos) {
                                if (p.getEquipoID() == prestamoid && p.getCantidad() > 0) {
                                    System.out.println("Ingrese el nombre del prestamo");
                                    String pProfesor = scanner.nextLine();

                                    System.out.println("Ingrese la fecha del prestamo(yyyy-MM-dd): ");
                                    String fechaP = scanner.next();
                                    scanner.nextLine();
                                    LocalDate dateP = LocalDate.parse(fechaP, formato);

                                    System.out.println("Ingrese fecha de devolucion(yyyy-MM-dd): ");
                                    String fechaD = scanner.next();
                                    scanner.nextLine();
                                    LocalDate dateD = LocalDate.parse(fechaD, formato);

                                    System.out.println("Ingrese el area de el profesor: ");
                                    String area = scanner.nextLine();

                                    String estado = "Activo";

                                    int equipoPrestado = p.getEquipoID();
                                    prestamoProfesor prestamo = new prestamoProfesor(pProfesor, dateP, dateD, area, carnet, estado, equipoPrestado);
                                    prestamos.add(prestamo);
                                    p.setCantidad(p.getCantidad() - 1);
                                    p.setVecesPrestado(p.getVecesPrestado() + 1);
                                    System.out.println("Prestamo REALIZADO");

                                }
                            }
                        } else {
                            System.out.println("No existe la id del equipo o el equipo ha sido prestado");
                        }

                        break;

                    case 5:
                        System.out.println("Ingrese el nombre del prestamo: ");
                        String nombreP = scanner.next();
                        scanner.nextLine();

                        boolean devuelto = false;

                        for (prestamo x : prestamos) {
                            if (x.getNombrePrestamo().equals(nombreP) && !x.getEstado().equals("Devuelto")) {
                                x.setEstado("Devuelto");

                                for (equipo z : equipos) {
                                    if (z.getEquipoID() == x.getEquipo()) {
                                        z.setCantidad(z.getCantidad() + 1);
                                        break;
                                    }
                                }

                                devuelto = true;
                                break;
                            }
                        }

                        if (devuelto) {
                            System.out.println("Se ha devuelto correctamente.");
                        } else {
                            System.out.println("El prestamo no existe o ya ha sido devuelto.");
                        }

                        break;

                    case 6:

                        equipos.sort((e1, e2) -> Integer.compare(e2.getVecesPrestado(), e1.getVecesPrestado()));

                        System.out.println("Top 3 equipos mas solicitados:");
                        for (int i = 0; i < Math.min(3, equipos.size()); i++) {
                            equipo e = equipos.get(i);
                            System.out.println((i + 1) + ". " + e.getNombre()
                                    + " | Marca: " + e.getMarca()
                                    + " | Veces prestado: " + e.getVecesPrestado());
                        }

                        break;

                    case 7:
                        PrintStream consola = System.out;
                         PrintStream archivo = new PrintStream(new FileOutputStream("salida1.txt"));
                        
                        System.setOut(archivo);

                        boolean activos = false;
                        for (prestamo pa : prestamos) {
                            if (pa.estado.equals("Activo")) {
                                activos = true;
                                System.out.println("Prestamos activos: ");
                                System.out.println("Nombre del prestamo: " + pa.getNombrePrestamo());
                                System.out.println("Fecha Prestamo: " + pa.getFechaPrestamo());
                                System.out.println("Fecha devolucion: " + pa.getFechaDevolucion());
                                System.out.println("ID del equipo: " + pa.getEquipo());
                                System.out.println("Estado del prestamo: " + pa.getEstado());
                            }

                        }
                        if (!activos) {
                            System.out.println("NO hay prestamos activos\n\n");
                        }
                        archivo.close();
                        System.setOut(consola);
                        System.out.println("Su reporte de ha exportado en un documento de texto");

                        break;

                    case 8:
                        PrintStream consola1 = System.out;
                        PrintStream archivo2 = new PrintStream(new FileOutputStream("salida2.txt"));
                        
                        System.setOut(archivo2); // 

                        for (equipo e : equipos) {
                            int total = e.getVecesPrestado() + e.getCantidad();
                            if (total > 0) {
                                double porcentaje = (double) e.getVecesPrestado() / total * 100;
                                System.out.printf("Equipo: %s | Uso: %.2f%%\n", e.getNombre(), porcentaje);
                            } else {
                                System.out.printf("Equipo: %s | Uso: N/A (sin datos suficientes)\n", e.getNombre());
                            }
                        }
                         archivo2.close();
                         System.setOut(consola1);
                         System.out.println("Su reporte de ha exportado en un documento de texto");
                         scanner.nextLine();
                         break;

                    default:
                        System.out.println("Ingrese una de las opciones del menu");

                }

            } catch (Exception e) {
                System.out.println("Error al ingresar los datos, intente nuevamente.");
                scanner.nextLine();
            }
        }
    }
}
