package EJ1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            Class<?> clazz = Persona.class;

            for (java.lang.reflect.Constructor<?> c : clazz.getDeclaredConstructors()) {
                System.out.println(c);
            }

            java.lang.reflect.Constructor<?> cons = clazz.getConstructor(String.class, int.class);
            Object persona = cons.newInstance("Ana", 20);

            java.lang.reflect.Field nombreField = clazz.getDeclaredField("nombre");
            nombreField.setAccessible(true);
            nombreField.set(persona, "Carlos");

            java.lang.reflect.Method mostrarInfo = clazz.getMethod("mostrarInfo");
            mostrarInfo.invoke(persona);

            java.lang.reflect.Method saludar = clazz.getDeclaredMethod("Saludar");
            saludar.setAccessible(true);
            Object saludo = saludar.invoke(persona);
            System.out.println(saludo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}