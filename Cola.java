import java.util.LinkedList;
import java.util.Queue;

public class Cola {
    public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();

        cola.add("Documento1");
        cola.add("Documento2");
        cola.add("Documento3");
        System.out.println("Cola despues de agregar 3 documentos: " + cola);

        String atendido = cola.poll();
        System.out.println("Se atendio: " + atendido);
        System.out.println("Cola despues de atender: " + cola);

        cola.add("Documento4");
        System.out.println("Cola despues de agregar Documento4: " + cola);
    }
}
