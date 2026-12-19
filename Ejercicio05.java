public class Ejercicio05 {
    double promedio(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            throw new IllegalArgumentException(
                    "El array no puede ser nulo ni estar vacío");
        }
        long suma = new Ejercicio01().SumarTodos(numeros);
        return (double) suma / numeros.length;
    }
}
