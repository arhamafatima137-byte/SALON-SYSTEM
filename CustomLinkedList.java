import java.util.Iterator;

/** Custom singly Linked List. Used to store the completed service history. */
public class CustomLinkedList<T> implements Iterable<T> {

    private class Node {
        T data;
        Node next;
        Node(T data) { this.data = data; }
    }

    private Node head;
    private Node tail;
    private int size;

    /** Creates a node and attaches it at the end. */
    public void addLast(T item) {
        Node node = new Node(item);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    /** Traverses the list to reach the given position. */
    public T get(int index) {
        checkIndex(index);
        Node cur = head;
        for (int i = 0; i < index; i++) cur = cur.next;
        return cur.data;
    }

    /** Deletes the node at the given position and returns its data. */
    public T removeAt(int index) {
        checkIndex(index);
        T removed;
        if (index == 0) {
            removed = head.data;
            head = head.next;
            if (head == null) tail = null;
        } else {
            Node prev = head;
            for (int i = 0; i < index - 1; i++) prev = prev.next;
            Node target = prev.next;
            removed = target.data;
            prev.next = target.next;
            if (target == tail) tail = prev;
        }
        size--;
        return removed;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Invalid record position.");
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node cur = head;
            public boolean hasNext() { return cur != null; }
            public T next() {
                T d = cur.data;
                cur = cur.next;
                return d;
            }
        };
    }
}