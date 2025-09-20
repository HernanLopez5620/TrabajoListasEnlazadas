package nodos;

import java.util.Scanner;
import java.util.InputMismatchException;

public class NODOS {

    public static void main(String[] args) {
       
        Listasimple lista = new Listasimple();
        Scanner leer = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("    Menu de opciones ");
            System.out.println("1) Agregar nodo");
            System.out.println("2) Eliminar nodo");
            System.out.println("3) Mostrar lista");
            System.out.println("4) Salir");
            System.out.print("Escoga una opcion: ");

            try {
                opcion = leer.nextInt();
                switch (opcion) {
                    case 1:
                        opcionAgregar(lista, leer);
                        break;
                    case 2:
                        opcionEliminar(lista, leer);
                        break;
                    case 3:
                        lista.mostrarLista();
                        break;
                    case 4:
                        System.out.println("...");
                        break;
                    default:
                        System.out.println("Opcion no valida. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Debe ingresar un número entero.");
                leer.nextLine(); 
            }
        } while (opcion != 4);

        leer.close();
        System.out.println("Fin del programa.");
    }

    private static void opcionAgregar(Listasimple lista, Scanner leer) {
        System.out.println("    Agregar nodo  ");
        System.out.println("1) Al inicio");
        System.out.println("2) Al final");
        System.out.println("3) En posicion especifica");
        System.out.print("Escoga una opcion: ");
        try {
            int op = leer.nextInt();
            switch (op) {
                case 1:
                    System.out.print("Ingrese el valor de la cabeza: ");
                    int Valor_Cabeza = leer.nextInt();
                    lista.insertarCabeza(Valor_Cabeza);
                    System.out.println("Nodo insertado al inicio.");
                    break;
                case 2:
                    System.out.print("Ingrese el valor de la posicion final: ");
                    int Valor_Final = leer.nextInt();
                    lista.insertarFinal(Valor_Final);
                    System.out.println("Nodo insertado al final.");
                    break;
                case 3:
                    System.out.print("Ingrese el valor: ");
                    int Valor_Posicion = leer.nextInt();
                    System.out.print("Ingresar en la posicion: ");
                    int Posicion = leer.nextInt();
                    boolean ok = lista.insertarEnPosicion(Valor_Posicion, Posicion);
                    if (ok) {
                        System.out.println("Nodo insertado en la posición " + Posicion + ".");
                    } else {
                        System.out.println("Posicion invalida. Rango valido desde 1 a " + (lista.tamaño() + 1));
                    }
                    break;
                default:
                    System.out.println("Opcion invalida en insertar.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida solo se pueden ingresar números enteros.");
            leer.nextLine();
        }
    }

    private static void opcionEliminar(Listasimple lista, Scanner leer) {
        System.out.println("  Eliminar nodo  ");
        System.out.println("1) Eliminar inicio");
        System.out.println("2) Eliminar final");
        System.out.println("3) Eliminar en posicion especifica");
        System.out.print("Escoga una opcion: ");
        try {
            int op2 = leer.nextInt();
            boolean res;
            switch (op2) {
                case 1:
                    res = lista.eliminarCabeza();
                    if (res){ 
                        System.out.println("Nodo del inicio eliminado");
                    }else{
                        System.out.println("No se puede eliminar: la lista está vacía.");
                    }
                    break;
                case 2:
                    res = lista.eliminarFinal();
                    if (res){
                        System.out.println("Nodo final eliminado.");
                    }else{
                     System.out.println("No se puede eliminar: la lista está vacía.");
                    } 
                break;
                case 3:
                    System.out.print("Ingrese la posición a eliminar (1-based): ");
                    int Posicion_Borrar = leer.nextInt();
                    res = lista.eliminarEnPosicion(Posicion_Borrar);
                    if (res){
                        System.out.println("Nodo en posición " + Posicion_Borrar + " eliminado.");
                    
                    }else{
                        System.out.println("Posición inválida. Rango válido: 1 a " + lista.tamaño());
                    }
                    break;
                default:
                    System.out.println("Opción inválida en eliminar.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Debe ingresar números enteros.");
            leer.nextLine();
        }
    }
    
}
