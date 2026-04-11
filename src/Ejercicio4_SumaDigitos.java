public class Ejercicio4_SumaDigitos {

    public static int sumaDigitos(int n) {
        if (n == 0) return 0;
        return (n % 10) + sumaDigitos(n / 10);
    }

    public static void main(String[] args) {
        int numero = 123;
        System.out.println("La suma de los dígitos " + numero + " = " + sumaDigitos(numero));
    }
}