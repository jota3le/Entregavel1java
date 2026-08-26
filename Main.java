
public class Main { // 2. Apenas uma classe pública correspondente ao nome do arquivo

    public static void main(String[] args) {
        System.out.println("=== 1. Número é primo ===");
        int numeroPrimo = 29;
        int numeroNaoPrimo = 15;
        System.out.println(numeroPrimo + " é primo? " + isPrimo(numeroPrimo));
        System.out.println(numeroNaoPrimo + " é primo? " + isPrimo(numeroNaoPrimo));

        // ... demais testes do main ...
    }

    // 3. Os métodos declarados dentro da classe
    public static boolean isPrimo(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Escreva os outros métodos abaixo (somatorio, fibonacci, mdc, etc.)
}