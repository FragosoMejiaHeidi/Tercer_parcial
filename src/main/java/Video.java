import java.util.Scanner;
public class Video {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("*******************************************************");
        System.out.println("*Bienvenido al sistema vacacional de Coca-Cola-Company*");
        System.out.println("*******************************************************");
        System.out.println("");
        System.out.println("");
        System.out.print("Nombre del trabajador");
        String nombre = in.nextLine();
        System.out.println("");

        System.out.print("Cuantos años de servicio tiene? ");
        int años = in.nextInt();
        System.out.println("");

        System.out.print("Cual es la clave del trabajador? ");
        int clave = in.nextInt();
        System.out.println("");

        int vacaciones = 0;
        if (años < 1) {
            System.out.println(nombre + ", clave " + clave + ", tiene menos de un año de servicio.");
            System.out.println("Aún no tiene derecho a vacaciones.");
        } else {
            if (clave == 1) {
                if (años == 1) {
                    vacaciones = 6;
                } else if (años >= 2 && años <= 6) {
                    vacaciones = 14;
                } else if (años > 7) {
                    vacaciones = 20;
                }
            } else if (clave == 2) {
                if (años == 1) {
                    vacaciones = 7;
                } else if (años >= 2 && años <= 6) {
                    vacaciones = 15;
                } else if (años > 7) {
                    vacaciones = 22;
                }
            } else if (clave == 3) {
                if (años == 1) {
                    vacaciones = 10;
                } else if (años >= 2 && años <= 6) {
                    vacaciones = 20;
                } else if (años > 7) {
                    vacaciones = 30;
                }
            } else {
                System.out.println("Esa clave no existe ");
            }
            System.out.println(nombre + "clave " + clave + ", tiene" + años + " años de servicio");
            System.out.println("Merece " + vacaciones + " dias de vacaciones");
        }
    }
}
