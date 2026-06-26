package Actividad2;

public class TestHash {

    public static void main(String[] args) {

        HashC<String> hash = new HashC<>(13);

        hash.insert(new Register<>(34, "Juan"));
        hash.insert(new Register<>(3, "Ana"));
        hash.insert(new Register<>(7, "Luis"));
        hash.insert(new Register<>(30, "Pedro"));
        hash.insert(new Register<>(11, "María"));
        hash.insert(new Register<>(8, "Carlos"));
        hash.insert(new Register<>(7, "Lucía"));
        hash.insert(new Register<>(23, "Sofía"));
        hash.insert(new Register<>(41, "Miguel"));
        hash.insert(new Register<>(16, "Elena"));
        hash.insert(new Register<>(34, "José"));

        System.out.println("TABLA INICIAL");
        hash.showTable();

        System.out.println("\nEliminando clave 30...");
        hash.delete(30);

        System.out.println("\nTABLA DESPUÉS DE ELIMINAR");
        hash.showTable();

        System.out.println("\nBuscando clave 23...");

        Register<String> encontrado = hash.search(23);

        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado);
        } else {
            System.out.println("No encontrado");
        }
    }
}
