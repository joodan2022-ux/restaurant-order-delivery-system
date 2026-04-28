public class LLQueue<E> {
    private Node<E> front;
    private Node<E> rear;
    private int size;

    public LLQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void enqueue(E item) {
        Node<E> newNode = new Node<>(item);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }

        size++;
    }

    public E dequeue() {
        if (isEmpty()) {
            return null;
        }

        E item = front.getElement();
        front = front.getNext();
        size--;

        if (isEmpty()) {
            rear = null;
        }

        return item;
    }

    public void addOrder(E order) {
        enqueue(order);
    }

    public E prepareOrder() {
        return dequeue();
    }

    public void displayOrders() {
        if (isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }

        Node<E> current = front;

        while (current != null) {
            System.out.println(current.getElement());
            current = current.getNext();
        }
    }

    public void trackDelivery() {
        if (isEmpty()) {
            System.out.println("No deliveries in queue.");
            return;
        }

        Node<E> current = front;

        while (current != null) {
            System.out.println(current.getElement());
            current = current.getNext();
        }
    }

    public double getTotalOrdersAmount() {
        double total = 0.0;
        Node<E> current = front;

        while (current != null) {
            if (current.getElement() instanceof Order) {
                Order order = (Order) current.getElement();
                total += order.getTotalPrice();
            }

            current = current.getNext();
        }

        return total;
    }
}
