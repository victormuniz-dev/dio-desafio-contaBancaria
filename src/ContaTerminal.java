import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Por favor, digite seu nome e sobrenome:");
        String nome = sc.nextLine();

        System.out.println("Digite o número de sua conta:");
        int numero = sc.nextInt();

        System.out.println("O número da sua agência:");
        String agencia = sc.next();

        System.out.println("Digite o seu saldo:");
        float saldo = sc.nextFloat();

        System.out.println("Olá " + nome + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + " e seu saldo R$" + String.format("%.2f", saldo) + " já está disponível para saque");
    }    
    
}
