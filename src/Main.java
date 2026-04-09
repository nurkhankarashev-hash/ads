import implementations.MyArrayList;
import implementations.MyLinkedList;
import structures.MyStack;
import structures.MyQueue;
import structures.MyMinHeap;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Testing MyArrayList ---");
        MyArrayList<Integer> arrayList = new MyArrayList<>();
        arrayList.add(50);
        arrayList.add(10);
        arrayList.add(30);
        System.out.println("Size before sort: " + arrayList.size());
        arrayList.sort();
        System.out.print("Sorted ArrayList: ");
        for (Integer num : arrayList) System.out.print(num + " ");
        System.out.println("\n");


        System.out.println("--- Testing MyLinkedList ---");
        MyLinkedList<String> linkedList = new MyLinkedList<>();
        linkedList.addLast("Middle");
        linkedList.addFirst("Front");
        linkedList.addLast("Back");
        System.out.println("First: " + linkedList.getFirst());
        System.out.println("Last: " + linkedList.getLast());
        System.out.println();


        System.out.println("--- Testing MyStack ---");
        MyStack<Integer> stack = new MyStack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Popped from stack: " + stack.pop()); // Должно быть 3
        System.out.println();


        System.out.println("--- Testing MyQueue ---");
        MyQueue<String> queue = new MyQueue<>();
        queue.enqueue("First");
        queue.enqueue("Second");
        System.out.println("Dequeued: " + queue.dequeue()); // Должно быть First
        System.out.println();


        System.out.println("--- Testing MyMinHeap ---");
        MyMinHeap<Integer> heap = new MyMinHeap<>();
        heap.insert(100);
        heap.insert(5);
        heap.insert(50);
        System.out.println("Min element extracted: " + heap.extractMin()); // Должно быть 5
    }
}