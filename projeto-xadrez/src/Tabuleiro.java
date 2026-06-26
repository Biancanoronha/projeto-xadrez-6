class Tabuleiro {

    private String[][] casas = new String[8][8];

    public Tabuleiro() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                casas[i][j] = "   ";
            }
        }

        colocarPecas();
        mostrar();
    }

    public void colocarPecas() {
        // AJUSTE conforme padrão do professor (3 caracteres)
        casas[0][0] = "T1b";
        casas[0][1] = "H1b";
        casas[0][2] = "B1b";
        casas[0][3] = "Q0b";
        casas[0][4] = "K0b";
    }

    public void mostrar() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print("[" + casas[i][j] + "]");
            }
            System.out.println();
        }
    }

    public boolean casaLivre(String casa) {
        int coluna = casa.charAt(0) - 'a';
        int linha = 8 - Character.getNumericValue(casa.charAt(1));

        return casas[linha][coluna].equals("   ");
    }

    public void mover(String peca, String destino) {
        int coluna = destino.charAt(0) - 'a';
        int linha = 8 - Character.getNumericValue(destino.charAt(1));

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (casas[i][j].equals(peca)) {
                    casas[i][j] = "   ";
                    casas[linha][coluna] = peca;
                    return;
                }
            }
        }

        System.out.println("Peça não encontrada!");
    }

    public boolean acabouOJogo() {
        return false;
    }
}