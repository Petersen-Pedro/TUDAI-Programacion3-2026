import java.util.HashMap;
import java.util.Iterator;

public class ServicioDFS<T, G extends Grafo<T>> {
    private G grafo;
    private static final int BLANCO = 0; ///No visitado
    private static final int AMARILLO = 1; ///Vistado, pero no terminado
    private static final int NEGRO = 2; ///Visitado y terminado
    private final HashMap<Integer, Integer> distacias = new HashMap<>();
    private int tiempo;

    /* Ejercicio 2
    Implemente los recorridos Depth-First-Search y Breadth-First-Search. */

    public ServicioDFS(G grafo) {
        this.grafo = grafo;
    }

    /// Complejidad computacional O(|V| + |A|) con Lista de Adyasencia
    /// |V| es el total de Vertices y |A| es el total de arcos del grado.
    public void DFS(){
        HashMap<Integer, Integer> color = new HashMap<>();
        Iterator<Integer> verticesIterator = grafo.obtenerVertices();

        /// Inicializar todos los vertices no visitados
        while (verticesIterator.hasNext()){
            color.put(verticesIterator.next(), BLANCO);
        }

        tiempo = 0;
        verticesIterator = grafo.obtenerVertices();

        /// / Inicializamos el DFS en cada vertice que aun no haya sido visitado.
        while (verticesIterator.hasNext()){
            Integer vertice = verticesIterator.next();
            if(color.get(vertice) == BLANCO){
                DFSvisitar(vertice, color);
            }
        }
    }

    public void DFSvisitar(Integer vertice, HashMap<Integer, Integer> color){
        ///  Marcar el vertice como en proceso.
        color.put(vertice, AMARILLO);
        tiempo++;

        Iterator<Integer> vecinosIterator = grafo.obtenerVertices();

        while (vecinosIterator.hasNext()){
            Integer vecino = vecinosIterator.next();

            /// Si el vecino aun no ha sido visitado, llamamos recursivamente a explorarlo.
            if(color.get(vecino) == BLANCO){
                DFSvisitar(vecino, color);
            }
            /// Al terminar de explorar los vecinos, marcamos el vertice como terminado
            color.put(vertice, NEGRO);

            /// Guardamos el tiempo de finalizacion del vertice.
            distacias.put(vertice, tiempo);
        }

    }


}
