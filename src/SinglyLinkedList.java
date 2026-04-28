public class SinglyLinkedList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public SinglyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addLast(E item) {
        Node<E> newNode = new Node<>(item);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }

        size++;
    }

    public void addMenuItem(E item) {
        addLast(item);
    }

    public void displayMenu() {
        if (isEmpty()) {
            System.out.println("Menu is empty.");
            return;
        }

        Node<E> current = head;

        while (current != null) {
            System.out.println(current.getElement());
            current = current.getNext();
        }
    }

    public MenuItem searchItem(String name) {
        Node<E> current = head;

        while (current != null) {
            if (current.getElement() instanceof MenuItem) {
                MenuItem item = (MenuItem) current.getElement();

                if (item.getName().equalsIgnoreCase(name)) {
                    return item;
                }
            }

            current = current.getNext();
        }

        return null;
    }

    public boolean removeItem(String name) {
        Node<E> current = head;
        Node<E> previous = null;

        while (current != null) {
            if (current.getElement() instanceof MenuItem) {
                MenuItem item = (MenuItem) current.getElement();

                if (item.getName().equalsIgnoreCase(name)) {
                    if (previous == null) {
                        head = current.getNext();
                    } else {
                        previous.setNext(current.getNext());
                    }

                    if (current == tail) {
                        tail = previous;
                    }

                    size--;
                    return true;
                }
            }

            previous = current;
            current = current.getNext();
        }

        return false;
    }

    public double getAveragePrice() {
        if (isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        int count = 0;

        Node<E> current = head;

        while (current != null) {
            if (current.getElement() instanceof MenuItem) {
                MenuItem item = (MenuItem) current.getElement();
                sum += item.getPrice();
                count++;
            }

            current = current.getNext();
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }

    public MenuItem getCheapestItem() {
        MenuItem cheapest = null;
        Node<E> current = head;

        while (current != null) {
            if (current.getElement() instanceof MenuItem) {
                MenuItem item = (MenuItem) current.getElement();

                if (cheapest == null || item.getPrice() < cheapest.getPrice()) {
                    cheapest = item;
                }
            }

            current = current.getNext();
        }

        return cheapest;
    }
}
