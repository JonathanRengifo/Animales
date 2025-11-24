package org.example;

public class Main {
    public static void main(String[] args) {
        Animal[] animales = new Animal[]{
                new Perro("Toby"),
                new Gato("Michi"),
                new Perro("Rex"),
                new Gato("Luna")
        };

        System.out.println("Demostración: Encapsulación, Herencia y Polimorfismo\n");
        for (Animal a : animales) {
            System.out.printf("%s dice: %s%n", a.getNombre(), a.sonido());
        }
    }
}