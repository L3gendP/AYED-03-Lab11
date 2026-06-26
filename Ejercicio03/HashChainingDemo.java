import java.util.LinkedList;

public class HashChainingDemo {

    static final int TAMANO = 7;

    static class Par {
        int clave;
        String nombre;
        Par(int clave, String nombre) {
            this.clave = clave;
            this.nombre = nombre;
        }
        public String toString() {
            return "(" + clave + ", \"" + nombre + "\")";
        }
    }

    static LinkedList<Par>[] tabla;

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        tabla = new LinkedList[TAMANO];
        for (int i = 0; i < TAMANO; i++) {
            tabla[i] = new LinkedList<>();
        }

        System.out.println("=== INSERCIONES ===");
        insertar(10, "Juan");
        insertar(17, "Ana");
        insertar(24, "Luis");
        insertar(31, "Rosa");
        insertar(5, "Pedro");
        insertar(12, "Carla");

        System.out.println("\n=== ESTADO FINAL DE LA TABLA ===");
        mostrarTabla();

        System.out.println("\n=== BUSQUEDA: clave 24 ===");
        buscar(24);

        System.out.println("\n=== ELIMINACION: clave 17 ===");
        eliminar(17);

        System.out.println("\n=== ESTADO DE LA TABLA TRAS ELIMINAR 17 ===");
        mostrarTabla();
    }

    static int h(int k) {
        return k % TAMANO;
    }

    static void insertar(int clave, String nombre) {
        int indice = h(clave);
        if (!tabla[indice].isEmpty()) {
            System.out.println("Colision en indice " + indice + " al insertar " + clave +
                    " (ya hay " + tabla[indice].size() + " elemento(s) en esa lista)");
        }
        tabla[indice].add(new Par(clave, nombre));
        System.out.println("Insertado " + clave + " (\"" + nombre + "\") en indice " + indice +
                " -> lista: " + tabla[indice]);
    }

    static void buscar(int clave) {
        int indice = h(clave);
        LinkedList<Par> lista = tabla[indice];
        int posicionNodo = -1;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).clave == clave) {
                posicionNodo = i;
                break;
            }
        }
        if (posicionNodo == -1) {
            System.out.println("Clave " + clave + " no encontrada.");
        } else {
            System.out.println("Clave " + clave + " encontrada en indice de tabla " + indice +
                    ", nodo numero " + (posicionNodo + 1) + " de la lista (posicion " + posicionNodo +
                    " contando desde 0).");
            System.out.println("Nombre asociado: \"" + lista.get(posicionNodo).nombre + "\"");
        }
    }

    static void eliminar(int clave) {
        int indice = h(clave);
        LinkedList<Par> lista = tabla[indice];
        boolean eliminado = lista.removeIf(p -> p.clave == clave);
        if (eliminado) {
            System.out.println("Clave " + clave + " eliminada del indice " + indice);
        } else {
            System.out.println("Clave " + clave + " no encontrada, no se elimino nada.");
        }
        System.out.println("Lista resultante en indice " + indice + ": " + lista +
                " (quedan " + lista.size() + " nodo(s))");
    }

    static void mostrarTabla() {
        for (int i = 0; i < TAMANO; i++) {
            String contenido = tabla[i].isEmpty() ? "vacia" : tabla[i].toString();
            System.out.println("Indice " + i + ": " + contenido);
        }
    }
}
