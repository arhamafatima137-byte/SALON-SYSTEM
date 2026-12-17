import java.util.Arrays;

/** Custom Stack (LIFO) built on a resizable array. Used for the Undo feature. */
public class CustomStack<T> {
    private Object[] data = new Object[10];
    private int top = -1;

    public void push(T item) {
        if (top == data.length - 1) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[++top] = item;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new IllegalStateException("Nothing to undo.");
        T item = (T) data[top];
        data[top--] = null;
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new IllegalStateException("Stack is empty.");
        return (T) data[top];
    }

    public boolean isEmpty() { return top == -1; }
    public int size() { return top + 1; }
}