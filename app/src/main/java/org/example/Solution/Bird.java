package org.example.Solution;

public class Bird {
    protected String name;
    
    public Bird(String name) {
        this.name = name;
    }
    
    public void eat() {
        System.out.println("    " + name + " esta comendo...");
    }
    
    public String getName() {
        return name;
    }
}
