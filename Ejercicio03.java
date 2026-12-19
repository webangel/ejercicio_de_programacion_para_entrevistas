public class Ejercicio03 {
    int encontrarMayor(int[] numeros) {
        int nroMayor = numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > nroMayor) {
                nroMayor = numeros[i];
            }
        }
        return nroMayor;
    }
}
