public class Ejercicio2_Invertir {

    public static int invertir(int n, int invertido) {
        if (n == 0) return invertido;
        return invertir(n / 10, invertido * 10 + n % 10);
    }

    public static void main(String[] args) {
        int numero = 123;
        System.out.println("El invertido de " + numero + " = " + invertir(numero, 0));
    }
}