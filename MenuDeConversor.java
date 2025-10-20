import java.util.Scanner;

public class MenuDeConversor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("=== CALCULADORA ===");
            System.out.println("1) Celsius → Fahrenheit");
            System.out.println("2) Fahrenheit → Celsius");
            System.out.println("3) Km → Milhas");
            System.out.println("4) Milhas → Km");
            System.out.println("0) Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Digite a temperatura em °C: ");
                double celsius = sc.nextDouble();
                sc.nextLine();
                double fahrenheit = celsius * 1.8 + 32;
                System.out.println("Resultado: " + fahrenheit + " °F");
            } 
            else if (opcao == 2) {
                System.out.print("Digite a temperatura em °F: ");
                double fahrenheit = sc.nextDouble();
                 sc.nextLine();
                double celsius = (fahrenheit - 32) / 1.8;
                System.out.println("Resultado: " + celsius + " °C");
            } 
            else if (opcao == 3) {
                System.out.print("Digite a distância em Km: ");
                double km = sc.nextDouble();
                sc.nextLine();
                double milhas = km / 1.609;
                System.out.println("Resultado: " + milhas + " milhas");
            } 
            else if (opcao == 4) {
                System.out.print("Digite a distância em milhas: ");
                double milhas = sc.nextDouble();
                sc.nextLine();
                double km = milhas * 1.609;
                System.out.println("Resultado: " + km + " Km");
            } 
            else if (opcao == 0) {
                System.out.println("Saindo...");
            } 
            else {
                System.out.println("Opção inválida!");
            }
        }

    sc.close();
    System.out.println("Programa encerrado com sucesso!");
    }
}