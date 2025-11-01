package org.example;
public class Main {
    public static void main(String[] args) {

        // Persona con constructor vacío
        Persona p1 = new Persona();
        // Persona con constructor lleno
        Persona p2 = new Persona("Leandro", 22);

        //atributos P1
        System.out.println("Nombre: " + p1.getNombre() + " Edad: " + p1.getEdad());
        //atributos P2
        System.out.println("Nombre: " + p2.getNombre() + " Edad: " + p2.getEdad());

    }
}