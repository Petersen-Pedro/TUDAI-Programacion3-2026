import java.util.*;

public class ServicioBFS<T, G extends Grafo<T>> {
    private G grafo;
    private static final int BLANCO = 0; /// NO_VISITADO
    private static final int AMARILLO = 1; /// VISITADO

    public ServicioBFS(G grafo) {
        this.grafo = grafo;
    }

    public List<Integer> BFS() {
        /// Incicializamos el vertice como NO_VISITADO
        HashMap<Integer, Integer> listaColor = new HashMap<Integer, Integer>();
        Iterator<Integer> verticesIterator = grafo.obtenerVertices();

        while(verticesIterator.hasNext()){
            ///  Antes que nada, limpiamos todos los vertices y los ponemos en blanco.
            listaColor.put(verticesIterator.next(), BLANCO);
        }

        /// Creamos un ArrayList para almacenar el recorrido
        ArrayList<Integer> recorridoBFS = new  ArrayList<Integer>();

        ///  Inicializamos el BFS en cada vertice que aun no haya sido visitado.
        verticesIterator = grafo.obtenerVertices();

        while (verticesIterator.hasNext()) {
            Integer vertice = verticesIterator.next();
            /// Si el vertice no ha sido visitado, llamamos al metodo BFSvisitar.
            if (listaColor.get(vertice) == BLANCO) {
                BFSvisitar(vertice, listaColor, recorridoBFS);
            }
        }

        return recorridoBFS;

    }

    public void BFSvisitar (int vertice, HashMap<Integer, Integer> listaColor, ArrayList<Integer> recorridoBFS){
        listaColor.put(vertice, AMARILLO); /// lo cambiamos a visitado
        Queue<Integer> cola = new LinkedList<>();
        cola.add(vertice);

        while (!cola.isEmpty()) {
            int verticeActual = cola.poll(); /// Obtenemos el vertice actual y lo eliminamos de la cola
            recorridoBFS.add(verticeActual); /// Agregamos el vertice actual al recorrido

            Iterator<Integer> adyacentes = grafo.obtenerAdyacentes(verticeActual); /// Cambio de verticeActual a vertice, para obtener sus adyacentes
            while (adyacentes.hasNext()) {
                Integer v =  adyacentes.next();
                if (listaColor.get(v) == BLANCO) {
                    listaColor.put(v, AMARILLO);
                    cola.add(v);
                }
            }
        }
    }

}






