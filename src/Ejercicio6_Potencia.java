public class Ejercicio6_Potencia {

    public static int potencia(int base, int exponente) {
        if (exponente == 0) return 1;
        return base * potencia(base, exponente - 1);
    }

    public static void main(String[] args) {
        int base = 2, exponente = 10;
        System.out.println("La potencia de " + base + "^" + exponente + " = " + potencia(base, exponente));
    }
}