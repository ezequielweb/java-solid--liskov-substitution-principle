package org.example.Solution;

public class Penguin extends Bird {
    public Penguin(String name) {
        super(name);
    }
    
    public void swim() {
        System.out.println("  " + name + " esta nadando!");
    }
}
