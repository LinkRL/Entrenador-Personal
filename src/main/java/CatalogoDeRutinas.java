import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
/**
 * Catálogo de rutinas de capacidad fija. Las rutinas se guardan en un array, sin huecos y en orden de
 * inserción, y se pueden buscar por nombre, eliminar y guardar o cargar desde un fichero de texto.
 */
public class CatalogoDeRutinas {
    private Rutina [] catalogo;
    /**
     * Crea un catálogo vacío con la capacidad indicada
     * @param maxRutinasEnCatalogo número máximo de rutinas que podrá contener (puede ser 0)
     */
    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.catalogo = new Rutina [maxRutinasEnCatalogo];
    }
    /**
     * Añade una rutina al final del catálogo. Si el catálogo está completo, no la añade y muestra el mensaje
     * "No se pueden añadir más rutinas." Si la rutina es null, no la añade y no muestra ningún mensaje
     * @param rutina rutina que se quiere añadir
     * @return true si se ha añadido, false en caso contrario
     */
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
        return anadido;
    }
    /**
     * Busca las rutinas cuyo nombre contiene el texto indicado, sin distinguir mayúsculas de minúsculas.
     * Un texto vacío coincide con todas las rutinas
     * @param texto texto que debe contener el nombre de la rutina
     * @return array con las coincidencias en orden de inserción; tiene longitud 0 si no hay ninguna, nunca es null
     */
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
        return coincidencias;
    }
    /**
     * Guarda todas las rutinas del catálogo en un fichero de texto (UTF-8), una tras otra, con el formato
     * de {@link Rutina#toRawString()}. Si el fichero ya existe, se sobreescribe
     * @param nombreArchivo ruta del fichero donde se guardan las rutinas
     * @throws IOException si no se puede escribir en el fichero
     */
    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        Path ruta = Path.of(nombreArchivo);
        try(BufferedWriter escritor = Files.newBufferedWriter(ruta)) {
            for (int i = 0; i < numRutinas(); i++) {
                escritor.write(catalogo[i].toRawString());
            }
        }
    }
    /**
     * Carga las rutinas de un fichero de texto (UTF-8) y las añade al catálogo sin vaciarlo antes.
     * Se ignoran las líneas en blanco entre rutinas y una rutina puede no tener ejercicios, estiramientos o
     * ninguno de los dos. Se deja de leer en cuanto el catálogo se llena, sin mensajes por las rutinas que
     * queden pendientes. Los elementos que superen las capacidades se descartan con los mensajes de exceso
     * de {@link Rutina}. Si el fichero termina antes de cerrar una rutina, esta se añade con lo leído hasta ese punto
     * @param nombreArchivo ruta del fichero del que se cargan las rutinas
     * @param maxEjercicios capacidad de ejercicios de cada rutina cargada
     * @param maxEstiramientos capacidad de estiramientos de cada rutina cargada
     * @throws IOException si el fichero no existe o no se puede leer
     */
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
    }
    /**
     * Comprueba si el catálogo ha alcanzado su capacidad máxima.
     * Con capacidad 0 está completo desde el principio
     * @return true si no caben más rutinas
     */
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
        return max;
    }
    /**
     * Devuelve cuántas rutinas hay en el catálogo
     * @return número actual de rutinas
     */
    public int numRutinas() {
        int ocupados=0;
        for (int i = 0; i < catalogo.length; i++) {
            if (catalogo[i] != null) {
                ocupados++;
            }
        }
        return ocupados;
    }
    /**
     * Elimina del catálogo la misma instancia de rutina recibida (no basta con que otra tenga el mismo nombre).
     * Las rutinas siguientes se desplazan una posición para no dejar huecos. Si la rutina no está, no hace nada
     * @param seleccionada instancia de la rutina que se quiere eliminar
     */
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
    }
}
