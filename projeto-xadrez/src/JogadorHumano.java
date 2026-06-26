import java.util.Scanner;

class JogadorHumano extends Jogador {

    public JogadorHumano(char cor) {
        super(cor);
    }

    @Override
    public boolean jogar(Tabuleiro tabuleiro, String nomeDaPeca, int numeroDaCasa) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Qual peça você quer mover?");
            String peca = sc.nextLine();

            System.out.println("Para qual casa você deseja mover?");
            String casa = sc.nextLine();

            if (tabuleiro.casaLivre(casa)) {
                tabuleiro.mover(peca, casa);
                break;
            } else {
                System.out.println("Não pode mover! Casa ocupada.");
            }
        }

        return true;
    }
}