import java.util.Scanner;

public class servicio {
    
    public static void main(String[] args) {
        
        String sexo;
        int edad;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Verificación del servicio militar.");

        System.out.println("Escribe tu sexo utilizando H para Hombre y M para mujer: ");

        sexo = scanner.next();

        System.out.println("Escribe tu edad: ");
        
        edad = scanner.nextInt();

        if (sexo .equals("H") && edad >= 18){

            System.out.println("Debes haces servicio militar.");

        } else {
            System.out.println("No debes hacer servicio militar.");
        }

        System.out.println("Reinicia el programa para ingresar nuevos datos.");
    }

}
