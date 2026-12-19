// EJERCICIO 01 - SUMAR TODOS LOS NÚMEROS
public class Ejercicio01 {

    int SumarTodos(int[] numeros) {

        if (numeros == null) {
            throw new IllegalArgumentException(
                    "El array no puede ser nulo");
        }

        int sumar = 0;

        for (int numero : numeros) {
            sumar += numero;
        }
        return sumar;
    }
}
