//Código elaborado por Max Martínez
import java.util.ArrayDeque;
import java.util.Deque;

public class App {
    public static void main(String[] args) throws Exception {
        //Inicializamos el stack con Deque
        Deque<String> historial = new ArrayDeque<>();

        //Agregamos páginas
        historial.push("https://classroom.google.com");
        historial.push("https://github.com");
        historial.push("https://youtube.com");
        
        //Mostramos el Stack actual
        for (String paginas : historial) {
            System.out.println(paginas);
        }
        System.out.println("--------------------------------");

        //Retrocedemos una página con pop
        historial.pop();

        //Consultamos en que pagina estamos
        System.out.println("Estas en la pagina: "+historial.peek());
        System.out.println("---------------------------------");
        //Agregamos una nueva página
        historial.push("https://facebook.com");

        //Mostramos el contenido del Stack nuevo
        for (String paginas : historial) {
            System.out.println(paginas);
        }
    }
}
