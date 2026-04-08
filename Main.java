import java.util.Scanner;

public class CalculoArea {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha a forma geométrica para calcular a área:");
        System.out.println("1. Retângulo");
        System.out.println("2. Círculo");
        System.out.println("3. Triângulo");
        
        int escolha = scanner.nextInt();

        switch (escolha) {
            case 1:
                System.out.print("Digite a largura do retângulo: ");
                double largura = scanner.nextDouble();
                System.out.print("Digite a altura do retângulo: ");
                double altura = scanner.nextDouble();
                double areaRetangulo = largura * altura;
                System.out.println("A área do retângulo é: " + areaRetangulo);
                break;

            case 2:
                System.out.print("Digite o raio do círculo: ");
                double raio = scanner.nextDouble();
                double areaCirculo = Math.PI * Math.pow(raio, 2);
                System.out.println("A área do círculo é: " + areaCirculo);
                break;

            case 3:
                System.out.print("Digite a base do triângulo: ");
                double base = scanner.nextDouble();
                System.out.print("Digite a altura do triângulo: ");
                double alturaTriangulo = scanner.nextDouble();
                double areaTriangulo = (base * alturaTriangulo) / 2;
                System.out.println("A área do triângulo é: " + areaTriangulo);
                break;

            default:
                System.out.println("Opção inválida.");
        }
        
        scanner.close();
    }
}
        
        
        
    
