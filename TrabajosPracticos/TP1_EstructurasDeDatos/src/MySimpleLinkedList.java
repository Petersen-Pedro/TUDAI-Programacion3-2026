import java.util.Iterator;
import java.util.Objects;

public class MySimpleLinkedList<T> {

    private Nodo<T> first;
    private int size;

    public MySimpleLinkedList() {
        this.first = null;
        this.size = 0;
    }

    public void insertFront(T info) {
        Nodo<T> aux = new Nodo<>(info, this.first);
        this.first = aux;
        this.size++;
    }
}
