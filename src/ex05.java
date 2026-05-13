import java.util.Scanner;

public class ex05 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            IO.println("escolha as opções");
            IO.println(" 1- olá");
            IO.println(" 2- mostrar uma mensagem");
            IO.println(" 3- sair");
            opcao = sc.nextInt();
            if (opcao == 1) {
                IO.println(" olá ");

            }else if (opcao ==2){
                IO.println(" FIAMA É A MiNHA PROFESSORA PREFERIDA!!!");

            }
        } while (opcao != 3);
        IO.println(" sair");
    }
}
