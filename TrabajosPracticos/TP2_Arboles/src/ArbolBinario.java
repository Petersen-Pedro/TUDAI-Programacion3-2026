public class ArbolBinario {

    private NodoArbol root;

    public ArbolBinario() {
        this.root = null;
    }

    public Integer getRoot(){
        if(this.root != null){
            return this.root.getInfo();
        }
        return null;
    }

    public boolean hasElem(Integer x){
        if (this.root == null){
            return false;
        } else if(this.root.getInfo().equals(x)){
            return true;
        }
        return findElemOrdenado(x, this.root);
    }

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

    public boolean idEmpty(){
        return this.root==null;
    }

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

}
