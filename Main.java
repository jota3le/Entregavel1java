import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. Numero e primo ===");
        int numeroPrimo = 29;
        int numeroNaoPrimo = 15;
        System.out.println(numeroPrimo + " e primo? " + isPrimo(numeroPrimo));
        System.out.println(numeroNaoPrimo + " e primo? " + isPrimo(numeroNaoPrimo));

        System.out.println("\n=== 2. Somatorio ===");
        int[] conjuntoSoma = {5, 10, 15, 20};
        System.out.println("Soma do conjunto " + Arrays.toString(conjuntoSoma) + ": " + somatorio(conjuntoSoma));

        System.out.println("\n=== 3. Fibonacci ===");
        int nFib = 8;
        System.out.print("Primeiros " + nFib + " termos de Fibonacci: ");
        fibonacci(nFib);

        System.out.println("\n=== 4. Maximo Divisor Comum (MDC) ===");
        int a = 48, b = 18;
        System.out.println("MDC de " + a + " e " + b + " e: " + mdc(a, b));

        System.out.println("\n=== 5. Ordenacao (Quicksort) ===");
        int[] arrayDesordenado = {34, 7, 23, 32, 5, 62};
        System.out.println("Antes: " + Arrays.toString(arrayDesordenado));
        quicksort(arrayDesordenado, 0, arrayDesordenado.length - 1);
        System.out.println("Depois: " + Arrays.toString(arrayDesordenado));

        System.out.println("\n=== 6. Contagem ===");
        int[] dados = {5, 12, 3, 8, 15, 10, 2};
        int N = 10;
        System.out.println("Conjunto de dados: " + Arrays.toString(dados));
        System.out.println("Quantidade de numeros entre o primeiro dado (5) e N (" + N + "): " + contagem(dados, N));
    }

    // 1. Número é primo
    public static boolean isPrimo(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // 2. Somatório
    public static int somatorio(int[] numeros) {
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        return soma;
    }

    // 3. Fibonacci
    public static void fibonacci(int n) {
        if (n <= 0) {
            System.out.println("N deve ser maior que 0.");
            return;
        }
        int a = 0, b = 1;
        System.out.print(a);
        if (n > 1) {
            System.out.print(", " + b);
            for (int i = 2; i < n; i++) {
                int proximo = a + b;
                System.out.print(", " + proximo);
                a = b;
                b = proximo;
            }
        }
        System.out.println();
    }

    // 4. Máximo divisor comum (MDC)
    public static int mdc(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    // 5. Ordenação (Quicksort)
    public static void quicksort(int[] array, int inicio, int fim) {
        if (inicio < fim) {
            int indicePivo = particionar(array, inicio, fim);
            quicksort(array, inicio, indicePivo - 1);
            quicksort(array, indicePivo + 1, fim);
        }
    }

    private static int particionar(int[] array, int inicio, int fim) {
        int pivo = array[fim];
        int i = (inicio - 1);
        for (int j = inicio; j < fim; j++) {
            if (array[j] <= pivo) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        int temp = array[i + 1];
        array[i + 1] = array[fim];
        array[fim] = temp;

        return i + 1;
    }

    // 6. Contagem
    public static int contagem(int[] dados, int n) {
        if (dados == null || dados.length == 0) return 0;

        int primeiro = dados[0];
        int limiteInferior = Math.min(primeiro, n);
        int limiteSuperior = Math.max(primeiro, n);

        int contador = 0;
        for (int valor : dados) {
            if (valor >= limiteInferior && valor <= limiteSuperior) {
                contador++;
            }
        }
        return contador;
    }
}