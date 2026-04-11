public class Ejercicio12_SumaMatriz {

    public static int sumaMatriz(int[][] matriz, int fila, int columna) {
        int m = matriz.length;
        int n = matriz[0].length;
        if (fila == m) return 0;
        if (columna == n) return sumaMatriz(matriz, fila + 1, 0);
        return matriz[fila][columna] + sumaMatriz(matriz, fila, columna + 1);
    }

    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("La suma de la matriz = " + sumaMatriz(matriz, 0, 0));
    }
}