import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("¿Qué tipo de ser vivo vas a registrar?");
        String tiposervivo = teclado.nextLine();

        if (tiposervivo.equals("Planta")){
            String opcion= "";

            while (!opcion.equals("no")){
                System.out.println("¿Cuantas plantas vas a ingresar?");
                int n = teclado.nextInt();

                Planta[] plantas = new Planta[n];
                teclado.nextLine();

                for (int i=0; i<n; i++) {
                    System.out.println("Ingresa el tipo de la planta: ");
                    String tipo = teclado.nextLine();

                    System.out.println("Ingresa el tamaño de la planta(cm): ");
                    double tamaño = teclado.nextDouble();

                    System.out.println("Ingresa la edad de la planta(meses): ");
                    int edad = teclado.nextInt();
                    teclado.nextLine();

                    Planta planta1 = new Planta(tipo, tamaño, edad);
                    plantas[i] = new Planta(tipo, tamaño, edad);
                }

                for (int i=0; i<n; i++){
                    System.out.println("Planta "+(i+1));
                    plantas[i].MostrarDatos();
                }

                System.out.println("¿Quieres seguir resgistrando plantas?");
                opcion = teclado.nextLine();

            }
        } else if (tiposervivo.equals("Animal")){

            String opcion = "";

            while (!opcion.equals("no")){

                System.out.println("¿Cuantos animales vas a registrar?");
                int n = teclado.nextInt();

                Animales[] animales = new Animales[n];

                teclado.nextLine();

                for (int i=0; i<n; i++){
                    System.out.println("Ingresa el tipo del Animal: ");
                    String tipo = teclado.nextLine();

                    System.out.println("Ingresa el tamaño del Animal(cm): ");
                    double tamaño = teclado.nextDouble();

                    System.out.println("Ingresa la edad del Animal(años): ");
                    int edad = teclado.nextInt();
                    teclado.nextLine();

                    Animales animal1 = new Animales(tipo, tamaño, edad);
                    animales[i] = new Animales(tipo, tamaño, edad);
                }

                for (int i=0; i<n; i++){
                    System.out.println("Animales "+(i+1));
                    animales[i].MostrarDatos();
                }

                System.out.println("¿Quieres seguir registrando animales?");
                opcion= teclado.nextLine();
                }
            }
        else System.out.println("Entrada incorrecta");
        }
    }

