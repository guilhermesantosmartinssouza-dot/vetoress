package vetores.app;

import javax.swing.JOptionPane;

import vetores.service.VetorService;

public class ProgramVetor {

    public static void main(String[] args) {
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = pedirNumero(i + 1);
        }

        JOptionPane.showMessageDialog(null, resultado(numeros));
    }

    private static int pedirNumero(int posicao) {
        while (true) {
            String texto = JOptionPane.showInputDialog("Digite o " + posicao + "º numero:");

            if (texto == null) {
                System.exit(0);
            }

            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Digite apenas numeros inteiros.");
            }
        }
    }

    private static String resultado(int[] numeros) {
        Integer maiorPar = VetorService.maiorPar(numeros);
        Integer menorImpar = VetorService.menorImpar(numeros);

        String par = maiorPar == null ? "Não existe numero par." : "Maior numero par: " + maiorPar;
        String impar = menorImpar == null ? "Nao existe numero ímpar." : "Menor numero impar: " + menorImpar;

        return String.format("%s\n%s\nSomatorio: %d\nMedia: %.2f",
                par,
                impar,
                VetorService.somatorio(numeros),
                VetorService.media(numeros));
    }
}
