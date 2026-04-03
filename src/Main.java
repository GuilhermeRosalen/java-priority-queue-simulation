public class Main {
    public static void main(String[] args) {
        Queue<String> regular = new Queue<>();
        Queue<String> priority = new Queue<>();

        final int MAX_PRIORITY = 3;

        regular.enqueue("Customer 1");
        regular.enqueue("Customer 2");
        regular.enqueue("Customer 3");
        regular.enqueue("Customer 4");
        priority.enqueue("Customer 1P");
        priority.enqueue("Customer 2P");
        priority.enqueue("Customer 3P");
        priority.enqueue("Customer 4P");
        priority.enqueue("Customer 5P");

        while (!regular.isEmpty() || !priority.isEmpty()) {
            int cont = 0;

            while (!priority.isEmpty() && cont < MAX_PRIORITY) {
                callCustomer(priority);
                cont++;
            }
            if (!regular.isEmpty()) {
                callCustomer(regular);
            }
            if (priority.isEmpty()) {
                while (!regular.isEmpty()) {
                    callCustomer(regular);
                }
            }
        }
    }

    public static void callCustomer(Queue<String> queue) {
        String calledCustomer = queue.dequeue();
        System.out.println(calledCustomer + " was called.");
    }
}

