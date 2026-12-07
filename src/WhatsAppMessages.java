import java.util.LinkedList;
import java.util.Queue;

public class WhatsAppMessages {
    public static void main(String[] args) {
        Queue<String> messages = new LinkedList<>();

        messages.offer("Salaam!");
        messages.offer("Are you coming to class?");
        messages.offer("The lab starts at 10.");

        System.out.println("Messages waiting: " + messages.size());

        String msg;
        while ((msg = messages.poll()) != null) {
            System.out.println("Delivered: " + msg);
        }

        System.out.println("Is the queue empty? " + messages.isEmpty());
    }
}