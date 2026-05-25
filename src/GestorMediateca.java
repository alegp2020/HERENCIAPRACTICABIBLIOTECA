import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class GestorMediateca {
    public static void main(String[] args) {
        ArrayList<itemBiblioteca>listaBoiblioteca = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion ;
        do{
            System.out.println("----MENU PRINCIPAL----");
            System.out.println("1. MOSTRAR CATALOGO");
            System.out.println("2. AÑADIR NUEVO ITEM");
            System.out.println("3. MODIFICAR TITULO");
            System.out.println("4. PRESTAR ITEM");
            System.out.println("DEVOLVER ITEM ");
            System.out.println("0. SALIR");
            opcion = sc.nextInt();
            switch(opcion){
                case 1:

            }
        }
    }

}