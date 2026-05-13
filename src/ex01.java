import java.util.Scanner;

public class ex01 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int senha;
        do {
            IO.println("Digite a senha ");
            senha = sc.nextInt();
            if (senha != 1234) {
                IO.println("senha incorreta");
            }

        } while (senha != 1234);
        {
            IO.println("senha correta");

        }
    }
}
