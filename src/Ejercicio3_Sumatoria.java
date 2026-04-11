public class Ejercicio3_Sumatoria {

    public static double sumatoria(int n) {
        if (n == 1) return 1.0;
        return 1.0 / n + sumatoria(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.printf("La sumatoria de 1+1/2+...+1/%d = %.4f", n, sumatoria(n));
    }
}