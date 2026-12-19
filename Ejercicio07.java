public class Ejercicio07 {
    int encontrarSegundoMayor(int[] numeros) {

        if (numeros == null || numeros.length < 2) {
            throw new IllegalArgumentException(
                    "El array no puede ser nulo ni tener menos de dos elementos");
        }

        int mayor = numeros[0];
        int segundoMayor = 0;
        int actual = -1;
        boolean existeSegundoMayor = false;

        for (int i = 1; i < numeros.length; i++) {
            actual = numeros[i];

            if (actual > mayor) {
                segundoMayor = mayor;
                mayor = actual;
                existeSegundoMayor = true;
            } else if (actual != mayor && (!existeSegundoMayor || actual > segundoMayor)) {
                segundoMayor = actual;
                existeSegundoMayor = true;
            }

        }
        if (!existeSegundoMayor) {
            throw new IllegalArgumentException("No existe segundo número mayor");
        }
        return segundoMayor;
    }

}
