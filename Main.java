import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese el nombre del unicornio: ");
        String nombreUni = scan.nextLine();

        System.out.print("Ingrese el color del unicornio: ");
        String colorUni = scan.nextLine();

        System.out.print("Ingrese el poder del unicornio: ");
        Integer poderUni = scan.nextInt();

        System.out.print("Ingrese la inteligencia del unicornio: ");
        Integer ponyinte = scan.nextInt();

        Unicornio pony = new Pony(nombreUni, colorUni, poderUni, ponyinte);
        pony.actuar();

        scan.close();
    }
}
