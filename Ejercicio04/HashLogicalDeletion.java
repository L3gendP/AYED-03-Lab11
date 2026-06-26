public class HashLogicalDeletion {

    static final int TAMANO = 7;

    enum Estado { EMPTY, OCCUPIED, DELETED }

    static class Entry {
        int clave;
        Estado estado;
        Entry() {
            this.clave = -1;
            this.estado = Estado.EMPTY;
        }
    }

    static Entry[] tabla;

    public static void main(String[] args) {
        tabla = new Entry[TAMANO];
        for (int i = 0; i < TAMANO; i++) {
            tabla[i] = new Entry();
        }

        System.out.println("=== INSERCIONES INICIALES: 5, 12, 19, 26 ===");
        insertar(5);
        insertar(12);
        insertar(19);
        insertar(26);
        mostrarTabla();

        System.out.println("\n=== 1) ELIMINACION LOGICA DE LA CLAVE 12 ===");
        eliminarLogico(12);
        mostrarTabla();

        System.out.println("\n=== 2) BUSQUEDA DE LA CLAVE 19 (despues de eliminar 12) ===");
        buscar(19);

        System.out.println("\n=== 3) REINSERCION DE LA CLAVE 33 ===");
        insertar(33);
        mostrarTabla();
    }

    static int h(int x) {
        return x % TAMANO;
    }

    static void insertar(int clave) {
        int indiceOriginal = h(clave);
        int i = 0;
        int indice = indiceOriginal;
        int primeraDeleted = -1; // para reutilizar celdas DELETED

        while (tabla[indice].estado == Estado.OCCUPIED) {
            System.out.println("  Probando indice " + indice + " -> OCCUPIED (clave " +
                    tabla[indice].clave + "), sigo sondeando...");
            i++;
            indice = (indiceOriginal + i) % TAMANO;
            if (i > TAMANO) {
                System.out.println("Tabla llena, no se pudo insertar " + clave);
                return;
            }
        }
        // si la celda donde paramos esta DELETED o EMPTY, insertamos ahi
        if (tabla[indice].estado == Estado.DELETED) {
            System.out.println("  Celda " + indice + " estaba DELETED -> se reutiliza para insertar " + clave);
        }
        tabla[indice].clave = clave;
        tabla[indice].estado = Estado.OCCUPIED;
        System.out.println("Clave " + clave + " (h=" + indiceOriginal + ") insertada en indice " + indice);
    }

    static void eliminarLogico(int clave) {
        int indiceOriginal = h(clave);
        int i = 0;
        int indice = indiceOriginal;

        while (tabla[indice].estado != Estado.EMPTY) {
            if (tabla[indice].estado == Estado.OCCUPIED && tabla[indice].clave == clave) {
                tabla[indice].estado = Estado.DELETED;
                tabla[indice].clave = -1;
                System.out.println("Clave " + clave + " eliminada logicamente del indice " + indice +
                        " -> celda marcada como DELETED");
                return;
            }
            i++;
            indice = (indiceOriginal + i) % TAMANO;
            if (i > TAMANO) break;
        }
        System.out.println("Clave " + clave + " no encontrada, no se elimino nada.");
    }

    static void buscar(int clave) {
        int indiceOriginal = h(clave);
        int i = 0;
        int indice = indiceOriginal;

        while (tabla[indice].estado != Estado.EMPTY) {
            System.out.println("  Revisando indice " + indice + " -> estado " + tabla[indice].estado +
                    (tabla[indice].estado == Estado.OCCUPIED ? " (clave " + tabla[indice].clave + ")" : ""));
            if (tabla[indice].estado == Estado.OCCUPIED && tabla[indice].clave == clave) {
                System.out.println("Clave " + clave + " ENCONTRADA en indice " + indice);
                return;
            }
            i++;
            indice = (indiceOriginal + i) % TAMANO;
            if (i > TAMANO) break;
        }
        System.out.println("Clave " + clave + " NO encontrada (se detuvo la busqueda en una celda EMPTY).");
    }

    static void mostrarTabla() {
        System.out.println("Estado de la tabla:");
        for (int i = 0; i < TAMANO; i++) {
            String contenido;
            if (tabla[i].estado == Estado.OCCUPIED) {
                contenido = "OCCUPIED(" + tabla[i].clave + ")";
            } else {
                contenido = tabla[i].estado.toString();
            }
            System.out.println("  Indice " + i + ": " + contenido);
        }
    }
}
