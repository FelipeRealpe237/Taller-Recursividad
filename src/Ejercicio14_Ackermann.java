public class Ejercicio14_Ackermann {

    public static int ackermann(int m, int n) {
        if (m == 0) return n + 1;
        if (m > 0 && n == 0) return ackermann(m - 1, 1);
        if (m > 0 && n > 0) return ackermann(m - 1, ackermann(m, n - 1));
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("El valor de Ackermann(1, 2) = " + ackermann(1, 2));
        System.out.println("El valor de Ackermann(3, 2) = " + ackermann(3, 2));
    }
}