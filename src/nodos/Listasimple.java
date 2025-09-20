package nodos;



public class Listasimple {
    private Nodo cabeza;

    public Listasimple() {
        cabeza = null;
    }

    
    public int tamaño() {
        int contador = 0;
        Nodo p = cabeza;
        while (p != null) {
            contador++;
            p = p.siguiente;
        }
        return contador;
    }

    public void mostrarLista() {
        if (cabeza == null) {
            System.out.println("La lista está vacía");
            return;
        }
        Nodo p = cabeza;
        while (p != null) {
            System.out.print(p.contenido + " -> ");
            p = p.siguiente;
        }
        System.out.println("null");
    }

    
    public void insertarCabeza(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    
    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }
        Nodo p = cabeza;
        while (p.siguiente != null) {
            p = p.siguiente;
        }
        p.siguiente = nuevo;
    }

    public boolean insertarEnPosicion(int dato, int posicion) {
        int n = tamaño();
        if (posicion < 1 || posicion > n + 1) {
            return false; 
        }
        if (posicion == 1) {
            insertarCabeza(dato);
            return true;
        }
        Nodo nuevo = new Nodo(dato);
        Nodo p = cabeza;
        for (int i = 1; i < posicion - 1; i++) {
            p = p.siguiente;
        }
        nuevo.siguiente = p.siguiente;
        p.siguiente = nuevo;
        return true;
    }

    
    public boolean eliminarCabeza() {
        if (cabeza == null) return false;
        cabeza = cabeza.siguiente;
        return true;
    }

    public boolean eliminarFinal() {
        if (cabeza == null) return false;
        if (cabeza.siguiente == null) { // un solo nodo
            cabeza = null;
            return true;
        }
        Nodo p = cabeza;
        while (p.siguiente.siguiente != null) {
            p = p.siguiente;
        }
        p.siguiente = null;
        return true;
    }
    
    public boolean eliminarEnPosicion(int posicion) {
        int n = tamaño();
        if (posicion < 1 || posicion > n) {
            return false;
        }
        if (posicion == 1) {
            return eliminarCabeza();
        }
        Nodo p = cabeza;
        for (int i = 1; i < posicion - 1; i++) {
            p = p.siguiente;
        }
        p.siguiente = p.siguiente.siguiente;
        return true;
    }
}

