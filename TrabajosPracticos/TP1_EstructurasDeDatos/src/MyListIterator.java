import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class MyListIterator<T>  implements Iterator<T> {
    private Nodo<T> putero;

    public MyListIterator(Nodo<T> puntero) {
        this.putero = putero;
    }

    @Override
    public boolean hasNext() {
        return this.putero != null;
    }

    @Override
    public T next() {
        if (this.putero == null){
            throw new NoSuchElementException();
        }
        T info = this.putero.getInfo();
        this.putero = this.putero.getNext();
        return info;
    }

    public T get() {
        return this.putero.getInfo();
    }


}
