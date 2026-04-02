import org.w3c.dom.Node;

import java.util.Iterator;
import java.util.Objects;

public class MySimpleLinkedList<T extends Comparable<T>> implements Iterable<T> {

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

    public void insertOrderd(T info){
        Nodo<T> nuevo = new Nodo<>(info, null);
        if (this.first == null || this.first.getInfo().compareTo(nuevo.getInfo()) >= 0) {
            // Si la lista esta vacia o el nuevo elemeto es meor que el primero.
            nuevo.setNext(this.first);
            this.first = nuevo;
        } else {
            Nodo<T> actual = this.first;
            Nodo<T> aux = null;
            while (actual != null && actual.getInfo().compareTo(info) < 0) {
                aux = actual;
                actual = actual.getNext();
            }
            nuevo.setNext(actual);
            aux.setNext(nuevo);
        }
    }

    public T extractFrotn() {
        if (this.first == null) {
            return null;
        }
        T info = this.first.getInfo();
        this.first = this.first.getNext();
        return info;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }
    public int size() {
        return this.size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Nodo<T> aux = this.first;
        while (aux != null) {
            sb.append(aux.getInfo());
            if (aux.getNext() != null) {
                sb.append(",");
            }
            aux = aux.getNext();
        }
        sb.append("]");
        return sb.toString();
    }


    // Ejercicio 3
    public int indexOf(T info) {
        int index = 0;
        Nodo<T> aux = this.first;
        while (aux != null) {
            if (Objects.equals(aux.getInfo(), info)) {
                return index;
            }
            aux = aux.getNext();
            index++;
        }
        return -1;
    }

    @Override
    public Iterator<T> iterator() {
        return new MyListIterator<T>(this.first);
    }

    public T get(int index) {
        if (index < 0 || index >= this.size){
            throw new IndexOutOfBoundsException("index fuera de rango");
        }

        Nodo<T> actual = this.first;
        for (int i = 0; i < index; i++) {
            actual = actual.getNext();
        }
        return actual.getInfo();
    }
}
