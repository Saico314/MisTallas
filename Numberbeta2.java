import java.util.Random;
import java.util.Scanner;

public class Numberbeta2 {

    public static void main(String[] args){

        System.out.println("Bienvenido a las apuestas numericas >:}");
        System.out.println("Que opcion elegiras\n");

            System.out.println("Jugar");
            System.out.println("Salir\n");
            Scanner  eleccion = new Scanner(System.in);
            String option = eleccion.nextLine().toLowerCase();

            if(option.equals("jugar")||option.equals("j")){
                option = "1";

            } else if (option.equals("salir")||option.equals("s")){
                option = "2";

            }else{
                System.out.println("Su eleccion es incorrecta\n");
            }

                switch(option) {
                    case "1":

                        int oportunidades = 3;

                        do{

                            System.out.println("\nBien juguemos :3\nintroduce un numero");

                            while(oportunidades!=0){

                                System.out.println("tienes "+oportunidades+" oprtunidades");

                                Scanner apuesta = new Scanner(System.in);
                                int jugada = apuesta.nextInt();

                                Random tirada = new Random();
                                int numero = tirada.nextInt(10);

                                if (jugada == numero) {

                                    System.out.println("haz ganado");
                                    System.out.println("el numero era:" + numero + "\n");
                                    oportunidades = 0;
                                    break;

                                }else{

                                    System.out.println("\nadivina que, no haz adivinado jejeje");
                                    System.out.println("el numero era "+numero);
                                    oportunidades--;
                                }

                                if(oportunidades == 0) {

                                    System.out.println("tienes "+oportunidades+" oprtunidades");
                                    System.out.println("haz perdido\n");
                                }

                            }
                            System.out.println("seguiras jugando?\n SI o NO\n");
                            Scanner entrada = new Scanner(System.in);
                            String siono = entrada.nextLine().toLowerCase();

                            if(siono.equals("si")||siono.equals("s")){

                                oportunidades = 3;

                            }else if(siono.equals("no")||siono.equals("n"))
                                System.out.println("\nnos vemos ;p");

                        }while(oportunidades != 0);

                        break;

                    case "2":

                        System.out.println("adios");
                        break;
                }





    }
}




