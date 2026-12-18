import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlanificadorSemanal {
    private Rutina [] rutinasDias;
    private static final int NUM_DIAS = 7;
    public PlanificadorSemanal() {
        // Inicialización del planificador semanal
        this.rutinasDias = new Rutina[NUM_DIAS];
    }

    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if(0<=dia&&dia<=NUM_DIAS-1) {
                rutinasDias[dia]=rutina;
        }
        // Planifica una rutina en un día de la semana (0 = lunes ... 6 = domingo)
    }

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
        // Devuelve una representación en forma de tabla del planificador semanal
        return resultado;
    }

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
        // Guarda el planificador semanal en un archivo de texto
    }
}
