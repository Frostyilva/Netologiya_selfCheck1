import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        List<String> firstClients = List.of("Anya", "Sveta", "Olya", "Alexandra", "Ruslana", "Olesya", "Vika");
        Queue<String> clientsQ = new LinkedList<>(firstClients);

        while (!clientsQ.isEmpty()) {
            System.out.println(clientsQ.peek() + " made a new nails");
            if (Math.random() < 0.5) {
                clientsQ.add("a friend of " + clientsQ.peek());
                System.out.println(clientsQ.peek() + " brought her friend");
            }
            clientsQ.poll();
        }
    }
}