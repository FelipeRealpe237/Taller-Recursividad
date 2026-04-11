public class Ejercicio11_SumaVector {

    public static int sumaVector(int[] vector, int i) {
        if (i == vector.length) return 0;
        return vector[i] + sumaVector(vector, i + 1);
    }

    public static void main(String[] args) {
        int[] vector = {50, 100, 150, 70, 250};
        System.out.println("La suma de los " + vector.length + " elementos del vector = " + sumaVector(vector, 0));
    }
}