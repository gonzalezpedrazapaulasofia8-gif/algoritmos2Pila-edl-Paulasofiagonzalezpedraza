package Pila;
public class Pila {

    private String[] elementos;
    private int tope;
    private int capacidad;

    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new String[capacidad];
        this.tope = -1;
    }

    // push
    public boolean push(String elemento) {
        if (tope == capacidad - 1) {
            System.out.println("Pila llena (Stack Overflow)");
            return false;
        }
        tope++;
        elementos[tope] = elemento;
        System.out.println(elemento + " apilado.");
        return true;
    }

    // pop
    public String pop() {
        if (isEmpty()) {
            System.out.println("Pila vacía (Stack Underflow)");
            return null;
        }
        String elemento = elementos[tope];
        elementos[tope] = null;
        tope--;
        return elemento;
    }

    // peek
    public String peek() {
        if (isEmpty()) return null;
        return elementos[tope];
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public int tamanio() {
        return tope + 1;
    }

    //  mostrar
    public void mostrar() {
        for (int i = tope; i >= 0; i--) {
            System.out.println(elementos[i]);
        }
    }
}