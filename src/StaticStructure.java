public class StaticStructure <T> {
    protected T[] elements;
    protected int size;

    public StaticStructure(int capacity) {
        elements = (T[]) new Object[capacity];
    }

    public StaticStructure() {
        this(10);
    }

    protected boolean add(T element) {
        this.raiseCapacity();
        if (this.size < elements.length) {
            this.elements[this.size] = element;
            this.size++;
            return true;
        }
        return false;
    }

    protected boolean add(int position, T element) {
        if (!(position >= 0 && position < size)) {
            throw new IllegalArgumentException("invalid position");
        }
        this.raiseCapacity();
        for (int i = size - 1; i >= position; i--) {
            elements[i + 1] = elements[i];
        }
        elements[position] = element;
        size++;
        return true;
    }

    protected void raiseCapacity() {
        if (this.size == this.elements.length) {
            T[] newElements = (T[]) new Object[this.elements.length * 2];
            for (int i = 0; i < elements.length; i++) {
                newElements[i] = this.elements[i];
            }
            this.elements = newElements;
        }
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty(){
        return this.size ==0;
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("[");
        for (int i = 0; i < this.size - 1; i++) {
            s.append(this.elements[i]);
            s.append(",");
        }
        if (this.size > 0) {
            s.append(this.elements[this.size - 1]);
        }
        s.append("]");

        return s.toString();
    }
}

