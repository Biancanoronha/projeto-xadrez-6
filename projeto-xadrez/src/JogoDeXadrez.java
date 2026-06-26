import java.util.Scanner;

class JogoDeXadrez implements Jogo {

    @Override
    public void iniciar() {
        Tabuleiro tabuleiro = new Tabuleiro();

        Jogador jogador1 = new JogadorHumano('b');
        Jogador jogador2 = new JogadorSintetico('p');

        Scanner sc = new Scanner(System.in);

        boolean continuar = true;

        while (continuar && !tabuleiro.acabouOJogo()) {

            tabuleiro.mostrar();

            jogador1.jogar(tabuleiro, "", 0);

            tabuleiro.mostrar();

            System.out.println("Deseja continuar jogando? (sim/nao)");
            String resp = sc.nextLine();

            if (resp.equalsIgnoreCase("nao")) {
                continuar = false;
            }
        }

        System.out.println("Bianca Teixeira Noronha");
    }

    public static void main(String[] args) {
        new JogoDeXadrez().iniciar();
    }
}