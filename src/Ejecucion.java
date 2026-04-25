/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PC
 */
import java.util.Scanner;
import Clases.*;
public class Ejecucion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Pila pl = new Pila();
        int op;

        do {
            System.out.println("------------MENU DE OPCIONES-------------");
            System.out.println("1. Apilar Libro");
            System.out.println("2. Desapilar Libro");
            System.out.println("3. Mostrar Libros");
            System.out.println("0. Salir");
            System.out.print("Ingrese una opcion: ");
            op = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (op) {
                case 0:
                    System.out.println("Saliendo...");
                    break;

                case 1:
                    Libro l = new Libro();

                    System.out.print("Ingrese su titulo: ");
                    l.titulo = sc.nextLine();

                    System.out.print("Ingrese autor: ");
                    l.autor = sc.nextLine();

                    System.out.print("Ingrese Anio: ");
                    l.anio = sc.nextInt();

                    System.out.print("Ingrese Nr de paginas: ");
                    l.nrPag = sc.nextInt();
                    sc.nextLine();

                    pl.apilar(l);
                    System.out.println("Libro registrado correctamente");
                    break;

                case 2:
                    Libro l2 = pl.desapilar();

                    if (l2 != null) {
                        System.out.println(l2);
                    } else {
                        System.out.println("Pila Vacia");
                    }
                    break;
                case 3:
                    pl.mostrar();
                    break;
            }

        } while (op != 0);
    }
}
