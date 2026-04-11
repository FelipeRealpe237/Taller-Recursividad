public class Ejercicio1_Factorial {

    public static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int numero = 5;
        System.out.println("El Factorial de " + numero + " = " + factorial(numero));
    }
}