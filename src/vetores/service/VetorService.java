package vetores.service;

public class VetorService {

    private VetorService() {
    }

    public static Integer maiorPar(int[] vetor) {
        Integer maior = null;

        for (int numero : vetor) {
            if (numero % 2 == 0 && (maior == null || numero > maior)) {
                maior = numero;
            }
        }

        return maior;
    }

    public static Integer menorImpar(int[] vetor) {
        Integer menor = null;

        for (int numero : vetor) {
            if (numero % 2 != 0 && (menor == null || numero < menor)) {
                menor = numero;
            }
        }

        return menor;
    }

    public static int somatorio(int[] vetor) {
        int soma = 0;

        for (int numero : vetor) {
            soma += numero;
        }

        return soma;
    }

    public static double media(int[] vetor) {
        if (vetor.length == 0) {
            return 0;
        }

        return (double) somatorio(vetor) / vetor.length;
    }
}
