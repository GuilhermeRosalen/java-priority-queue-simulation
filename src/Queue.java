public class Queue <T> extends StaticStructure<T> {

    public Queue(int capacity) {
        super(capacity);
    }

    public Queue() {
        super();
    }

    public void enqueue(T element) {
        super.add(element);
    }

    public T dequeue() {
        if (this.isEmpty()) {
            return null;
        }
        T elemDequeued = this.elements[0];
        for (int i = 0; i < this.size-1; i++) {
            this.elements[i] = this.elements[i + 1];
        }
        size--;
        return elemDequeued;
    }

    public T peek(){
        if (this.isEmpty()) {
            return null;
        }
        return this.elements[0];
    }

}
