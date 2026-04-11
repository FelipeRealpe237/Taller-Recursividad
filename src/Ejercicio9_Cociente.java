public class Ejercicio9_Cociente {

    public static int cociente(int dividendo, int divisor) {
        if (dividendo < divisor) return 0;
        return 1 + cociente(dividendo - divisor, divisor);
    }

    public static void main(String[] args) {
        int dividendo = 10, divisor = 3;
        System.out.println("El cociente de la división " + dividendo + " / " + divisor + " = " + cociente(dividendo, divisor));
    }
}