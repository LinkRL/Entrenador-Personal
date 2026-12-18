import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {
    /**
     * Lee una cadena entrante por teclado.
     * @param teclado scanner introducido.
     * @param s mensaje que se quiere mostrar.
     * @return cadena leída.
     */
    public static String leerCadena(Scanner teclado, String s) {
        System.out.print(s);
        String linea = teclado.nextLine();
        return linea;
    }

    /**
     * Lee un número introducido por teclado.
     * @param teclado scanner aportado.
     * @param mensaje mensaje que se introduce al leer el número.
     * @param minimo mínimo establecido para que el número sea aceptado.
     * @param maximo máximo establecido para que el número sea aceptado.
     * @return número leído
     */
    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        int n = 0;
        boolean ok;
        do {
            System.out.print(mensaje);
            String linea = teclado.nextLine();
            ok = true;
            try{
            n = Integer.parseInt(linea.trim());
            }catch(NumberFormatException e){
                ok = false;
            }
        }
        while(n<minimo||maximo<n||!ok);
        return n;
    }

    /**
     * Lee un día de la semana introducido y muestra un mensaje.
     * @param teclado scanner usado.
     * @param mensaje mensaje que se muestra al introducir el día.
     * @return se devuelve la posición equivalente al día (0 lunes, ... 6 domingo).
     */
    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
      String dia;
      int nDia;
       do {
           System.out.print(mensaje);
           dia = teclado.nextLine();
           nDia=diaSemanaAPosicion(dia);
       }while(nDia==-1);
        return nDia;
    }

    /**
     * Pasa un string introducido (l, m, x, j, v, s y d) a la posición equivalente. Siendo l lunes, m martes, ...
     * Si el día es incorrecto o no válido devuelve -1.
     * @param dia string que le llega (día).
     * @return devuelve la posición equivalente.
     */
    public static int diaSemanaAPosicion(String dia) {
        int nDia;
        switch (dia) {
            case "L","l":
                nDia=0;
                break;
            case "M","m":
                nDia=1;
                break;
            case "X","x":
                nDia=2;
                break;
            case "J","j":
                nDia=3;
                break;
            case "V","v":
                nDia=4;
                break;
            case "S","s":
                nDia=5;
                break;
            case "D","d":
                nDia=6;
                break;
            case null, default:
                nDia=-1;
                break;
        }
        return nDia;
    }

    /**
     * Pasa la posición introducida a su equivalente en día (mostrado como cadena completa).
     * @param pos int de la posición introducida.
     * @return devuelve la cadena del día completa.
     */
    public static String posicionADiaSemana(int pos) {
       String dia;
        switch (pos) {
            case 0:
                dia="Lunes";
                break;
            case 1:
                dia="Martes";
                break;
            case 2:
                dia="Miércoles";
                break;
            case 3:
                dia="Jueves";
                break;
            case 4:
                dia="Viernes";
                break;
            case 5:
                dia="Sábado";
                break;
            case 6:
                dia="Domingo";
                break;
            default:
                dia="Desconocido";
                break;
        }
        return dia;
    }
}
