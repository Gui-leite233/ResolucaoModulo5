import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // boas vindas
        System.out.println("Seja bem vindo!");
        System.out.println("Vou pedir que insira alguns dados...");

        //lógica
        Scanner in = new Scanner(System.in);

        System.out.println("Nome completo: ");
        String nome = in.nextLine();

        System.out.println("Agora o CPF: ");
        long cpf = in.nextLong();

        System.out.println("Agora Idade: ");
        byte idade = in.nextByte();

        System.out.println("Agora peso: ");
        float peso = in.nextFloat();

        System.out.println("Agora altura: ");
        double altura = in.nextDouble();

        //para limpar o buffer do in
        in.nextLine();

        System.out.println("E por fim, estado civil: ");
        String estadoCivil = in.nextLine();
        in.close();

        //Devolutiva dos dados
        System.out.println("O nome digitado foi: " + nome);
        System.out.println("O CPF digitado foi: " + cpf);
        System.out.println("A idade digitada foi: " + idade);
        System.out.println("O peso digitado foi: " + peso);
        System.out.println("A altura digitada foi: " + altura);
        System.out.println("O estado civil digitado foi: " + estadoCivil);

    }
}