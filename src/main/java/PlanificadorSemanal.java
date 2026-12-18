import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
/**
 * Planificador semanal que asigna como máximo una rutina a cada día. Las posiciones 0 a 6 representan de
 * lunes a domingo, y un día sin rutina se considera de descanso.
 */
public class PlanificadorSemanal {
    private Rutina [] rutinasDias;
    private static final int NUM_DIAS = 7;
    /**
     * Crea un planificador con los siete días libres.
     */
    public PlanificadorSemanal() {
        // Inicialización del planificador semanal
        this.rutinasDias = new Rutina[NUM_DIAS];
    }
    /**
     * Asigna una rutina a un día, sustituyendo la que hubiera. Si la rutina es null, el día queda libre.
     * Si el día no está entre 0 y 6, no hace nada
     * @param dia posición del día (0 lunes, ... 6 domingo)
     * @param rutina rutina que se planifica ese día, o null para dejarlo libre
     */
    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if(0<=dia&&dia<=NUM_DIAS-1) {
                rutinasDias[dia]=rutina;
        }
    }
    /**
     * Genera una tabla con una columna por día. El ancho de columna es la longitud del texto más largo entre
     * las cabeceras y los nombres de las rutinas planificadas, más 1. Cada celda lleva un espacio inicial, el
     * texto alineado a la izquierda y relleno de espacios. La tabla va entre líneas de guiones y termina con
     * una línea en blanco
     * @return tabla del plan semanal
     */
    @Override
    public String toString() {
        StringBuilder planificador = new StringBuilder();
        int charsRutinaMasLarga = "Miércoles ".length();
        int charsUsados;
        for (int i = 0; i < rutinasDias.length; i++) {
            if (rutinasDias[i] != null && rutinasDias[i].getNombre().length() + 1 > charsRutinaMasLarga) {
                charsRutinaMasLarga = rutinasDias[i].getNombre().length() + 1;
            }
        }
        for(int i = 1; i<= NUM_DIAS *(charsRutinaMasLarga+1); i++){
            planificador.append("-");
        }
        planificador.append("\n");
        for (int i = 0; i< NUM_DIAS; i++){
            planificador.append(" "+ Utilidades.posicionADiaSemana(i));
            charsUsados= Utilidades.posicionADiaSemana(i).length();
            while(charsUsados<charsRutinaMasLarga){
                planificador.append(" ");
                charsUsados++;
            }
        }
        planificador.append("\n");
        for(int i = 1; i<= NUM_DIAS *(charsRutinaMasLarga+1); i++){
            planificador.append("-");
        }
        planificador.append("\n");
        for (int i = 0; i< NUM_DIAS; i++){
            if(rutinasDias[i]!=null) {
                planificador.append(" " + rutinasDias[i].getNombre());
                charsUsados = rutinasDias[i].getNombre().length();
                while (charsUsados < charsRutinaMasLarga) {
                    planificador.append(" ");
                    charsUsados++;
                }
            }else{
                charsUsados=0;
                while (charsUsados < charsRutinaMasLarga+1) {
                    planificador.append(" ");
                    charsUsados++;
                }
            }
        }
        planificador.append("\n");
        for(int i = 1; i<= NUM_DIAS *(charsRutinaMasLarga+1); i++){
            planificador.append("-");
        }
        planificador.append("\n");
        planificador.append("\n");
        String resultado = planificador.toString();
        return resultado;
    }
    /**
     * Guarda el plan en un fichero de texto (UTF-8) con una línea por día, del tipo "Lunes: Pierna" o
     * "Martes: Descanso". Si el fichero ya existe, se sobreescribe
     * @param nombreArchivo ruta del fichero donde se guarda el plan
     * @throws IOException si no se puede escribir en el fichero
     */
    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        StringBuilder planificador = new StringBuilder();
        for(int i = 0; i< NUM_DIAS; i++){
            if(rutinasDias[i]!=null) {
                planificador.append(Utilidades.posicionADiaSemana(i) + ": " + rutinasDias[i].getNombre() + "\n");
            }else{
                planificador.append(Utilidades.posicionADiaSemana(i) + ": " + "Descanso" + "\n");
            }
        }
        String resultado = planificador.toString();
        Path ruta = Path.of(nombreArchivo);
        try(BufferedWriter escritor = Files.newBufferedWriter(ruta)){
                escritor.write(resultado);
        }
    }
}
