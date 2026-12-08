package br.com.escola.jogo;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO A BATALHA ===");
        // POLIMORFISMO NA PRÁTICA:
        // Criamos duas variáveis do tipo "Personagem", mas cada uma guarda uma  forma diferente!
        Personagem jogador1 = new Guerreiro("Arthur");
        Personagem jogador2 = new Mago("Merlin");
        // Chamamos EXATAMENTE o mesmo comando (.atacar()) para os dois,
        // mas o Java sabe qual poder usar para cada um!
        jogador1.atacar();
        jogador2.atacar();
    }
}
