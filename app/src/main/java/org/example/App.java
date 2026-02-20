package org.example;

// import org.example.Solution.SolutionVersion;
import org.example.Wrong.WrongVersion;

/**
 * DESAFIO: Liskov Substitution Principle (LSP)
 * 
 * O Principio de Substituicao de Liskov afirma que objetos de uma superclasse
 * devem poder ser substituidos por objetos de suas subclasses sem quebrar a aplicacao.
 * 
 * EXEMPLO CLASSICO: Passaros
 * 
 * Problema: Bird tem fly(), mas Penguin nao voa! Quando substituimos Bird por 
 * Penguin, o codigo quebra com excecao.
 * 
 * Solucao: Bird NAO deve ter fly()! Apenas metodos que TODOS os passaros tem.
 * Cada subclasse adiciona seus proprios comportamentos.
 */
public class App {
    public static void main(String[] args) {
        System.out.println("=== LISKOV SUBSTITUTION PRINCIPLE ===");
        System.out.println("Exemplo: Passaros");
        System.out.println("=".repeat(50) + "\n");
        
        // VERSAO ERRADA - Viola o LSP
        WrongVersion.run();
        
        System.out.println("=".repeat(50) + "\n");
        
        // VERSAO CORRETA - Respeita o LSP
        // SolutionVersion.run();
        
        System.out.println("=".repeat(50));
        System.out.println("\nLeia o README.md para entender o LSP!");
    }
}
