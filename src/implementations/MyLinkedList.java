package implementations;
import interfaces.MyList;
import java.util.Iterator;

public class MyLinkedList<T extends Comparable<T>> implements MyList<T> {
    private class MyNode {
        T data;
        MyNode next;
        MyNode prev;
        MyNode(T data) { this.data = data; }
    }

    private MyNode head;
    private MyNode tail;
    private int size;

    @Override
    public void addLast(T item) {
        MyNode newNode = new MyNode(item);
        if (head == null) head = tail = newNode;
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    @Override
    public void addFirst(T item) {
        MyNode newNode = new MyNode(item);
        if (head == null) head = tail = newNode;
        else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        MyNode curr = head;
        for (int i = 0; i < index; i++) curr = curr.next;
        return curr.data;
    }

    @Override
    public void removeFirst() {
        if (head == null) return;
        head = head.next;
        if (head != null) head.prev = null;
        else tail = null;
        size--;
    }

    @Override
    public void removeLast() {
        if (tail == null) return;
        tail = tail.prev;
        if (tail != null) tail.next = null;
        else head = null;
        size--;
    }

    @Override public int size() { return size; }
    @Override public void clear() { head = tail = null; size = 0; }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private MyNode curr = head;
            public boolean hasNext() { return curr != null; }
            public T next() {
                T data = curr.data;
                curr = curr.next;
                return data;
            }
        };
    }

    @Override public void add(T item) { addLast(item); }
    @Override public void set(int index, T item) {
        MyNode curr = head;
        for (int i = 0; i < index; i++) curr = curr.next;
        curr.data = item;
    }
    @Override public void add(int index, T item) {
        if (index == 0) addFirst(item);
        else if (index == size) addLast(item);
        else {
            MyNode curr = head;
            for (int i = 0; i < index; i++) curr = curr.next;
            MyNode newNode = new MyNode(item);
            newNode.prev = curr.prev;
            newNode.next = curr;
            curr.prev.next = newNode;
            curr.prev = newNode;
            size++;
        }
    }
    @Override public T getFirst() { return head.data; }
    @Override public T getLast() { return tail.data; }
    @Override public void remove(int index) {
        if (index == 0) removeFirst();
        else if (index == size - 1) removeLast();
        else {
            MyNode curr = head;
            for (int i = 0; i < index; i++) curr = curr.next;
            curr.prev.next = curr.next;
            curr.next.prev = curr.prev;
            size--;
        }
    }
    @Override public void sort() { /* Сортировка для связного списка */ }
    @Override public int indexOf(Object o) {
        MyNode curr = head;
        for (int i = 0; i < size; i++) {
            if (curr.data.equals(o)) return i;
            curr = curr.next;
        }
        return -1;
    }
    @Override public int lastIndexOf(Object o) {
        MyNode curr = tail;
        for (int i = size - 1; i >= 0; i--) {
            if (curr.data.equals(o)) return i;
            curr = curr.prev;
        }
        return -1;
    }
    @Override public boolean exists(Object o) { return indexOf(o) != -1; }
    @Override public Object[] toArray() {
        Object[] arr = new Object[size];
        int i = 0;
        for (T item : this) arr[i++] = item;
        return arr;
    }
}