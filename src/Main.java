import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int contadorMaquina = 0;
        int contadorUsuario = 0;
        while (contadorUsuario < 3 && contadorMaquina < 3) {
            int eleccionMaquina = new Random().nextInt(3);
            ArrayList<String> elecciones = new ArrayList<>();
            elecciones.add("Piedra");
            elecciones.add("Papel");
            elecciones.add("Tijeras");
            String cadenaMaquina = elecciones.get(eleccionMaquina);
            Scanner sc = new Scanner(System.in);
            String cadenaUsuario = "";
            System.out.println("Escribe Piedra, Papel o Tijeras");
            while (true) {
                cadenaUsuario = sc.nextLine();
                if (!cadenaUsuario.equals("Piedra") && !cadenaUsuario.equals("Papel") && !cadenaUsuario.equals("Tijeras")) {
                    System.out.println("Dime otra cosa");
                } else {
                    break;
                }
            }
            System.out.println("Elegiste " + cadenaUsuario);
            System.out.println("La máquina eligió " + cadenaMaquina);
            if (cadenaUsuario.equals("Piedra") && cadenaMaquina.equals("Papel")) {
                System.out.println("Gana la máquina");
                contadorMaquina++;
            } else if (cadenaUsuario.equals("Piedra") && cadenaMaquina.equals("Tijeras")) {
                System.out.println("Ganaste!!!");
                contadorUsuario++;
            } else if (cadenaUsuario.equals("Papel") && cadenaMaquina.equals("Tijeras")) {
                System.out.println("Gana la máquina");
                contadorMaquina++;
            } else if (cadenaUsuario.equals("Papel") && cadenaMaquina.equals("Piedra")) {
                System.out.println("Ganaste!!!");
                contadorUsuario++;
            } else if (cadenaUsuario.equals("Tijeras") && cadenaMaquina.equals("Papel")) {
                System.out.println("Ganaste!!!");
                contadorUsuario++;
            } else if (cadenaUsuario.equals("Tijeras") && cadenaMaquina.equals("Piedra")) {
                System.out.println("Gana la máquina");
                contadorMaquina++;
            } else {
                System.out.println("Empate :(");
            }
            System.out.println("Llevas " + contadorUsuario + " puntos");
            System.out.println("La máquina lleva " + contadorMaquina + " puntos");
        }
        if (contadorUsuario == 3) {
            System.out.println("Eres un máquina");
        } else {
            System.out.println("Eres un pringado");
        }
    }
}