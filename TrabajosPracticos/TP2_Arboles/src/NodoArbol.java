public class NodoArbol {

    private Integer info;
    private NodoArbol left;
    private NodoArbol right;

    public NodoArbol() {
        this.info = null;
        this.left = null;
        this.right = null;
    }

    public NodoArbol(Integer info) {
        this.info = info;
        this.left = null;
        this.right = null;
    }

    public Integer getInfo() {
        return info;
    }
    public void setInfo(Integer info) {
        this.info = info;
    }

    public NodoArbol getLeft() {
        return left;
    }
    public void setLeft(NodoArbol left) {
        this.left = left;
    }

    public NodoArbol getRight() {
        return right;
    }
    public void setRight(NodoArbol right) {
        this.right = right;
    }
}
