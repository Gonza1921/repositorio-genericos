package EJ3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> enteros = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        List<String> cadenas = new ArrayList<>(Arrays.asList("uno", "dos", "tres"));

        System.out.println("Imprimiendo lista de enteros:");
        imprimirLista(enteros);

        System.out.println("Imprimiendo lista de cadenas:");
        imprimirLista(cadenas);
    }

    public static <T> void imprimirLista(List<T> lista) {
        for (T elemento : lista) {
            System.out.println(elemento);
        }
    }
}
