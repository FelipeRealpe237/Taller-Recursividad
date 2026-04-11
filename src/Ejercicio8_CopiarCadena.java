public class Ejercicio8_CopiarCadena {

    public static String copiar(String original, int i) {
        if (i == original.length()) return "";
        return original.charAt(i) + copiar(original, i + 1);
    }

    public static void main(String[] args) {
        String original = "Programación";
        String copia = copiar(original, 0);

        System.out.println("La copia de la cadena '" + original + "' es = " + copia);
    }
}