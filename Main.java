import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] numeros = { 12, 5, 8, 3, 19, 7 };
        int[] numeros2 = { -12, 12, 35, 1, 10, 34, 35, -1 };
        int[] numeros3 = { 0, -1, -2 };

        int suma = new Ejercicio01().SumarTodos(numeros);

        int numerosPares = new Ejercicio02().ContarPares(numeros);

        int encontrarMayor = new Ejercicio03().encontrarMayor(numeros);

        int encontrarMenor = new Ejercicio04().encontrarMenor(numeros);

        double promedio = new Ejercicio05().promedio(numeros);

        int encontrarSegundoMayor = new Ejercicio07().encontrarSegundoMayor(numeros3);

        System.out.println("Array: " + Arrays.toString(numeros));
        System.out.println("------------------------------------------------------------------");

        System.out.println("La suma de todos los numeros es: " + suma);

        System.out.println("La cantidad de números pares es: " + numerosPares);

        System.out.println("El número mayor es: " + encontrarMayor);

        System.out.println("El número menor es: " + encontrarMenor);

        System.out.println("El promedio es: " + promedio);

        Ejercicio06.invertirArray(numeros);

        System.out.println("Array invertido: " + Arrays.toString(numeros));

        System.out.println("El segundo número mayor es: " + encontrarSegundoMayor);

        System.out.println("------------------------------------------------------------------");

    }
}
