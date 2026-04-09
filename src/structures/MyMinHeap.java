package structures;
import implementations.MyArrayList;

public class MyMinHeap<T extends Comparable<T>> {
    private MyArrayList<T> list = new MyArrayList<>();

    public void insert(T item) {
        list.add(item);
        traverseUp(list.size() - 1);
    }

    public T extractMin() {
        T min = list.get(0);
        list.set(0, list.get(list.size() - 1));
        list.remove(list.size() - 1);
        traverseDown(0);
        return min;
    }

    private void traverseUp(int index) {
        while (index > 0 && list.get(index).compareTo(list.get((index - 1) / 2)) < 0) {
            swap(index, (index - 1) / 2);
            index = (index - 1) / 2;
        }
    }

    private void traverseDown(int index) {
        while (2 * index + 1 < list.size()) {
            int j = 2 * index + 1;
            if (j + 1 < list.size() && list.get(j).compareTo(list.get(j + 1)) > 0) j++;
            if (list.get(index).compareTo(list.get(j)) <= 0) break;
            swap(index, j);
            index = j;
        }
    }

    private void swap(int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    public int size() { return list.size(); }
}