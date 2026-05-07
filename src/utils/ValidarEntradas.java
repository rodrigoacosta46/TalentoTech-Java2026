package utils;

import java.util.Scanner;

public class ValidarEntradas {

    public static String leerTexto(Scanner sc, String msg) {
        System.out.println(msg);
        return sc.nextLine();
    }

    public static int leerEntero(Scanner sc, String msg) {
        while (true){
            System.out.println(msg);
            try {
                int r = sc.nextInt();
                sc.nextLine();
                return r;
            } catch (RuntimeException e) {
                System.out.println("-! Debe ingresar un numero entero");
                sc.nextLine();
            }
        }
    }

    public static double leerDecimal(Scanner sc, String msg) {
        while (true){
            System.out.println(msg);
            try {
                double r = sc.nextDouble();
                sc.nextLine();
                return r;
            } catch (RuntimeException e) {
                System.err.println("-! Debe ingresar un numero decimal");
                sc.nextLine();
            }
        }
    }
}
