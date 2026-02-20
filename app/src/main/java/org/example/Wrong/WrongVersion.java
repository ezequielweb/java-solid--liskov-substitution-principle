package org.example.Wrong;

/**
 * VERSAO ERRADA - Viola o Principio de Substituicao de Liskov
 * 
 * PROBLEMA: A classe Bird tem o metodo fly(), mas Penguin NAO pode voar!
 * Quando substituimos Bird por Penguin, o codigo quebra.
 */
public class WrongVersion {
    
    public static void run() {
        System.out.println("VERSAO ERRADA - Violando LSP:");
        System.out.println("-".repeat(50));
        
        Bird sparrow = new Sparrow("Pardal");
        Bird eagle = new Eagle("Aguia");
        Bird penguin = new Penguin("Pinguim");
        
        System.out.println("\n[Rotina] Fazendo todos os passaros voarem:");
        makeBirdFly(sparrow);
        makeBirdFly(eagle);
        makeBirdFly(penguin);  // PROBLEMA! Pinguim nao voa!
    }
    
    private static void makeBirdFly(Bird bird) {
        try {
            System.out.println("\n" + bird.getName() + ":");
            bird.fly();  // Esperamos que TODOS os Birds possam voar
            System.out.println("[OK]");
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            System.out.println(">>> VIOLACAO DO LSP! <<<");
            System.out.println("Nao podemos substituir Bird por Penguin!\n");
        }
    }
}

/**
 * PROBLEMA: Bird assume que TODOS os passaros podem voar!
 */
class Bird {
    protected String name;
    
    public Bird(String name) {
        this.name = name;
    }
    
    public void fly() {
        System.out.println("  " + name + " esta voando!");
    }
    
    public String getName() {
        return name;
    }
}

class Sparrow extends Bird {
    public Sparrow(String name) {
        super(name);
    }
}

class Eagle extends Bird {
    public Eagle(String name) {
        super(name);
    }
}

/**
 * PROBLEMA: Penguin herda fly() mas NAO pode voar!
 * Isso VIOLA o LSP!
 */
class Penguin extends Bird {
    public Penguin(String name) {
        super(name);
    }
    
    @Override
    public void fly() {
        throw new UnsupportedOperationException(
            name + " nao pode voar! Pinguins nadam!"
        );
    }
}
