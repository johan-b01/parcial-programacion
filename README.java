import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TareasApp {

    // --- MODELO ---
    static class TareaModel {
        private List<String> tareas;

        public TareaModel() {
            tareas = new ArrayList<>();
        }

        public void agregarTarea(String tarea) {
            tareas.add(tarea);
        }

        public void eliminarTarea(int indice) {
            if (indice >= 0 && indice < tareas.size()) {
                tareas.remove(indice);
            } else {
                System.out.println("Índice inválido.");
            }
        }

        public List<String> obtenerTareas() {
            return tareas;
        }
    }

    // --- VISTA ---
    static class TareaView {
        private Scanner scanner = new Scanner(System.in);

        public void mostrarTareas(List<String> tareas) {
            System.out.println("\nLista de Tareas:");
            if (tareas.isEmpty()) {
                System.out.println(" (Sin tareas)");
            } else {
                for (int i = 0; i < tareas.size(); i++) {
                    System.out.println((i + 1) + ". " + tareas.get(i));
                }
            }
        }

        public String pedirTarea() {
            System.out.print("Escribe una nueva tarea: ");
            scanner.nextLine(); // limpiar buffer
            return scanner.nextLine();
        }

        public int pedirIndiceEliminar() {
            System.out.print("Escribe el número de la tarea a eliminar: ");
            int indice = scanner.nextInt();
            return indice - 1;
        }

        public String mostrarMenu() {
            System.out.println("\n--- Menú de Tareas ---");
            System.out.println("1. Mostrar tareas");
            System.out.println("2. Agregar tarea");
            System.out.println("3. Eliminar tarea por índice");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");
            return scanner.next();
        }
    }

    // --- CONTROLADOR ---
    static class TareaController {
        private TareaModel modelo;
        private TareaView vista;

        public TareaController(TareaModel modelo, TareaView vista) {
            this.modelo = modelo;
            this.vista = vista;
        }

        public void ejecutar() {
            while (true) {
                String opcion = vista.mostrarMenu();

                switch (opcion) {
                    case "1":
                        vista.mostrarTareas(modelo.obtenerTareas());
                        break;

                    case "2":
                        String nueva = vista.pedirTarea();
                        modelo.agregarTarea(nueva);
                        break;

                    case "3":
                        vista.mostrarTareas(modelo.obtenerTareas());
                        int idx = vista.pedirIndiceEliminar();
                        modelo.eliminarTarea(idx);
                        break;

                    case "4":
                        System.out.println("Saliendo del programa...");
                        return;

                    default:
                        System.out.println("Opción no válida. Por favor, intenta de nuevo.");
                        break;
                }
            }
        }
    }

    // --- MAIN ---
    public static void main(String[] args) {
        TareaModel modelo = new TareaModel();
        TareaView vista = new TareaView();
        TareaController controlador = new TareaController(modelo, vista);

        controlador.ejecutar();
    }
}
