import java.util.Scanner;

public class Logic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello World and Hello EBAC");
        System.out.println("Digite o seu nome:");
        String name = scanner.nextLine();
        
        Logic logic = new Logic();
        logic.setName(name);

        int idade = 300;
        double altura = 2.70;
        char sexo = 'M';
        boolean vivo = true;
        long terra = 9559L;

        System.out.printf("\nVocê é o %s\nCom %d anos de idade.\nSua altura é de %.2f\nSeu sexo é %c\nSeu planeta tem %d anos de vida\nE você está vivo? %b\n",
                          name, idade, altura, sexo, terra, vivo);
     }

     public void setName(String name) {
        System.out.println(name);
     }
}