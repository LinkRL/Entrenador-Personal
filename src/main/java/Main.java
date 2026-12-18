/**
 * Punto de entrada de la aplicación del entrenador personal
 */
public class Main {
    /**
     * Valida los argumentos y arranca la interfaz de usuario. Con argumentos inválidos muestra el uso.
     * Cualquier excepción inesperada se captura y se muestra como "Error inesperado"
     * @param args tres o cuatro argumentos: máximo de ejercicios por rutina, de estiramientos por rutina, de rutinas en el catálogo y, opcionalmente, el fichero con las rutinas iniciales
     */
    public static void main(String[] args) {
        int maxEjercicios, maxEstiramientos, maxRutinas;
        boolean todoBien = comprobarArgs(args);
        String archivoRutinas;
        InterfazUsuario interfaz;
        if(todoBien){
            maxEjercicios = Integer.parseInt(args[0]);
            maxEstiramientos = Integer.parseInt(args[1]);
            maxRutinas = Integer.parseInt(args[2]);
            try {
                if(args.length==4){
                    archivoRutinas = args[3];
                    interfaz = new InterfazUsuario(maxEjercicios, maxEstiramientos, maxRutinas, archivoRutinas);
                }else{
                    interfaz = new InterfazUsuario(maxEjercicios, maxEstiramientos, maxRutinas);
                }
                interfaz.iniciar();
            }catch (Exception ex1){
                System.out.println("Error inesperado: "+ex1.getMessage());
            }
        }else{
            System.out.println ("Uso: java Main <maxEjerciciosPorRutina> <maxEstiramientosPorRutina> <maxRutinasEnCatalogo> [archivoRutinas]");
        }
    }
    /**
     * Comprueba que haya tres o cuatro argumentos y que los tres primeros sean enteros no negativos
     * @param args argumentos de la línea de comandos
     * @return true si los argumentos son válidos
     */
    private static boolean comprobarArgs(String[] args){
        boolean todoBien =true;
        int maxEjercicios=0, maxEstiramientos=0, maxRutinas=0;
        if(args.length>=3 && args.length<=4) {
            try {
                maxEjercicios = Integer.parseInt(args[0]);
                maxEstiramientos = Integer.parseInt(args[1]);
                maxRutinas = Integer.parseInt(args[2]);
            } catch (NumberFormatException ex0) {
                todoBien = false;
            }
            if (!(maxEjercicios >= 0 && maxEstiramientos >= 0 && maxRutinas >= 0)){
                todoBien =false;
            }
        }else{
            todoBien = false;
        }
        return todoBien;
    }
}
