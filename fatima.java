public class AraayStack<T> {
    public int top;
    public Object[] stack; 
    private static final int DEFAULT = 2;

    public AraayStack() {
        this(DEFAULT);
    }

    public AraayStack(int initialSize) {
        top = 0;
        stack = new Object[initialSize];
    }

    public void add(T item) {
        if (top == stack.length) {
            stack = java.util.Arrays.copyOf(stack, stack.length * 2);
        }
        stack[top++] = item;
    }
    @SuppressWarnings("unchecked")
    public T out() {
        if (top == 0) return null;
        T item = (T) stack[--top];
        stack[top] = null;
        return item;

}
}
