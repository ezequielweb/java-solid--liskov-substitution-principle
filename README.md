# SOLID - Liskov Substitution Principle (LSP)

## O que é o Princípio de Substituição de Liskov?

**Definição:** Objetos de uma superclasse devem poder ser substituídos por objetos de suas subclasses sem quebrar a aplicação.

**Em outras palavras:** Se `Eagle extends Bird`, então onde eu uso `Bird`, posso usar `Eagle` sem problemas.

## O Problema (Versão Errada)

```java
class Bird {
    void fly() { }  // ← Assume que TODOS os pássaros voam!
}

class Penguin extends Bird {
    @Override
    void fly() {
        throw new UnsupportedOperationException();  // ☠️ QUEBRA!
    }
}

// Usando:
Bird penguin = new Penguin();
penguin.fly();  // 💥 EXCEÇÃO! Violou o LSP!
```

**Problema:** Pinguim não pode voar, mas herda `fly()` de Bird. Quando substituímos Bird por Penguin, **quebra**!

**Solução:** Bird só tem métodos que **TODOS** os pássaros têm. Cada subclasse adiciona seus próprios comportamentos.

## Como Executar

```bash
./gradlew run
```

Você verá:
1. **Versão Errada** - Penguin quebra ao tentar voar
2. **Versão Correta** - Todas as subclasses substituem Bird perfeitamente

## A Essência do LSP

**LSP não é sobre criar hierarquias complexas!**

É simplesmente: **subclasses não devem quebrar o contrato da superclasse**.

- ✅ Se Bird tem `eat()`, TODAS as subclasses devem implementar `eat()` corretamente
- ❌ Se Bird tem `fly()`, mas Penguin não voa, **viola o LSP**
- ✅ Solução: Bird não tem `fly()`, apenas métodos comuns a todos

## Por que isso importa?

**Violar o LSP causa:**
- ❌ Exceções inesperadas em runtime
- ❌ Código cliente precisa fazer `instanceof` 
- ❌ Impossível confiar na hierarquia de classes

**Respeitar o LSP traz:**
- ✅ Código mais robusto e previsível
- ✅ Substituibilidade garantida
- ✅ Hierarquia de classes confiável