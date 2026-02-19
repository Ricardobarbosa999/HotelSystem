import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Hotel hotel = new Hotel();
        boolean parar = true;
        int numero;


        while (parar){
            System.out.println("===========================");
            System.out.println("      SISTEMA DE HOTEL     ");
            System.out.println("===========================");

            System.out.println("[1] - Cadastrar Quarto");
            System.out.println("[2] - Listar Quarto");
            System.out.println("[3] - Reservar Quarto");
            System.out.println("[4] - Cancelar Reverva");
            System.out.println("[0] - Sair");
            System.out.println("Digite a opção que deseja escoher: ");

            int opcao = scan.nextInt();


            switch (opcao){
                case 1 -> {
                    System.out.println("Digite o número do quarto: ");
                    numero = scan.nextInt();
                    System.out.println("Escolha o tipo do quarto: ");

                    System.out.println("Escolha o tipo do quarto: ");
                    System.out.println("[1] - Simples");
                    System.out.println("[2] - Duplo");
                    System.out.println("[3] - Luxo");

                    int tipoOpcao = scan.nextInt();
                    String tipo = "";

                    if(tipoOpcao == 1 ){
                        tipo = "Simples";
                    } else if (tipoOpcao == 2 ) {
                        tipo = "Duplo";
                    }else if (tipoOpcao == 3){
                        tipo = "Luxo";
                    }else {
                        System.out.println("Tipo inválido");
                        System.out.println("Tente novamente o cadastro");
                        continue;
                    }
                    Quarto q = new Quarto(numero, tipo);
                    hotel.adicionarQuartos(q);
                }
                case 2 -> hotel.listarQuarto();

                case 3 -> {
                    System.out.println("Digite o numero do quarto: ");
                    numero = scan.nextInt();
                    hotel.reservarQuarto(numero);
                }
                case 4 -> {
                    System.out.println("Digite o numero do quarto: ");
                    numero = scan.nextInt();
                    hotel.cancelarReserva(numero);
                }


                case 0 -> System.out.println("Programa finalizando...");
            }

        }

    }
};