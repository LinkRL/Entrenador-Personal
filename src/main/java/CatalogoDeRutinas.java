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
        if(rutina !=null) {
            for (int i = 0; i < catalogo.length; i++) {
                if (catalogo[i] != null) {
                    ocupados++;
                }
            }
            if (ocupados < catalogo.length) {
                catalogo[ocupados] = rutina;
                anadido = true;
            } else {
                System.out.print("No se pueden añadir más rutinas.\n");
            }
        }
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        return anadido;
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        int contadorCoincidencias = 0, selectorCoincidencias=0;
        for (int i=0; i< numRutinas(); i++){
            if(catalogo[i].getNombre().toLowerCase().contains(texto.toLowerCase())){
                contadorCoincidencias++;
            }
        }
        Rutina [] coincidencias = new Rutina [contadorCoincidencias];
        for (int i=0; i< numRutinas(); i++){
            if(catalogo[i].getNombre().toLowerCase().contains(texto.toLowerCase())){
                coincidencias[selectorCoincidencias]=catalogo[i];
                selectorCoincidencias++;
            }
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
                while (cadena != null&&!catalogoCompleto()) {
                    Rutina nuevaRutina = new Rutina(cadena, maxEjercicios, maxEstiramientos);
                    cadena = lector.readLine();
                    while (cadena != null && !cadena.equals("ESTIRAMIENTOS")) {
                        nuevaRutina.agregarEjercicio(cadena);
                        cadena = lector.readLine();
                    }
                    cadena = lector.readLine();
                    while (cadena !=null && !cadena.equals("=====")) {
                        nuevaRutina.agregarEstiramiento(cadena);
                        cadena = lector.readLine();
                    }
                    agregarRutina(nuevaRutina);
                    cadena = lector.readLine();
                    while(cadena!=null && cadena.isBlank()) {
                        cadena = lector.readLine();
                        //Bucle para saltar las líneas que pueda haber en blanco entre rutinas
                    }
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
        int ultimaPos=numRutinas()-1;
        for (int i=0; i<numRutinas(); i++){
                if (catalogo[i]==seleccionada) {
                    for(int j = i; j<ultimaPos; j++){
                        catalogo[j] = catalogo[j + 1];
                    }
                    catalogo[ultimaPos]=null;
                }
        }
        // Elimina una rutina del catálogo
    }
}
