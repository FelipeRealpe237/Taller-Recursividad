public class Ejercicio13_Fibonacci {

    public static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        if (n >= 2) return fibonacci(n - 1) + fibonacci(n - 2);
        return 0;
    }

    public static void main(String[] args) {
        int limite = 40;
        
        int i = 0;System.out.print("La serie de Fibonacci hasta " + limite + ": ");
        while (true) {
            int valor = fibonacci(i);
            if (valor > limite) break;
            System.out.print(valor + " ");
            i++;
        }
    }
}