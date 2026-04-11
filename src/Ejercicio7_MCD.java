public class Ejercicio7_MCD {

    public static int mcd(int m, int n) {
        if (n == 0) return m;
        return mcd(n, m % n);
    }

    public static void main(String[] args) {
        int m = 48, n = 18;

        if (m < n) {
            int temporal = m;
            m = n;
            n = temporal;
        }

        System.out.println("El MCD de (" + m + ", " + n + ") = " + mcd(m, n));
    }
}