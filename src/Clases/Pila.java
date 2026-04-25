/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author PC
 */
public class Pila {
    Nodo cima = null;

    // Apilar (push)
    public void apilar(Libro d) {
        Nodo nuevo = new Nodo();
        nuevo.dato = d;

        if (cima == null) {
            cima = nuevo;
        } else {
            nuevo.sig = cima;
            cima = nuevo;
        }
    }

    // Desapilar (pop)
    public Libro desapilar() {
        Libro dato = null;

        if (cima != null) {
            dato = cima.dato;
            cima = cima.sig;
        }

        return dato;
    }
    public void mostrar() {
        Nodo aux = cima;

        if (aux == null) {
        System.out.println("Pila Vacia");
        } else {
            while (aux != null) {
                System.out.println(aux.dato);
                aux = aux.sig;
        }
            
    }
        
  }
}
