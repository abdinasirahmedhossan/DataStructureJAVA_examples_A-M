
public class Example2 {

    public static void main(String[] args) {

        CircularArrayQueue<String> q =
                new CircularArrayQueue<>(3);

        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");

        q.printQueue();

        System.out.println("Removed: " + q.dequeue());

        q.enqueue("D");

        q.printQueue();

        System.out.println("Size: " + q.size());
    }
}
