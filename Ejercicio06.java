public class Ejercicio06 {
    public static void invertirArray(int[] numeros) {

        if (numeros == null) {
            throw new IllegalArgumentException(
                    "El array no puede ser nulo");
        }

        int inicio = 0;
        int fin = numeros.length - 1;

        System.out.println("Valor inicio: " + inicio);
        System.out.println("Valor fin: " + fin);

        while (inicio < fin) {
            int temp = numeros[inicio];
            numeros[inicio] = numeros[fin];
            numeros[fin] = temp;

            inicio++;
            System.out.println("Valor inicio: " + inicio);
            fin--;
            System.out.println("Valor fin: " + fin);
        }

    }
}
