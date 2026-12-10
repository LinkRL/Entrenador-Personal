import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlanificadorSemanal {
    private Rutina [] rutinas_dias;
    private final int num_dias = 7;
    public PlanificadorSemanal() {
        // Inicialización del planificador semanal
        this.rutinas_dias = new Rutina[num_dias];
    }

    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if(0<=dia&&dia<=6) {
                rutinas_dias[dia]=rutina;
        }
        // Planifica una rutina en un día de la semana (0 = lunes ... 6 = domingo)
    }

    @Override
    public String toString() {
        StringBuilder planificador = new StringBuilder();
        int chars_rutina_mas_larga = "Miercoles ".length();
        int chars_usados=0;
        for (int i = 0; i < rutinas_dias.length; i++) {
            if (rutinas_dias[i] != null && rutinas_dias[i].getNombre().length() + 1 > chars_rutina_mas_larga) {
                chars_rutina_mas_larga = rutinas_dias[i].getNombre().length() + 1;
            }
        }
        for(int i=1; i<=num_dias*(chars_rutina_mas_larga+1);i++){
            planificador.append("-");
        }
        planificador.append("\n");
        for (int i=0; i<num_dias; i++){
            planificador.append(" "+ Utilidades.posicionADiaSemana(i));
            chars_usados= Utilidades.posicionADiaSemana(i).length();
            while(chars_usados<chars_rutina_mas_larga){
                planificador.append(" ");
                chars_usados++;
            }
        }
        planificador.append("\n");
        for(int i=1; i<=num_dias*(chars_rutina_mas_larga+1);i++){
            planificador.append("-");
        }
        planificador.append("\n");
        for (int i=0; i<num_dias; i++){
            if(rutinas_dias[i]!=null) {
                planificador.append(" " + rutinas_dias[i].getNombre());
                chars_usados = rutinas_dias[i].getNombre().length();
                while (chars_usados < chars_rutina_mas_larga) {
                    planificador.append(" ");
                    chars_usados++;
                }
            }else{
                chars_usados=0;
                while (chars_usados < chars_rutina_mas_larga+1) {
                    planificador.append(" ");
                    chars_usados++;
                }
            }
        }
        planificador.append("\n");
        for(int i=1; i<=num_dias*(chars_rutina_mas_larga+1);i++){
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
        for(int i =0; i<num_dias; i++){
            if(rutinas_dias[i]!=null) {
                planificador.append(Utilidades.posicionADiaSemana(i) + ": " + rutinas_dias[i].getNombre() + "\n");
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
