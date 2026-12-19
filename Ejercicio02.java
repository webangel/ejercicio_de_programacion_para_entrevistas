public class Ejercicio02 {

    int ContarPares(int[] numeros) {
        if (numeros == null) {
            throw new IllegalArgumentException(
                    "El array no puede ser nulo");
        }
        int numerosPares = 0;
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                numerosPares += 1;
            }
        }

        return numerosPares;
    }
}
