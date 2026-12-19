public class Ejercicio04 {
    int encontrarMenor(int[] numeros) {
        if (numeros == null) {
            throw new IllegalArgumentException(
                    "El array no puede ser nulo");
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
