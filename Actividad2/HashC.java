package Actividad2;

public class HashC<T> {

    private static final int EMPTY = 0;
    private static final int OCCUPIED = 1;
    private static final int DELETED = 2;

    private Register<T>[] table;
    private int[] status;
    private int size;

    @SuppressWarnings("unchecked")
    public HashC(int size) {
        this.size = size;
        table = (Register<T>[]) new Register[size];
        status = new int[size];

        for (int i = 0; i < size; i++) {
            status[i] = EMPTY;
        }
    }

    private int hash(int key) {
        return key % size;
    }

    public boolean insert(Register<T> reg) {

        int index = hash(reg.getKey());

        for (int i = 0; i < size; i++) {

            int pos = (index + i) % size;

            if (status[pos] == EMPTY || status[pos] == DELETED) {
                table[pos] = reg;
                status[pos] = OCCUPIED;
                return true;
            }
        }

        return false; // tabla llena
    }

    public Register<T> search(int key) {

        int index = hash(key);

        for (int i = 0; i < size; i++) {

            int pos = (index + i) % size;

            if (status[pos] == EMPTY) {
                return null;
            }

            if (status[pos] == OCCUPIED &&
                table[pos].getKey() == key) {
                return table[pos];
            }
        }

        return null;
    }

    public boolean delete(int key) {

        int index = hash(key);

        for (int i = 0; i < size; i++) {

            int pos = (index + i) % size;

            if (status[pos] == EMPTY) {
                return false;
            }

            if (status[pos] == OCCUPIED &&
                table[pos].getKey() == key) {

                status[pos] = DELETED;
                return true;
            }
        }

        return false;
    }

    public void showTable() {

        System.out.println("\n----- TABLA HASH -----");

        for (int i = 0; i < size; i++) {

            System.out.print("[" + i + "] ");

            switch (status[i]) {

                case EMPTY:
                    System.out.println("EMPTY");
                    break;

                case DELETED:
                    System.out.println("DELETED");
                    break;

                case OCCUPIED:
                    System.out.println(table[i]);
                    break;
            }
        }
    }
}