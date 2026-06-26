package Actividad3;

@SuppressWarnings("unchecked")
public class HashO<T> {

    private LinkedList<Register<T>>[] table;
    private int size;

    public HashO(int size) {

        this.size = size;

        table = (LinkedList<Register<T>>[]) new LinkedList[size];

        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(int key) {
        return key % size;
    }

    public void insert(Register<T> reg) {

        int index = hash(reg.getKey());

        table[index].add(reg);
    }

    public Register<T> search(int key) {

        int index = hash(key);

        Node<Register<T>> current = table[index].getHead();

        while (current != null) {

            if (current.data.getKey() == key) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    public boolean delete(int key) {

        int index = hash(key);

        Node<Register<T>> current = table[index].getHead();
        Node<Register<T>> previous = null;

        while (current != null) {

            if (current.data.getKey() == key) {

                if (previous == null) {
                    table[index] = removeFirst(table[index]);
                } else {
                    previous.next = current.next;
                }

                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    private LinkedList<Register<T>> removeFirst(
            LinkedList<Register<T>> list) {

        LinkedList<Register<T>> newList = new LinkedList<>();

        Node<Register<T>> current = list.getHead();

        if (current != null) {
            current = current.next;
        }

        while (current != null) {
            newList.add(current.data);
            current = current.next;
        }

        return newList;
    }

    public void showTable() {

        System.out.println("\n----- HASH ABIERTO -----");

        for (int i = 0; i < size; i++) {

            System.out.print("[" + i + "] ");

            if (table[i].isEmpty()) {
                System.out.println("null");
            } else {
                table[i].display();
            }
        }
    }
}