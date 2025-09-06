# Exemplo dos Pilares da POO (Programação Orientada a Objetos)

Este projeto demonstra a implementação dos **quatro pilares fundamentais** da Programação Orientada a Objetos em Java através de um exemplo prático envolvendo veículos e um autódromo.

## 📁 Estrutura do Projeto

```bash
src/
├── Veiculo.java      # Classe abstrata base
├── Carro.java        # Implementação específica de veículo
├── Moto.java         # Implementação específica de veículo
└── Autodromo.java    # Classe principal com método main
```

## 🏗️ Arquitetura do Sistema

### 1. **Veiculo.java** - Classe Abstrata Base

```java
public abstract class Veiculo {
    private String chassi;

    // Getters e Setters
    public String getChassi() {
        return chassi;
    }
    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    // Método abstrato - deve ser implementado pelas classes filhas
    public abstract void ligar();
}
```

**Características:**

- Define a estrutura comum para todos os veículos
- Possui um atributo `chassi` encapsulado
- Declara um método abstrato `ligar()` que deve ser implementado pelas subclasses

### 2. **Carro.java** - Implementação Específica

```java
public class Carro extends Veiculo {
    public void ligar() {
        confereCambio();
        conferirCombustivel();
        System.out.println("Carro Ligado!");
    }

    private void conferirCombustivel() {
        System.out.println("Conferindo combustível");
    }

    private void confereCambio() {
        System.out.println("Conferindo câmbio em P");
    }
}
```

**Características:**

- Herda de `Veiculo`
- Implementa o método `ligar()` com lógica específica para carros
- Possui métodos privados para verificações internas (encapsulamento)

### 3. **Moto.java** - Implementação Específica

```java
public class Moto extends Veiculo {
    public void ligar() {
        System.out.println("Moto Ligada!");
    }
}
```

**Características:**

- Herda de `Veiculo`
- Implementa o método `ligar()` com lógica simplificada para motos
- Demonstra polimorfismo com comportamento diferente do carro

### 4. **Autodromo.java** - Classe Principal

```java
public class Autodromo {
    public static void main(String[] args) {
        Carro jeep = new Carro();
        jeep.setChassi("897897");
        jeep.ligar();

        Moto z400 = new Moto();
        z400.setChassi("945353");
        z400.ligar();
    }
}
```

**Características:**

- Demonstra o uso das classes implementadas
- Cria instâncias de diferentes tipos de veículos
- Aplica os conceitos de polimorfismo na prática

## 🎯 Os Quatro Pilares da POO Demonstrados

### 1. **Abstração** 🔍

- **Classe `Veiculo`** é abstrata e define a interface comum
- Método `ligar()` é abstrato, forçando implementação nas subclasses
- Oculta detalhes complexos e expõe apenas o necessário

### 2. **Encapsulamento** 🔒

- Atributo `chassi` é privado com acesso controlado via getters/setters
- Métodos `conferirCombustivel()` e `confereCambio()` são privados na classe `Carro`
- Protege dados internos e controla como são acessados

### 3. **Herança** 🔗

- `Carro` e `Moto` herdam de `Veiculo`
- Reutilização de código comum (atributo `chassi` e métodos de acesso)
- Estabelece relacionamento "é um" entre as classes

### 4. **Polimorfismo** 🔄

- Mesmo método `ligar()` comporta-se diferentemente em `Carro` e `Moto`
- Interface unificada com implementações específicas
- Permite tratar objetos de diferentes tipos de forma uniforme

## 📚 Conceitos Demonstrados

- **Classes Abstratas**: `Veiculo` define estrutura sem implementação completa
- **Métodos Abstratos**: `ligar()` deve ser implementado pelas subclasses
- **Modificadores de Acesso**: `private`, `public`
- **Herança Simples**: Uma classe pai, duas classes filhas
- **Sobrescrita de Métodos**: `ligar()` implementado diferentemente em cada subclasse
- **Encapsulamento de Dados**: Atributos privados com acesso controlado

## 🎓 Objetivos Educacionais

Este projeto serve como exemplo prático para:

- Compreender os pilares fundamentais da POO
- Ver como abstração simplifica o design de sistemas
- Entender como encapsulamento protege dados
- Observar como herança promove reutilização de código
- Apreciar como polimorfismo permite flexibilidade no código

## 📝 Observações

- O projeto demonstra uma hierarquia simples mas eficaz
- Cada classe tem responsabilidades bem definidas
- O código é limpo e fácil de entender
- Serve como base para expansões futuras (ex: adicionar mais tipos de veículos)

---

**Desenvolvido como exemplo educacional para demonstrar os pilares da POO em Java.**
