package Pila;

    public class Main {
    public static void main(String[] args) {

        Pila pila = new Pila(5);

        pila.push("Google");
        pila.push("YouTube");
        pila.push("Facebook");

        System.out.println("\nContenido de la pila:");
        pila.mostrar();

        System.out.println("\nElemento en el tope: " + pila.peek());

        System.out.println("\nEliminando: " + pila.pop());

        System.out.println("\nNuevo tope: " + pila.peek());
    }
}
    

