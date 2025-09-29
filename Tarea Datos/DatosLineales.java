import java.util.*;

public class lineales {
    public static void main(String[] argumentos) {

        // Matriz (arreglo)
        int[] arreglo = {1, 2, 4, 5};
        System.out.println("Matriz: " + Arrays.toString(arreglo));

        // Matriz (bidimensional)
        int[][] matriz = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Matriz: " + Arrays.deepToString(matriz));

        // Lista Enlazada (LinkedList)
        LinkedList<String> listaEnlazada = new LinkedList<>();
        listaEnlazada.add("INCOGNITA");
        listaEnlazada.add("Y");
        listaEnlazada.add("X");
        System.out.println("Lista enlazada: " + listaEnlazada);

        // Pila (Stack)
        Stack<Integer> pila = new Stack<>();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println("Pila: " + pila);

        // Cola (Queue)
        Queue<String> reajusteSalarial = new LinkedList<>();
        reajusteSalarial.add("Primero");
        reajusteSalarial.add("Segundo");
        reajusteSalarial.add("Tercero");
        System.out.println("Cola: " + reajusteSalarial);

        // Deque
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Inicio");
        deque.addLast("Final");
        System.out.println("Deque: " + deque);

        // Lista (ArrayList)
        ArrayList<String> lista = new ArrayList<>();
        lista.add("A");
        lista.add("B");
        lista.add("D");
        System.out.println("Lista de matrices: " + lista);
    }
}
