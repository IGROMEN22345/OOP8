public class MyLinkedList {
    private Node head;
    private int size;
    private final int capacity;

    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    public MyLinkedList(int capacity) {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Ємність не може бути меншою або рівною 0!");
        }
        this.capacity = capacity;
        this.size = 0;
    }

    public int getSize() { return size; }
    public int getCapacity() { return capacity; }

    private void checkValue(int value) throws InvalidDataValueException {
        if (value < 0) {
            throw new InvalidDataValueException("Значення не може бути від'ємним: " + value);
        }
    }

    private void checkOverflow() throws ListOverflowException {
        if (size >= capacity) {
            throw new ListOverflowException("Список переповнено! Максимум: " + capacity);
        }
    }

    public void addFirst(int val) throws InvalidDataValueException, ListOverflowException {
        checkValue(val);
        checkOverflow();
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
        size++;
    }

    public void addLast(int val) throws InvalidDataValueException, ListOverflowException {
        checkValue(val);
        checkOverflow();
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
        } else {
            Node curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
        }
        size++;
    }

    public void add(int index, int val) throws InvalidDataValueException, ListOverflowException {
        if (index < 0 || index > size) throw new ListIndexOutOfBoundsException("Некоректний індекс: " + index);
        checkValue(val);
        checkOverflow();

        if (index == 0) {
            addFirst(val);
            return;
        }

        Node curr = head;
        for (int i = 0; i < index - 1; i++) {
            curr = curr.next;
        }
        Node newNode = new Node(val);
        newNode.next = curr.next;
        curr.next = newNode;
        size++;
    }

    public int get(int index) {
        if (size == 0) throw new EmptyListException("Список порожній!");
        if (index < 0 || index >= size) throw new ListIndexOutOfBoundsException("Індекс поза межами: " + index);

        Node curr = head;
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }
        return curr.data;
    }

    public void remove(int index) {
        if (size == 0) throw new EmptyListException("Нічого видаляти, список порожній!");
        if (index < 0 || index >= size) throw new ListIndexOutOfBoundsException("Індекс поза межами: " + index);

        if (index == 0) {
            head = head.next;
        } else {
            Node curr = head;
            for (int i = 0; i < index - 1; i++) {
                curr = curr.next;
            }
            curr.next = curr.next.next;
        }
        size--;
    }

    public void clear() {
        head = null;
        size = 0;
    }
}