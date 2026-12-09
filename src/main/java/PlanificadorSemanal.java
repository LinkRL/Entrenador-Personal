import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlanificadorSemanal {
    private Rutina [] rutinas_dias;
    public PlanificadorSemanal() {
        // Inicialización del planificador semanal
        this.rutinas_dias = new Rutina[7];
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
        int chars_rutina_mas_larga =0;
        int rutina_buena=0;
        int chars_usados=0;
        for(int i=0; i< rutinas_dias.length; i++){
                if(rutinas_dias[rutina_buena].getNombre().length()>rutinas_dias[i].getNombre().length()){
                    chars_rutina_mas_larga=rutinas_dias[rutina_buena].getNombre().length()+1;
                }else{
                    chars_rutina_mas_larga=rutinas_dias[i].getNombre().length()+1;
                    rutina_buena=i;
                }
        }
        if("Miércoles ".length()>chars_rutina_mas_larga){
            chars_rutina_mas_larga=10;
        }
        for(int i=1; i<=7*(chars_rutina_mas_larga+1);i++){
            planificador.append("-");
        }
        planificador.append("\n");
        for (int i=0; i<7; i++){
            planificador.append(" "+ Utilidades.posicionADiaSemana(i));
            chars_usados= Utilidades.posicionADiaSemana(i).length();
            while(chars_usados<chars_rutina_mas_larga){
                planificador.append(" ");
                chars_usados++;
            }
        }
        planificador.append("\n");
        for(int i=1; i<=7*(chars_rutina_mas_larga+1);i++){
            planificador.append("-");
        }
        planificador.append("\n");
        for (int i=0; i<7; i++){
            planificador.append(" " + rutinas_dias[i].getNombre());
            chars_usados= rutinas_dias[i].getNombre().length();
            while(chars_usados<chars_rutina_mas_larga){
                planificador.append(" ");
                chars_usados++;
            }
        }
        planificador.append("\n");
        for(int i=1; i<=7*(chars_rutina_mas_larga+1);i++){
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
        for(int i =0; i<7; i++){
            if(rutinas_dias[i].getNombre()!=null) {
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
