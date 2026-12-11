import java.util.Scanner;

public class HolaMundo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("¿Cómo te llamas? ");
        String nombre = teclado.nextLine();

        System.out.println("¡Hola capullo, " + nombre + "!");

        teclado.close();
    }
}
