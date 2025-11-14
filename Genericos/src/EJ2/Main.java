package EJ2;

import EJ2.Caja;
import EJ1.Persona;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Caja<Integer> cajaEntero = new Caja<>(123);
        Caja<Persona> cajaPersona = new Caja<>(new Persona("Ana", 20));

        System.out.println("Caja<Integer>: " + cajaEntero.get());
        System.out.println("Caja<Persona>:");
        cajaPersona.get().mostrarInfo();

        List lista = new ArrayList();
        lista.add("texto");
        lista.add(42);
        System.out.println("Lista sin genéricos (raw) contiene: " + lista);

        try {
            String s1 = (String) lista.get(0);
            System.out.println("Elemento 0 como String: " + s1);
            String s2 = (String) lista.get(1);
            System.out.println("Elemento 1 como String: " + s2);
        } catch (ClassCastException e) {
            System.out.println("Error de casteo en lista sin genéricos: " + e.getMessage());
        }

        List<String> listaStrings = new ArrayList<>();
        listaStrings.add("hola");
        System.out.println("Lista<String> contiene: " + listaStrings);
        String sOk = listaStrings.get(0);
        System.out.println("Acceso seguro sin casteo: " + sOk);
    }
}
