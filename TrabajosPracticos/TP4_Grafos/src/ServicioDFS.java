import java.util.*;

public class ServicioDFS<T, G extends Grafo<T>> {
    private G grafo;
    private static final int BLANCO = 0; ///No visitado
    private static final int AMARILLO = 1; ///Vistado, pero no terminado
    private static final int NEGRO = 2; ///Visitado y terminado
    private final HashMap<Integer, Integer> distancias = new HashMap<>();
    private int tiempo;

    /* Ejercicio 2
    Implemente los recorridos Depth-First-Search y Breadth-First-Search. */

    public ServicioDFS(G grafo) {
        this.grafo = grafo;
    }

    /// Complejidad computacional O(|V| + |A|) con Lista de Adyasencia
    /// |V| es el total de Vertices y |A| es el total de arcos del grado.
    public void DFS(){
        HashMap<Integer, Integer> listadoColor = new HashMap<>();
        Iterator<Integer> verticesIterator = grafo.obtenerVertices();

        /// Inicializar todos los vertices no visitados
        while (verticesIterator.hasNext()){
            listadoColor.put(verticesIterator.next(), BLANCO);
        }

        tiempo = 0;
        verticesIterator = grafo.obtenerVertices();

        /// / Inicializamos el DFS en cada vertice que aun no haya sido visitado.
        while (verticesIterator.hasNext()){
            Integer vertice = verticesIterator.next();
            if(listadoColor.get(vertice) == BLANCO){
                DFSvisitar(vertice, listadoColor);
            }
        }
    }

    public void DFSvisitar(Integer vertice, HashMap<Integer, Integer> listadoColor){
        ///  Marcar el vertice como en proceso.
        listadoColor.put(vertice, AMARILLO);
        tiempo++;

        Iterator<Integer> vecinosIterator = grafo.obtenerAdyacentes(vertice);

        while (vecinosIterator.hasNext()){
            Integer vecino = vecinosIterator.next();

            /// Si el vecino aun no ha sido visitado, llamamos recursivamente a explorarlo.
            if(listadoColor.get(vecino) == BLANCO){
                DFSvisitar(vecino, listadoColor);
            } else {
                ///  Si encontramos un vertice que aun  esta en proceso, tenemos un ciclo.
                /// Un vertice AMARILLO nos indica que regresamos a un nodo que no ha terminado, indicando la precensia de un ciclo en el grafo.

                if (listadoColor.get(vecino) == AMARILLO) {
                    System.out.println("TENEMOS UN CICLO");
                }
            }

        }
        /// Al terminar de explorar los vecinos, marcamos el vertice como terminado
        listadoColor.put(vertice, NEGRO);

        /// Guardamos el tiempo de finalizacion del vertice.
        distancias.put(vertice, tiempo);

    }

    /* Ejercicio 4
    Escribir un algoritmo que, dado un grafo dirigido y dos vértices i, j de este grafo, devuelva el camino simple (sin ciclos) de mayor longitud del vértice i al vértice j. Puede suponerse que el grafo de entrada es acíclico. */

    public List<Integer> caminoMasLargo (int inicio, int fin){
        DFS(); /// Calculo las distancias con DFS
        List<Integer> camino = new ArrayList<>();
        int actual = fin;
        camino.add(actual);

        while (actual != inicio) {
            int mejorVecino = -1;
            int mejorDistancia = -1;
            Iterator<Integer> adyacentesIterator = grafo.obtenerAdyacentes(actual);

            while (adyacentesIterator.hasNext()) {
                int vecino = adyacentesIterator.next();

                /// Solo concidero los vecinos que estan registrados en las distancias y que poseen menor tiempo de finalizacion que el tiempo actual
                if (distancias.containsKey(vecino) && distancias.get(vecino) < distancias.getOrDefault(actual, 0)) {

                    /// Me quedo con el que tiene MAYOR distancia
                    if (distancias.get(vecino) > mejorDistancia) {
                        mejorVecino = vecino;
                        mejorDistancia = distancias.get(vecino);
                    }
                }
            }

            ///  Avanzo al mejor vecino encotnrado y lo agrego al camino
            actual = mejorVecino;
            camino.add(actual);
        }

        /// Hay que invertir el orden porque comenzamos desde el final.
        Collections.reverse(camino);
        return camino;
    }

    public List<Integer> caminoMasLargoEntre(int inicio, int fin) {
        return caminoMasLargo(inicio, fin);
    }





}
