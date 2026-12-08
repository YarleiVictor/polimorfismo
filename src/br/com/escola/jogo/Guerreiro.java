package br.com.escola.jogo;

// "extends Personagem" diz que o Guerreiro herda tudo de Personagem
public class Guerreiro<comportamento> extends Personagem {
    public Guerreiro(String nome) {
        super(nome); // Envia o nome para a classe mãe
    }
    // Aqui acontece o POLIMORFISMO: o mesmo método atacar(), mas com
    comportamento diferente;;
    @Override
    public void atacar() {
        Object vida;
        System.out.println("⚔️ " + nome + " golpeou com sua ESPADA GIGANTE! -30    de vida");
    }
}

