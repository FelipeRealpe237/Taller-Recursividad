public class Ejercicio10_Multiplicacion {

    public static int multiplicar(int a, int b) {
        if (b == 0) return 0;
        return a + multiplicar(a, b - 1);
    }

    public static void main(String[] args) {
        int a = 7, b = 4;
        System.out.println("La multiplicación de " + a + " x " + b + " = " + multiplicar(a, b));
    }
}