import java.util.Scanner;

public class media {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double n1, n2, media;
        System.out.println("Digita o primeiro numero ai: ");
        n1 = leitor.nextDouble();
        System.out.println("Digita o segundo numero ai: ");
        n2 = leitor.nextDouble();
        media = (n1 + n2)/2;
        System.out.println("Média dos dois números é: " + media);

    }
}