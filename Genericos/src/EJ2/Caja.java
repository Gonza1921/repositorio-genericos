package EJ2;

public class Caja<T> {
    private T valor;

    public Caja() {
    }

    public Caja(T valor) {
        this.valor = valor;
    }

    public T get() {
        return valor;
    }

    public void set(T valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return String.valueOf(valor);
    }
}
