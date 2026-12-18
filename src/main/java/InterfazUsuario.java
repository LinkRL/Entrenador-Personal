import java.io.IOException;
import java.util.Scanner;
/**
 * Interfaz de usuario por consola. Coordina el catálogo de rutinas y el planificador semanal, y gestiona
 * las opciones del menú: agregar, consultar, editar y eliminar rutinas, planificar entrenamientos y
 * guardar o cargar ficheros.
 */
public class InterfazUsuario {
    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    private int maxEjercicios;
    private int maxEstiramientos;
    private static final int EJERCICIO =0, ESTIRAMIENTO=1, OPCION_SALIR=7;
    /**
     * Crea la interfaz con un catálogo vacío y un planificador sin rutinas
     * @param maxEjercicios número máximo de ejercicios por rutina
     * @param maxEstiramientos número máximo de estiramientos por rutina
     * @param maxRutinasEnCatalogo número máximo de rutinas en el catálogo
     */
    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        planificador = new PlanificadorSemanal();
        catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
    }
    /**
     * Crea la interfaz y carga las rutinas de un fichero al arrancar, mostrando el mismo mensaje de éxito o de
     * error que la opción 5 del menú. Si la carga falla, se empieza con el catálogo vacío
     * @param maxEjercicios número máximo de ejercicios por rutina
     * @param maxEstiramientos número máximo de estiramientos por rutina
     * @param maxRutinasEnCatalogo número máximo de rutinas en el catálogo
     * @param archivoRutinas ruta del fichero con las rutinas iniciales
     */
    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo, String archivoRutinas) {
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        planificador = new PlanificadorSemanal();
        catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        try {
            catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde "+ archivoRutinas);
        }catch(IOException ex0){
            System.out.println("Error al cargar el archivo.");
        }
    }
    /**
     * Muestra el menú principal en bucle, leyendo de la entrada estándar, hasta que el usuario elige salir
     */
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
        scanner.close();
        //Aunque scanner.close() cierra System.in y eso está prohibido, se deja así porque es como venía por defecto en el repositorio original
    }
    /** Muestra el menú principal y lanza la opción elegida hasta que se selecciona salir */
    private void menuPrincipal(Scanner scanner) {
        int n;
        do{
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Agregar Rutina");
            System.out.println("2. Consultar/Editar Rutina");
            System.out.println("3. Planificar Entrenamientos");
            System.out.println("4. Guardar Rutinas");
            System.out.println("5. Cargar Rutinas");
            System.out.println("6. Guardar Plan Semanal");
            System.out.println("7. Salir\n");
            n = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, OPCION_SALIR);
            switch (n) {
                case 1:
                    agregarRutina(scanner);
                    break;
                case 2:
                    consultarRutina(scanner);
                    break;
                case 3:
                    planificarEntrenamientos(scanner);
                    break;
                case 4:
                    guardarRutinas(scanner);
                    break;
                case 5:
                    cargarRutinas(scanner);
                    break;
                case 6:
                    guardarPlanSemanal(scanner);
                    break;
            }
        }while(n!=OPCION_SALIR);
    }
    /** Pide los datos de una rutina nueva y la añade al catálogo */
    private void agregarRutina(Scanner scanner) {
        String nombre;
        System.out.print("Nombre de la rutina: ");
        nombre = scanner.nextLine();
        Rutina nuevaRutina = new Rutina(nombre, maxEjercicios, maxEstiramientos);
        System.out.println("Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        agregarEjercicioOEstiramiento(scanner,nuevaRutina, EJERCICIO);
        System.out.println("Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
        agregarEjercicioOEstiramiento(scanner, nuevaRutina, ESTIRAMIENTO);
        boolean agregado = catalogo.agregarRutina(nuevaRutina);
        if(!agregado){
            System.out.println("No se pudo añadir la rutina.");
        }else {
            System.out.println("¡Rutina agregada exitosamente!");
        }
        // Solicita al usuario los datos de la rutina y la añade al catálogo
    }
    /** Busca una rutina por nombre y, si se elige una, abre su menú de edición */
    private void consultarRutina(Scanner scanner) {
        Rutina rutinaSeleccionada = buscarRutinaPorNombre(scanner);
        if(rutinaSeleccionada!=null) {
            editarRutina(scanner, rutinaSeleccionada);
        }
    }
    /** Pide un texto de búsqueda y devuelve la rutina elegida, o null si se cancela con -FIN- */
    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        System.out.print("Introduce el texto de la rutina a buscar (-FIN- para volver): ");
        String nombre;
        Rutina [] rutinasCoincidentes;
        Rutina rutinaSeleccionada = null;
        nombre = scanner.nextLine();
        if(!nombre.equalsIgnoreCase("-FIN-")) {
            rutinasCoincidentes = catalogo.buscarRutinaPorNombre(nombre);
            rutinaSeleccionada = seleccionarRutina(scanner, rutinasCoincidentes);
        }
        return rutinaSeleccionada;
    }
    /** Muestra la rutina y el menú para añadir un ejercicio o estiramiento, eliminarla o volver */
    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        System.out.println(seleccionada.toString());
        System.out.println("1. Añadir ejercicio");
        System.out.println("2. Añadir estiramiento");
        System.out.println("3. Eliminar rutina");
        System.out.println("4. Volver");
        int opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 4);
        switch(opcion) {
            case 1:
                System.out.print("Introduce el ejercicio a añadir: ");
                String ejercicio = scanner.nextLine();
                seleccionada.agregarEjercicio(ejercicio);
                break;
            case 2:
                System.out.print("Introduce el estiramiento a añadir: ");
                String estiramiento = scanner.nextLine();
                seleccionada.agregarEstiramiento(estiramiento);
                break;
            case 3:
                catalogo.eliminarRutina(seleccionada);
                System.out.println("Rutina eliminada.");
                break;
        }
    }
    /** Lista las rutinas encontradas y pide elegir una; si no hay ninguna, vuelve a pedir la búsqueda */
    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        Rutina rutinaSeleccionada = null;
        int seleccionada;
        String mensaje = "Elige una rutina: ";
        if(rutinas.length!=0){
            System.out.println("Rutinas encontradas:");
            for (int i = 0; i < rutinas.length; i++) {
                System.out.println(i + 1 + ". " + rutinas[i].getNombre());
            }
            seleccionada = Utilidades.leerNumero(scanner,mensaje,1, rutinas.length);
            rutinaSeleccionada=rutinas[seleccionada-1];
        }else{
            System.out.println("No se encontraron rutinas.");
            rutinaSeleccionada = buscarRutinaPorNombre(scanner);
        }
        return rutinaSeleccionada;
    }
    /** Pide un día y una rutina y asigna la rutina a ese día */
    private void planificarEntrenamientos(Scanner scanner) {
        System.out.println("Planificación de entrenamientos para la semana:");
        System.out.print(planificador.toString());
        int posicion = Utilidades.leerDiaDeLaSemana(scanner, "Introduce el día de la semana (L, M, X, J, V, S, D): ");
        Rutina rutinaSelec = buscarRutinaPorNombre(scanner);
        if(rutinaSelec!=null) {
            planificador.agregarEntrenamiento(posicion, rutinaSelec);
            String diaLetras = Utilidades.posicionADiaSemana(posicion);
            System.out.println("Rutina planificada para " + diaLetras);
        }
    }
    /** Pide un nombre de fichero y guarda en él las rutinas */
    private void guardarRutinas(Scanner scanner) {
        System.out.println("Introduce el nombre del archivo donde guardar las rutinas: ");
        String nombreArchivo = scanner.nextLine();
        try {
            catalogo.guardarRutinasEnArchivo(nombreArchivo);
            System.out.println("Rutinas guardadas en "+ nombreArchivo);
        }catch(IOException ex0){
            System.out.println("Error al guardar el archivo.");
        }
    }
    /** Pide la ruta de un fichero y carga sus rutinas en el catálogo */
    private void cargarRutinas(Scanner scanner) {
        System.out.println("Introduce la ruta del archivo de donde cargar las rutinas: ");
        String nombreArchivo = scanner.nextLine();
        try {
            catalogo.cargarRutinasDeArchivo(nombreArchivo, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde "+ nombreArchivo);
        }catch(IOException ex0){
            System.out.println("Error al cargar el archivo.");
        }
    }
    /** Pide un nombre de fichero y guarda en él el plan semanal */
    private void guardarPlanSemanal(Scanner scanner) {
        System.out.println("Introduce el nombre del archivo donde guardar el plan semanal: ");
        String nombreArchivo = scanner.nextLine();
        try {
            planificador.guardarPlanEnArchivo(nombreArchivo);
            System.out.println("Plan semanal guardado en "+ nombreArchivo);
        }catch(IOException ex0){
            System.out.println("Error al guardar el archivo.");
        }
    }
    /** Lee líneas hasta que el usuario escribe fin y las añade a la rutina como ejercicios o estiramientos */
    private void agregarEjercicioOEstiramiento(Scanner scanner, Rutina nuevaRutina, int ejercicioOEstiramiento){
        String linea = scanner.nextLine();
        while (!linea.equalsIgnoreCase("fin")) {
            if(ejercicioOEstiramiento==EJERCICIO){
                nuevaRutina.agregarEjercicio(linea);
            }else{
                nuevaRutina.agregarEstiramiento(linea);
            }
            linea = scanner.nextLine();
        }
    }
}
