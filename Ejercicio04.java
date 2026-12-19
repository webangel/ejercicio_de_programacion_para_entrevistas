public class Ejercicio04 {
    int encontrarMenor(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            throw new IllegalArgumentException(
                    "El array no puede ser nulo ni estar vacío");
        }

        int nroMenor = numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] < nroMenor) {
                nroMenor = numeros[i];
            }
        }
        return nroMenor;
    }
}
