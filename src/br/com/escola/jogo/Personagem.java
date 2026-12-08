package br.com.escola.jogo;
public class Personagem {
    String nome;
    // Construtor para dar nome ao personagem
    public Personagem(String nome) {
        this.nome = nome;
    }
    // Método que será modificado pelos filhos (Polimorfismo!)
    public void atacar() {
        System.out.println(nome + " fez um ataque básico.");
    }
}
