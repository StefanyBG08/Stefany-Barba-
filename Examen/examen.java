import java.util.Scanner;

public class examen {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int EDAD_MINIMA = 1;

        int totalPersonas = 0;
        int totalHombres = 0;
        int totalMujeres = 0;

       
        char continuar = 's';

        
        while (continuar == 's' || continuar == 'S') {

            
            System.out.print("Ingrese sexo (H o M): ");
            char sexo = sc.next().charAt(0);

    
            System.out.print("Ingrese la edad: ");
            int edad = sc.nextInt();
            if (edad < EDAD_MINIMA) {
                System.out.println("Edad no válida.");
            } else {

                if (edad <= 15) {
                    System.out.println("Niño");
                } else if (edad <= 21) {
                    System.out.println("Adolescente");
                } else if (edad <= 30) {
                    System.out.println("Adulto joven");
                } else if (edad <= 60) {
                    System.out.println("Adulto");
                } else {
                    System.out.println("Adulto mayor");
                }

                switch (sexo) {
                    case 'H':
                    case 'h':
                        totalHombres++;
                        break;
                    case 'M':
                    case 'm':
                        totalMujeres++;
                        break;
                    default:
                        System.out.println("Sexo invalido.");
                        break;
                }

                totalPersonas++;
            }
            System.out.print("¿Deseas continuar? (s/n): ");
            continuar = sc.next().charAt(0);
            System.out.println();
        }
        System.out.println("----- Resumen -----");
        System.out.println("Total de personas: " + totalPersonas);
        System.out.println("Total de hombres: " + totalHombres);
        System.out.println("Total de mujeres: " + totalMujeres);
    }
}

