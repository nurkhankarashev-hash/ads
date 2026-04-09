package interfaces;
import java.util.Iterator;

public interface MyList<T> extends Iterable<T> {
    void add(T item); [cite: 8]
    void set(int index, T item); [cite: 9]
    void add(int index, T item); [cite: 10]
    void addFirst(T item); [cite: 11]
    void addLast(T item); [cite: 12]
    T get(int index); [cite: 13]
    T getFirst(); [cite: 14]
    T getLast(); [cite: 15]
    void remove(int index); [cite: 16]
    void removeFirst(); [cite: 17]
    void removeLast(); [cite: 18]
    void sort(); [cite: 19]
    int indexOf(Object object); [cite: 20]
    int lastIndexOf(Object object); [cite: 21]
    boolean exists(Object object); [cite: 21]
    Object[] toArray(); [cite: 22]
    void clear(); [cite: 23]
    int size(); [cite: 24]
}