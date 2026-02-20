package org.example.Solution;

public class Sparrow extends Bird {
    public Sparrow(String name) {
        super(name);
    }
    
    public void fly() {
        System.out.println("  " + name + " esta voando!");
    }
}
