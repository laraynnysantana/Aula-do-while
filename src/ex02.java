import java.util.Scanner;

public class ex02 {
    void main(){
        Scanner sc= new Scanner(System.in);

        int senha;
        do {
            IO.println("digite a senha");
            senha = sc.nextInt();
            if (senha != 1234) {
                IO.println(" Acesso negado");
            }
        } while(senha != 1234);
        {
            IO.println(" Acesso permitido");
        }

    }
}
