public class Rutina {
    private String nombre;
    private String [] ejercicios, estiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre=nombre;
        this.ejercicios = new String[maxEjercicios];
        this.estiramientos= new String[maxEstiramientos];
        // Inicialización de la rutina
    }

    public String getNombre() {
        // Devuelve el nombre de la rutina
        return nombre;
    }

    public String[] getEjercicios() {
       String [] ejercicios_c = new String [numEjercicios()];
        for (int i=0; i<ejercicios_c.length; i++) {
            ejercicios_c[i]=ejercicios[i];
        }
        // Devuelve los ejercicios de la rutina (array de longitud igual al número de ejercicios actuales)
        return ejercicios_c;
    }

    public String[] getEstiramientos() {
        String [] estiramientos_c = new String [numEstiramientos()];
        for (int i=0; i<estiramientos_c.length; i++) {
            estiramientos_c[i]=estiramientos[i];
        }
        // Devuelve los estiramientos de la rutina (array de longitud igual al número de estiramientos actuales)
        return estiramientos_c;
    }

    public boolean agregarEjercicio(String ejercicio) {
        boolean anadido = false;
        int ocupados=0;
        for (int i=0; i<ejercicios.length; i++){
            if (ejercicios[i]!=null){
                ocupados++;
            }
        }
        if (ocupados<ejercicios.length){
            ejercicios[ocupados]=ejercicio;
            anadido=true;
        }
        else{
            System.out.print("No se pueden añadir más ejercicios.\n");

        }
        // Añade un ejercicio a la rutina (si está completa, muestra un mensaje de error)
        return anadido;
    }

    public boolean agregarEstiramiento(String estiramiento) {
        boolean anadido = false;
        int ocupados=0;
        for (int i=0; i<estiramientos.length; i++){
            if (estiramientos[i]!=null){
                ocupados++;
            }
        }
        if (ocupados<estiramientos.length){
            estiramientos[ocupados]=estiramiento;
            anadido=true;
        }
        else{
            System.out.print("No se pueden añadir más estiramientos.\n");
        }
        // Añade un estiramiento a la rutina (si está completa, muestra un mensaje de error)
        return anadido;
    }

    public boolean ejerciciosCompletos() {
        boolean max = false;
        int ocupados=0;
        for (int i=0; i<ejercicios.length; i++){
            if (ejercicios[i]!=null){
                ocupados++;
            }
        }
        if(ocupados==ejercicios.length){
            max=true;
        }
        // Comprueba si la rutina tiene el máximo de ejercicios
        return max;
    }

    public boolean estiramientosCompletos() {
        boolean max = false;
        int ocupados=0;
        for (int i=0; i<estiramientos.length; i++){
            if (estiramientos[i]!=null){
                ocupados++;
            }
        }
        if(ocupados==estiramientos.length){
            max=true;
        }
        // Comprueba si la rutina tiene el máximo de estiramientos
        return max;
    }

    public int numEjercicios() {
        int ocupados = 0;
        for (int i = 0; i < ejercicios.length; i++) {
            if (ejercicios[i] != null) {
                ocupados++;
            }
        }
        // Devuelve el número de ejercicios de la rutina
        return ocupados;
    }

    public int numEstiramientos() {
        int ocupados=0;
        for (int i=0; i<estiramientos.length; i++){
            if (estiramientos[i]!=null){
                ocupados++;
            }
        }
        // Devuelve el número de estiramientos de la rutina
        return ocupados;
    }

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
        // Devuelve una representación en forma de cadena de la rutina, para mostrar por pantalla
        return resultado;
    }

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
        // Devuelve una representación en forma de cadena de la rutina sin formato, para guardar en archivo
        return resultado;
    }

    public int getMaxEjercicios() {
        // Devuelve el máximo de ejercicios permitidos en la rutina
        return ejercicios.length;
    }

    public int getMaxEstiramientos() {
        // Devuelve el máximo de estiramientos permitidos en la rutina
        return estiramientos.length;
    }
}
