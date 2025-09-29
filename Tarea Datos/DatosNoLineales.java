import java.util.*;

public class Datos_No_Lineales {

    public static void main(String[] args) {

        //  Árbol Binario (solo raíz e hijos)
        Nodo raiz = new Nodo("A");
        raiz.izquierda = new Nodo("B");
        raiz.derecha = new Nodo("C");
        System.out.println("Árbol: " + raiz.valor + " -> " + raiz.izquierda.valor + ", " + raiz.derecha.valor);

        // Grafo simple (conexiones entre nodos)
        Map<String, List<String>> grafo = new HashMap<>();
        grafo.put("X", Arrays.asList("Y", "Z"));
        System.out.println("Grafo: X conectado con " + grafo.get("X"));

        //  Mapa de claves y valores
        HashMap<String, String> paises = new HashMap<>();
        paises.put("GT", "Guatemala");
        paises.put("MX", "México");
        System.out.println("País GT: " + paises.get("GT"));
    }

    static class Nodo {
        String valor;
        Nodo izquierda, derecha;
        Nodo(String v) { valor = v; }
    }
}