public class Ejercicio03 {
    int encontrarMayor(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            throw new IllegalArgumentException(
                    "El array no puede ser nulo ni estar vacío");
        }

        int nroMayor = numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > nroMayor) {
                nroMayor = numeros[i];
            }
        }
        return nroMayor;
    }
}
