
import java.util.Arrays;
import java.util.EmptyStackException;

public class ArrayStack<T> {
    private static final int DEFAULT = 2;
    private int top;
    private T[] user; // Bedel stack -> user

    // No-Arg Constructor
    ArrayStack() {
        this(DEFAULT);
    }

    // Constructor leh cabbir
    ArrayStack(int initialSize) {
        top = 0;
        user = (T[]) (new Object[initialSize]);
    }

    // size method
    public int size() {
        return top;
    }

    // push method
    public void push(T element) {
        if (size() == user.length)
            Expand();
        user[top] = element;
        top++;
    }

    // pop method
    public T pop() {
        if (isEmpty())
            throw new EmptyStackException();
        else {
            T result = user[--top];
            user[top] = null;
            return result;
        }
    }

    // peek method
    public T peek() {
        if (isEmpty())
            throw new EmptyStackException();
        else
            return user[top - 1];
    }

    // isEmpty method
    public boolean isEmpty() {
        return top == 0;
    }

    // expand method
    public void Expand() {
        user = Arrays.copyOf(user, user.length * 2);
    }

    // display method
    public void display() {
        if (isEmpty())
            throw new EmptyStackException();
        else
            System.out.println("Elements of an array: ");
        for (int i = 0; i < top; i++)
            System.out.println(user[i] + " ");
        System.out.println();

}


    }


