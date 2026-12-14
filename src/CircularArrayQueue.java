
public class CircularArrayQueue<T> {

    private T[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public CircularArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        this.capacity = capacity;
        queue = (T[]) new Object[capacity];

        front = 0;
        rear = -1;
        size = 0;
    }

    // Add element
    public void enqueue(T value) {
        if (size == capacity) {
            throw new IllegalStateException("Queue is full");
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;
    }

    // Remove element
    public T dequeue() {
        if (size == 0) {
            throw new IllegalStateException("Queue is empty");
        }

        T removed = queue[front];
        queue[front] = null;

        front = (front + 1) % capacity;
        size--;

        return removed;
    }

    // Display queue
    public void printQueue() {
        System.out.print("Queue: ");

        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % capacity] + " ");
        }

        System.out.println();
    }

    // Get size
    public int size() {
        return size;
    }
}
