public class Ejericio05 {
    double promedio(int[] numeros) {
        long suma = new Ejercicio01().SumarTodos(numeros);
        return (double) suma / numeros.length;
    }
}
