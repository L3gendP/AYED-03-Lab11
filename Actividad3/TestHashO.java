package Actividad3;

public class TestHashO {

    public static void main(String[] args) {

        HashO<String> hash = new HashO<>(7);

        hash.insert(new Register<>(34, "Juan"));
        hash.insert(new Register<>(3, "Ana"));
        hash.insert(new Register<>(7, "Luis"));
        hash.insert(new Register<>(30, "Pedro"));
        hash.insert(new Register<>(11, "Maria"));
        hash.insert(new Register<>(8, "Carlos"));
        hash.insert(new Register<>(7, "Lucia"));
        hash.insert(new Register<>(23, "Sofia"));
        hash.insert(new Register<>(41, "Miguel"));
        hash.insert(new Register<>(16, "Elena"));
        hash.insert(new Register<>(34, "Jose"));

        System.out.println("TABLA HASH");
        hash.showTable();

        System.out.println("\nBuscando clave 23:");

        Register<String> encontrado = hash.search(23);

        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado);
        } else {
            System.out.println("No encontrado");
        }

        System.out.println("\nEliminando clave 30");
        hash.delete(30);

        System.out.println("\nTABLA DESPUÉS DE ELIMINAR");
        hash.showTable();
    }
}
