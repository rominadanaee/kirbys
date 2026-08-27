import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        mostrar_menu();
    }
    
    static void mostrar_menu(){
        String opcion_menu;
        boolean mantener = true;
        
        Kirby kirby_ingresado = new Kirby();

        Scanner kibi = new Scanner(System.in);

        while (mantener) {

            System.out.println("1. insertar nuevo kirby");
            System.out.println("2. que kirbys hay");
            System.out.println("3. eliminar kirby");
            System.out.println("4. salir");

            opcion_menu = kibi.nextLine();

            switch (opcion_menu) {
                case "1":

        


                    
                    break;
            
                default:
                    break;
            }
        }
    }
}
