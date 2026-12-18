/**
 * Rutina de entrenamiento formada por un nombre, una lista de ejercicios y una lista de estiramientos.
 * Ambas listas se guardan en arrays de capacidad fija, establecida al crear la rutina.
 */
public class Rutina {
    private String nombre;
    private String [] ejercicios, estiramientos;
    /**
     * Crea una rutina sin ejercicios ni estiramientos
     * @param nombre nombre de la rutina
     * @param maxEjercicios número máximo de ejercicios que podrá tener (puede ser 0)
     * @param maxEstiramientos número máximo de estiramientos que podrá tener (puede ser 0)
     */
    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre=nombre;
        this.ejercicios = new String[maxEjercicios];
        this.estiramientos= new String[maxEstiramientos];
    }
    /**
     * Devuelve el nombre de la rutina
     * @return nombre de la rutina
     */
    public String getNombre() {
        return nombre;
    }
    /**
     * Devuelve una copia de los ejercicios añadidos, de modo que modificarla no altera la rutina
     * @return array con tantas posiciones como ejercicios haya, en orden de inserción
     */
    public String[] getEjercicios() {
       String [] ejerciciosCopia = new String [numEjercicios()];
        for (int i = 0; i< ejerciciosCopia.length; i++) {
            ejerciciosCopia[i]=ejercicios[i];
        }
        return ejerciciosCopia;
    }
    /**
     * Devuelve una copia de los estiramientos añadidos, de modo que modificarla no altera la rutina
     * @return array con tantas posiciones como estiramientos haya, en orden de inserción
     */
    public String[] getEstiramientos() {
        String [] estiramientosCopia = new String [numEstiramientos()];
        for (int i = 0; i< estiramientosCopia.length; i++) {
            estiramientosCopia[i]=estiramientos[i];
        }
        return estiramientosCopia;
    }
    /**
     * Añade un ejercicio al final de la lista. Si no queda capacidad, no lo añade y muestra el mensaje
     * "No se pueden añadir más ejercicios."
     * @param ejercicio texto del ejercicio que se quiere añadir
     * @return true si se ha añadido, false si la lista estaba completa
     */
    public boolean agregarEjercicio(String ejercicio) {
        boolean anadido = false;
        int ocupados=contarPosiciones(ejercicios);
        if (ocupados<ejercicios.length){
            ejercicios[ocupados]=ejercicio;
            anadido=true;
        }
        else{
            System.out.print("No se pueden añadir más ejercicios.\n");

        }
        return anadido;
    }
    /**
     * Añade un estiramiento al final de la lista. Si no queda capacidad, no lo añade y muestra el mensaje
     * "No se pueden añadir más estiramientos."
     * @param estiramiento texto del estiramiento que se quiere añadir
     * @return true si se ha añadido, false si la lista estaba completa
     */
    public boolean agregarEstiramiento(String estiramiento) {
        boolean anadido = false;
        int ocupados=contarPosiciones(estiramientos);
        if (ocupados<estiramientos.length){
            estiramientos[ocupados]=estiramiento;
            anadido=true;
        }
        else{
            System.out.print("No se pueden añadir más estiramientos.\n");
        }
        return anadido;
    }
    /**
     * Comprueba si la lista de ejercicios ha alcanzado su capacidad máxima.
     * Con capacidad 0 está completa desde el principio
     * @return true si no caben más ejercicios
     */
    public boolean ejerciciosCompletos() {
        boolean max = false;
        int ocupados=contarPosiciones(ejercicios);
        if(ocupados==ejercicios.length){
            max=true;
        }
        return max;
    }
    /**
     * Comprueba si la lista de estiramientos ha alcanzado su capacidad máxima.
     * Con capacidad 0 está completa desde el principio
     * @return true si no caben más estiramientos
     */
    public boolean estiramientosCompletos() {
        boolean max = false;
        int ocupados=contarPosiciones(estiramientos);
        if(ocupados==estiramientos.length){
            max=true;
        }
        return max;
    }
    /**
     * Devuelve cuántos ejercicios se han añadido hasta ahora
     * @return número actual de ejercicios
     */
    public int numEjercicios() {
        int ocupados = contarPosiciones(ejercicios);
        return ocupados;
    }
    /**
     * Devuelve cuántos estiramientos se han añadido hasta ahora
     * @return número actual de estiramientos
     */
    public int numEstiramientos() {
        int ocupados=contarPosiciones(estiramientos);
        return ocupados;
    }
    /**
     * Genera el texto de la rutina para mostrarla por pantalla: el nombre, los ejercicios con guion y los
     * estiramientos numerados desde 1. Todas las líneas, incluida la última, terminan en salto de línea
     * @return texto legible de la rutina
     */
    @Override
    public String toString() {
        StringBuilder rutina = new StringBuilder();
        rutina.append("Rutina: " + nombre + "\n" );
        rutina.append("Ejercicios:"+ "\n");
        for(int i=0; i<getEjercicios().length; i++){
            rutina.append("- "+ ejercicios[i]+ "\n");
        }
        rutina.append("Estiramientos:"+ "\n");
        for(int i=0; i<getEstiramientos().length; i++){
            rutina.append(i+1 +". "+ estiramientos[i]+ "\n");
        }
        String resultado = rutina.toString();
        return resultado;
    }
    /**
     * Genera el texto de la rutina para guardarla en un fichero: el nombre, un ejercicio por línea, la línea
     * ESTIRAMIENTOS, un estiramiento por línea y la línea de cierre =====. Todas las líneas terminan en salto
     * de línea. No es el mismo formato que {@link #toString()}, que solo sirve para mostrar por pantalla
     * @return texto de la rutina listo para escribir en un fichero
     */
    public String toRawString() {
        StringBuilder rutina = new StringBuilder();
        rutina.append(nombre + "\n" );
        for(int i=0; i<getEjercicios().length; i++){
            rutina.append(ejercicios[i]+ "\n");
        }
        rutina.append("ESTIRAMIENTOS"+ "\n");
        for(int i=0; i<getEstiramientos().length; i++){
            rutina.append(estiramientos[i]+ "\n");
        }
        rutina.append("=====\n");
        String resultado = rutina.toString();
        return resultado;
    }
    /**
     * Devuelve la capacidad máxima de ejercicios de la rutina
     * @return número máximo de ejercicios permitidos
     */
    public int getMaxEjercicios() {
        return ejercicios.length;
    }
    /**
     * Devuelve la capacidad máxima de estiramientos de la rutina
     * @return número máximo de estiramientos permitidos
     */
    public int getMaxEstiramientos() {
        return estiramientos.length;
    }
    /**
     * Cuenta las posiciones ocupadas (distintas de null) de un array de ejercicios o de estiramientos.
     * Como los elementos se añaden siempre al final, el resultado es también el índice del primer hueco libre
     */
    private int contarPosiciones(String [] ejerciciosOEstiramientos){
        int ocupados=0;
        for (int i=0; i<ejerciciosOEstiramientos.length; i++){
            if (ejerciciosOEstiramientos[i]!=null){
                ocupados++;
            }
        }
        return ocupados;
    }
}
