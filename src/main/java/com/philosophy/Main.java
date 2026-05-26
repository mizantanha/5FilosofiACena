package com.philosophy;

public class Main {
    public static void main(String[] args) {
        Forchette ff = new Forchette(5);

        Filosofo f1 = new Filosofo(ff, "Giuseppe");
        Filosofo f2 = new Filosofo(ff, "Sentarore");
        Filosofo f3 = new Filosofo(ff, "Lorenzo");
        Filosofo f4 = new Filosofo(ff, "Kelvin");
        Filosofo f5 = new Filosofo(ff, "sumaiya");

    }
}