package org.example.Solution;

public class SolutionVersion {
    
    public static void run() {
        System.out.println("Solucao:");
        System.out.println("-".repeat(50));
        
        // Demonstrando o uso do LSP: todas as subclasses de Bird podem ser usadas como Bird
        Bird sparrow = new Sparrow("Pardal");
        Bird eagle = new Eagle("Aguia"); // Onde Bird é requerido, Eagle pode ser usado sem quebrar o comportamento esperado
        Bird penguin = new Penguin("Pinguim");
        
        System.out.println("\n[Rotina 1] Alimentando todos os passaros:");
        feedBird(sparrow);
        feedBird(eagle);
        feedBird(penguin);
        
        System.out.println("\nLSP RESPEITADO");
        System.out.println("Todas as subclasses substituem Bird.");
        System.out.println("Nenhuma quebrou o comportamento esperado.\n");
        
        System.out.println("[Rotina 2] Comportamentos especificos:");
        System.out.println("\nPassaros que voam:");
        ((Sparrow) sparrow).fly();
        ((Eagle) eagle).fly();
        
        System.out.println("\nPassaros que nadam:");
        ((Penguin) penguin).swim();
    }
    
    private static void feedBird(Bird bird) {
        System.out.println("  Alimentando " + bird.getName());
        bird.eat();
    }
}
