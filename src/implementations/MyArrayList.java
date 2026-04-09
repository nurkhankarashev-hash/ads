package implementations;
import interfaces.MyList;
import java.util.Iterator;

public class MyArrayList<T extends Comparable<T>> implements MyList<T> {
    private Object[] elements;
    private int size;

    public MyArrayList() {
        this.elements = new Object[10];
        this.size = 0;
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            Object[] newArr = new Object[elements.length * 2];
            System.arraycopy(elements, 0, newArr, 0, elements.length);
            elements = newArr;
        }
    }

    @Override
    public void add(T item) {
        ensureCapacity();
        elements[size++] = item;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return (T) elements[index];
    }

    @Override
    public void sort() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (((T) elements[j]).compareTo((T) elements[j + 1]) > 0) {
                    Object temp = elements[j];
                    elements[j] = elements[j + 1];
                    elements[j + 1] = temp;
                }
            }
        }
    }

    @Override public int size() { return size; }
    @Override public void clear() { size = 0; }
    @Override public Object[] toArray() {
        Object[] res = new Object[size];
        System.arraycopy(elements, 0, res, 0, size);
        return res;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int cursor = 0;
            public boolean hasNext() { return cursor < size; }
            public T next() { return (T) elements[cursor++]; }
        };
    }

    @Override public void set(int index, T item) { elements[index] = item; }
    @Override public void addFirst(T item) { add(0, item); }
    @Override public void addLast(T item) { add(item); }
    @Override public T getFirst() { return get(0); }
    @Override public T getLast() { return get(size - 1); }
    @Override public void removeFirst() { remove(0); }
    @Override public void removeLast() { remove(size - 1); }
    @Override public void remove(int index) {
        for (int i = index; i < size - 1; i++) elements[i] = elements[i+1];
        size--;
    }
    @Override public void add(int index, T item) {
        ensureCapacity();
        for (int i = size; i > index; i--) elements[i] = elements[i-1];
        elements[index] = item; size++;
    }
    @Override public int indexOf(Object o) {
        for (int i = 0; i < size; i++) if (elements[i].equals(o)) return i;
        return -1;
    }
    @Override public int lastIndexOf(Object o) {
        for (int i = size - 1; i >= 0; i--) if (elements[i].equals(o)) return i;
        return -1;
    }
    @Override public boolean exists(Object o) { return indexOf(o) != -1; }
}