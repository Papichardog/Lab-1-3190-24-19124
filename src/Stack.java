
public class Stack {
    public static void main(String[] args) {
        // Usamos java.util.Stack explícitamente para evitar el conflicto de nombres
        java.util.Stack<String> miPila = new java.util.Stack<>();


        miPila.push("Hola Mundo");
        miPila.push("Estructuras de Datos");
        miPila.push("Laboratorio 1");


        System.out.println("Elementos en la Pila");
        System.out.println(miPila);

        // 3. Ver el elemento de hasta arriba sin quitarlo (Peek)
        System.out.println("\nElemento en la cima: " + miPila.peek());

        // 4. Quitar el elemento de hasta arriba (Pop)
        System.out.println("Elemento removido: " + miPila.pop());

        // 5. Estado final de la pila
        System.out.println("\nPila final: " + miPila);
    }
}
