import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String[] jogadores = new String[2];
        String[] opcoes = new String[2];
        int[] numeros = new int[2];

        for (int i = 0; i < 2; i++) {
            jogadores[i] = JOptionPane.showInputDialog("Digite o nome do Jogador " + (i + 1) + ":");
            opcoes[i] = JOptionPane.showInputDialog(jogadores[i] + ", escolha PAR ou IMPAR:").toUpperCase();
        }

        if (opcoes[0].equals(opcoes[1])) {
            JOptionPane.showMessageDialog(null, "Erro: os dois jogadores escolheram a mesma opção!\nPrograma encerrado.");
            return;
        }

        for (int i = 0; i < 2; i++) {
            String entrada = JOptionPane.showInputDialog(jogadores[i] + ", digite um número:");
            numeros[i] = Integer.parseInt(entrada);
        }

        int soma = numeros[0] + numeros[1];

        String opcaoVencedora = (soma % 2 == 0) ? "PAR" : "IMPAR";
        String vencedor = opcoes[0].equals(opcaoVencedora) ? jogadores[0] : jogadores[1];

        String resultado = "Soma dos números: " + soma
                + "\nVencedor: " + vencedor
                + "\nOpção escolhida: " + opcaoVencedora;

        JOptionPane.showMessageDialog(null, resultado);
    }
}