public class Ejercicio5_SumatoriaNumero {

    public static int sumatoria(int n) {
        if (n == 0) return 0;
        return n + sumatoria(n - 1);
    }

    public static void main(String[] args) {
        int numero = 100;
        System.out.println("La sumatoria hasta " + numero + " = " + sumatoria(numero));
    }
}