import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CatalogoDeRutinas {
    private Rutina [] catalogo;

    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.catalogo = new Rutina [maxRutinasEnCatalogo];
        // Inicialización del catálogo de rutinas
    }

    public boolean agregarRutina(Rutina rutina) {
        boolean anadido = false;
        int ocupados=0;
        for (int i=0; i<catalogo.length; i++){
            if (catalogo[i]!=null){
                ocupados++;
            }
        }
        if (ocupados<catalogo.length){
            catalogo[ocupados]=rutina;
            anadido=true;
        }
        else{
            System.out.print("No se pueden añadir más rutinas.\n");

        }
        if(rutina == null){
            anadido=false;
        }
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        return anadido;
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        Rutina [] coincidencias = new Rutina [numRutinas()];
        int ocupados=0;
        for (int i=0; i< numRutinas(); i++){
            if(catalogo[i].getNombre().toLowerCase().contains(texto)){
                coincidencias[i]=catalogo[i];
            }
            else{
                eliminarRutina(coincidencias[i]);
            }
        }
        for (int i = 0; i < coincidencias.length; i++) {
            if (coincidencias[i] != null) {
                ocupados++;
            }
        }
        if(ocupados==0){
            coincidencias = new Rutina[0];
        }
        if(texto==null){
            coincidencias = catalogo;
        }
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        return coincidencias;
        }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        Path ruta = Path.of(nombreArchivo);
        try(BufferedWriter escritor = Files.newBufferedWriter(ruta)){
            for(int i=0; i<numRutinas(); i++){
                escritor.write(catalogo[i].toRawString());
            }
        }
        // Guarda las rutinas en un archivo de texto
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        Path ruta = Path.of(nombreArchivo);
        try(BufferedReader lector = Files.newBufferedReader(ruta)){
            String cadena;
                cadena=lector.readLine();
                while(cadena!=null) {
                    Rutina nueva_rutina = new Rutina(cadena, maxEjercicios, maxEstiramientos);
                    cadena=lector.readLine();
                    while (!cadena.equals("ESTIRAMIENTOS")) {
                        nueva_rutina.agregarEjercicio(cadena);
                        cadena = lector.readLine();
                    }
                    cadena=lector.readLine();
                    while (!cadena.equals("=====")) {
                        nueva_rutina.agregarEstiramiento(cadena);
                        cadena = lector.readLine();
                    }
                    agregarRutina(nueva_rutina);
                    cadena= lector.readLine();
            }
        }
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
    }

    public boolean catalogoCompleto() {
        boolean max = false;
        int ocupados=0;
        for (int i=0; i<catalogo.length; i++){
            if (catalogo[i]!=null){
                ocupados++;
            }
        }
        if(ocupados==catalogo.length){
            max=true;
        }
        // Comprueba si el catálogo de rutinas está completo
        return max;
    }

    public int numRutinas() {
        int ocupados=0;
        for (int i = 0; i < catalogo.length; i++) {
            if (catalogo[i] != null) {
                ocupados++;
            }
        }
        // Devuelve el número de rutinas en el catálogo
        return ocupados;
    }

    public void eliminarRutina(Rutina seleccionada) {
        int ultima_pos=numRutinas()-1;
        for (int i=0; i<numRutinas(); i++){
                if (catalogo[i]==seleccionada) {
                    for(int j = i; j<ultima_pos; j++){
                        catalogo[j] = catalogo[j + 1];
                    }
                    catalogo[ultima_pos]=null;
                }
        }
        // Elimina una rutina del catálogo
    }
}
