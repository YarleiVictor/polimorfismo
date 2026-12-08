package br.com.escola.jogo;
// "extends Personagem" diz que o Mago também é um Personagem
public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome); // Envia o nome para a classe mãe
    }
    // POLIMORFISMO de novo: o mesmo comando atacar(), mas agora solta magia!
    @Override
    public void atacar() {
        System.out.println("🔥 " + nome + " lançou uma BOLA DE FOGO! (-50 de vida)");   }
}
