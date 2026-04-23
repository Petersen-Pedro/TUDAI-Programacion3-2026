import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

public class GrafoDirigido<T> implements Grafo<T> {
    private HashMap<Integer, LinkedList<Arco <T>>> vertices;
    /// una tabla hash que asocia a cada vertice (representado por un entero)
    /// una lista de arcos (representada por LinkedList<Arco<T>>)

    public GrafoDirigido(){
        this.vertices = new HashMap<>();
    }

    @Override
    public void agregarVertice(int verticeId) {
        if(!vertices.containsKey(verticeId)){
            vertices.put(verticeId, new LinkedList<Arco<T>>());
            /// Agrego el vertice al grafo, con una lista vacia de arcos (ya que no tiene arcos asociados)
        }
    }

    @Override
    public void borrarVertice(int verticeId) {
        if(vertices.containsKey(verticeId)){
            /// Elimino el vertice de los conjuntos de adyacentes de los demas vertices.
            for(Integer vecino : vertices.keySet()){
                ///  .keySet() devuelve un conjunto con los vertices del grafo
                LinkedList<Arco<T>> arcosVecino = vertices.get(vecino);
                arcosVecino.removeIf(arco -> arco.getVerticeDestino() == verticeId);
                /// removeIf elimina los arcos que cumplen la condicion dada
                /// (en este caso, los arcos que tienen como destino el verticeId que queremos eliminar)
            }
            vertices.remove(verticeId);
        }
    }

    @Override
    public void agregarArco(int verticeId1, int verticeId2, T etiqueta) {
        if(vertices.containsKey(verticeId1) || vertices.containsKey(verticeId2)){
            vertices.get(verticeId1).add(
                    new Arco<T>(verticeId1, verticeId2, etiqueta)
            );
        }
    }

    @Override
    public void borrarArco(int verticeId1, int verticeId2) {
        if(vertices.containsKey(verticeId1) &&  vertices.containsKey(verticeId2)){
            LinkedList<Arco<T>> arcosVecino = vertices.get(verticeId1);
            arcosVecino.removeIf(arco -> arco.getVerticeDestino() == verticeId2);
        }
    }

    @Override
    public boolean contieneVertice(int verticeId) {
        return vertices.containsKey(verticeId);
    }

    @Override
    public boolean existeArco(int verticeId1, int verticeId2) {
        if (!vertices.containsKey(verticeId1) || !vertices.containsKey(verticeId2)){
            return false;
        } else {
            LinkedList<Arco<T>> arcos = vertices.get(verticeId1);

            for (Arco<T> arco : arcos) {
                if (arco.getVerticeDestino() == verticeId2){
                    return true;
                }
            }
            return false;
        }
    }

    @Override
    public Arco<T> obtenerArco(int verticeId1, int verticeId2) {
        if(!vertices.containsKey(verticeId1) || !vertices.containsKey(verticeId2)){
            return null;
        } else if (existeArco(verticeId1, verticeId2)){
            LinkedList<Arco<T>> arcos = vertices.get(verticeId1);
            for (Arco<T> arco : arcos){
                if (arco.getVerticeDestino() == verticeId2){
                    return arco;
                }
            }
        }
        return null;
    }

    @Override
    public int cantidadVertices() {
        return vertices.size();
    }

    @Override
    public int cantidadArcos() {
        int total = 0;
        for (LinkedList<Arco<T>> arcos : vertices.values()){
            //  .values() es un metodo de HashMap que devuelve una
            //  coleccion con los valores asociados a cada
            //  clave (en este caso, las listas de arcos)
            total += arcos.size();
        }
        return total;
    }

    @Override
    public Iterator<Integer> obtenerVertices() {
        Iterator<Integer> iterator = vertices.keySet().iterator();
        /// .keySet() devuelve un conjunto con los vertices del grafo, y
        /// .iterator() devuelve un iterador para recorrer ese conjunto
        return iterator;
    }

    @Override
    public Iterator<Integer> obtenerAdyacentes(int verticeId) {
        if(!vertices.containsKey(verticeId)){
            return null;
        }

        LinkedList<Integer> vecinos = new LinkedList<>();

        for (Arco<T> arco : vertices.get(verticeId)){
            vecinos.add(arco.getVerticeDestino());
        }

        return vecinos.iterator();
    }

    @Override
    public Iterator<Arco<T>> obtenerArcos() {
        LinkedList<Arco<T>> arcos = new LinkedList<>();

        for (LinkedList<Arco<T>> listaAdyacentes : vertices.values()){
            arcos.addAll(listaAdyacentes);
        }

        return arcos.iterator();
    }

    @Override
    public Iterator<Arco<T>> obtenerArcos(int verticeId) {
        LinkedList<Arco<T>> arcos = new LinkedList<>();
        for (LinkedList<Arco<T>> listaAdyacencia : vertices.values()){
            arcos.addAll(listaAdyacencia);
        }
        return arcos.iterator();
    }

}