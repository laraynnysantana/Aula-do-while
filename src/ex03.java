import java.util.Scanner;

public class ex03 {
    void main(){
        Scanner sc = new Scanner(System.in);
        int num;
        int soma = 0;

        do {
            IO.println("digite um numero");
            num = sc.nextInt();
            soma++;
        }
        while( num != 0);
        IO.println(soma + num);

    }
}
