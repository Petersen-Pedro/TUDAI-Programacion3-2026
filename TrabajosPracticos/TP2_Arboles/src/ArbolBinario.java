import java.util.ArrayList;
import java.util.List;

public class ArbolBinario {

    private NodoArbol root;

    public ArbolBinario() {
        this.root = null;
    }

    /// 0(1) Solo accedo al nodo especifico
    public Integer getRoot(){
        if(this.root != null){
            return this.root.getInfo();
        }
        return null;
    }

    ///  O(n) ya que recorre desde la raiz hasta encontrar el valor, pudiendo llegar a recorrer la totalidad el arbol.
    public boolean hasElem(Integer x){
        if (this.root == null){
            return false;
        } else if(this.root.getInfo().equals(x)){
            return true;
        }
        return findElemOrdenado(x, this.root);
    }

    //
    private boolean findElemOrdenado(Integer x, NodoArbol nodo){
        if (x.equals(nodo.getInfo())){
            return true;
        } else if (nodo.getLeft()!= null && x < nodo.getInfo()){
            return this.findElemOrdenado(x, nodo.getLeft());
        }  else if (nodo.getRight()!= null && x > nodo.getInfo()){
            return this.findElemOrdenado(x, nodo.getRight());
        }
        return false;
    }

    ///  O(1) Solo verifica si root es null
    public boolean idEmpty(){
        return this.root==null;
    }

    ///  O(h) Recorre desde raíz hasta encontrar posición de inserción
    public void add(Integer x){
        NodoArbol nuevo = new NodoArbol(x);
        if (this.root == null){
            this.root = nuevo;
        } else {
        insertNodo(nuevo, this.root);
        }
    }

    private void insertNodo(NodoArbol nuevo, NodoArbol nodo){
        if (nodo.getInfo() > nuevo.getInfo()){
            if (nodo.getLeft() == null){
                nodo.setLeft(nuevo);
            }  else {
                insertNodo(nodo.getLeft(), nuevo);
            }
        } else {
            if (nodo.getRight() == null){
                nodo.setRight(nuevo);
            } else {
                insertNodo(nodo.getRight(), nuevo);
            }
        }
    }

    ///  O(h) Busca el nodo (O(h)) + operación de borrado (O(1) o O(h) en caso de dos hijos)
    public boolean delete (Integer x){
        if (this.root == null){
            return false;
        } else {
            this.root = delete(x, this.root);
            return true;
        }
    }


    private NodoArbol delete(Integer x, NodoArbol nodo){
        if (x < nodo.getInfo()){ // Si X es menor que el nodo
            nodo.setLeft(delete(x, nodo.getLeft()));
        } else if (x > nodo.getInfo()){ // Si X es mayor que el nodo
            nodo.setRight(delete(x, nodo.getRight()));
        } else {
            // Llegue al nodo
            if (nodo.getLeft() == null){    // Si no hay nada a la izquierda
                return nodo.getRight();     // retorno el nodo de la derecha
            } else if (nodo.getRight() == null){    // Si no hay nada a la derecha
                return nodo.getLeft();  // retorno el nodo de la izquierda
            }
            NodoArbol minXNodo = findMinValue(nodo.getRight());
                /// Busco la hoja mas pequeña
            nodo.setInfo(minXNodo.getInfo());
                /// Cambio la info del nodo por la info de la hoja derecha mas pequeña
                /// Que sigue siendo mas pequeña que toda la rama redecha,
                /// pero mayor que la rama izquierda, cosnervando el orden del arbol
            nodo.setRight(delete(x, minXNodo.getRight()));
                /// Elimino la hoja derecha mas pequeña, que es la que acabo de copiar, y la reemplazo por su nodo derecho, que puede ser null o un nodo con hijos a su derecha, pero no a su izquierda, ya que es la hoja mas pequeña
        }
        return nodo;

    }

    private NodoArbol findMinValue(NodoArbol nodo){
        NodoArbol minXNodo = nodo;
        while (minXNodo.getLeft() != null){
            minXNodo = minXNodo.getLeft();
        }
        return minXNodo;
    }

    /// O(n)	Recorre todos los nodos del árbol (visita cada nodo una vez)
    public int getHeight(){
        return getHeight(this.root);
    }
    private int getHeight(NodoArbol nodo){
        if (nodo == null ){
            return 0;
        }
        int leftHeight = getHeight(nodo.getLeft());
        int rightHeight = getHeight(nodo.getRight());

        return Math.max(leftHeight, rightHeight) + 1;
    }

    ///  O(n)	Recorre todos los nodos en orden post
    public void printPosOrder(){
        printPosOrder(this.root);
    }
    private void printPosOrder(NodoArbol nodo){
        if (nodo == null){
            printPosOrder(nodo.getLeft());
            printPosOrder(nodo.getRight());
            System.out.println(nodo.getInfo() + " ");
        }
    }

    ///  O(n)	Recorre todos
    public void printPreOrder(){
        printPreOrder(this.root);
    }
    private void printPreOrder(NodoArbol nodo){
        if (nodo != null){
            System.out.println(nodo.getInfo() + " ");
            printPosOrder(nodo.getLeft());
            printPosOrder(nodo.getRight());
        }
    }

    ///  O(n)	Recorre todos
    public void printPostOrder(){
        printPostOrder(this.root);
    }
    private void printPostOrder(NodoArbol nodo){
        if (nodo != null){
            printPostOrder(nodo.getLeft());
            System.out.println(nodo.getInfo() + " ");
            printPostOrder(nodo.getRight());
        }
    }

    ///  O(n)	Recorre todos
    public List<Integer> getLongestBranch() {
        List<Integer> longestBranch = new ArrayList<>();
        List<Integer> currentBranch = new ArrayList<>();
        getLongestBranch(this.root, currentBranch, longestBranch);
        return longestBranch;
    }
    private void getLongestBranch(NodoArbol nodo, List<Integer> longestBranch, List<Integer> curretnBranch){
        if (nodo != null){
            curretnBranch.add(nodo.getInfo());

            if (nodo.getLeft() == null && nodo.getRight() == null){
                if (curretnBranch.size() > longestBranch.size()){
                    longestBranch.clear();
                    longestBranch.addAll(curretnBranch);
                }
            } else {
                getLongestBranch(nodo.getLeft(), longestBranch, curretnBranch);
                getLongestBranch(nodo.getRight(), longestBranch, curretnBranch);
            }
            curretnBranch.remove(curretnBranch.size() - 1);/// Eliminamos el ultimo elemento para poder volver hacia atras y no acumular elementos que se encuetnra en el nuevo arreglo.
        }
    }

    ///  O(n)	Recorre todos
    public List getFrontera(){
        List<Integer> hojas = new ArrayList<>();
        getFrontera(this.root, hojas);

        return hojas;
    }
    private void getFrontera(NodoArbol nodo,  List<Integer> hojas){
        if (nodo != null) {
            if (nodo.getLeft() == null && nodo.getRight() == null) {
                hojas.add(nodo.getInfo());
            } else {
                getFrontera(nodo.getLeft(), hojas);
                getFrontera(nodo.getRight(), hojas);
            }
        }
    }

    ///  O(n)	Recorre todos
    public Integer getMaxElem(){
        if (this.root == null){
            return -1;
        }
        NodoArbol nodo = this.root;
        while (nodo.getRight() != null){
            nodo = nodo.getRight();
        }
        return nodo.getInfo();
    }

    public int sumaNodsInternos(){
        return sumaNodsInternos(this.root);
    }
    private int sumaNodsInternos(NodoArbol nodo){
        int suma = 0;
        if (nodo != null){
            if (nodo.getLeft() != null || nodo.getRight() != null){
                suma += nodo.getInfo();
            }
        }
        return suma + sumaNodsInternos(nodo.getLeft()) + sumaNodsInternos(nodo.getRight());
    }

    /// Hojas matores que K
    public List hojasMayoresK(int k){
        List<Integer> hojasMayyores = new ArrayList<>();
        hojasMayoresK(k, this.root, hojasMayyores);
        return hojasMayyores;
    }
    private void hojasMayoresK(int k, NodoArbol nodo, List<Integer> hojasMayyores){
        if (nodo != null){
            if ((nodo.getLeft() == null && nodo.getRight() == null) && nodo.getInfo() > k ) {
                hojasMayyores.add(nodo.getInfo());
            } else {
                if (nodo.getLeft() != null && nodo.getLeft().getInfo() > k){
                    hojasMayoresK(k, nodo.getLeft(), hojasMayyores);
                }
                if (nodo.getRight() != null && nodo.getRight().getInfo() > k){
                    hojasMayoresK(k, nodo.getRight(), hojasMayyores);
                }
            }
        }
    }

}