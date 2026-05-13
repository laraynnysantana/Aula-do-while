import java.util.Scanner;

    void main(){
        Scanner sc= new Scanner(System.in);

        int senha;
        do {
            IO.println("digite o numero secreto");
            senha = sc.nextInt();
            if (senha != 7) {
                IO.println(" de outro palpite");
            }
        } while(senha != 7);
        {
            IO.println(" parabéns você acertou");
        }

    }

