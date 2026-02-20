package org.example.Solution;

public class Eagle extends Bird {
    public Eagle(String name) {
        super(name);
    }
    
    public void fly() {
        System.out.println("  " + name + " esta voando alto!");
    }
}
