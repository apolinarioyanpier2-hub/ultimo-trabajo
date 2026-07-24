import java.util.Scanner;

public class controldegastossemanal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String gasto;
        double monto, total = 0;
        int opcion;

        do {
            System.out.println("CONTROL DE GASTOS SEMANAL");
            System.out.println("1. Agregar gasto");
            System.out.println("2. Mostrar total");
            System.out.println("3. Salir");
            System.out.print("Ingrese una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese el nombre del gasto: ");
                    gasto = sc.next();

                    System.out.print("Ingrese el monto: ");
                    monto = sc.nextDouble();

                    total = total + monto;

                    System.out.println("Gasto agregado: " + gasto);
                    break;

                case 2:
                    System.out.println("Total de gastos: $" + total);
                    break;

                case 3:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 3 );
    }
}
