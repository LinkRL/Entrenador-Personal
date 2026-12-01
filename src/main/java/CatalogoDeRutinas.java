import java.io.IOException;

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
        Rutina [] coincidencias = new Rutina [catalogo.length];
        for (int i=0; i< catalogo.length; i++){
            if(catalogo[i].toString().toLowerCase().equals(texto)){
                coincidencias[i]=catalogo[i];
            }
            else{
                eliminarRutina(coincidencias[i]);
            }
        }
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        return null; // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        // Guarda las rutinas en un archivo de texto
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
    }

    public boolean catalogoCompleto() {
        // Comprueba si el catálogo de rutinas está completo
        return false; // @todo MODIFICAR PARA DEVOLVER SI ESTÁ COMPLETO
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
