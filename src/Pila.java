public class Pila {
    private char[] elementos;
    private int tope;
    private int capacidad;

    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new char[capacidad];
        this.tope = -1;
    }

    public void push(char elemento) {
        if (tope == capacidad - 1) {
            System.out.println("Pila llena");
            return;
        }
        elementos[++tope] = elemento;
    }

    public char pop() {
        if (tope == -1) {
            System.out.println("Pila vacía");
            return '\0';
        }
        return elementos[tope--];
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public int size() {
        return tope + 1;
    }
}

