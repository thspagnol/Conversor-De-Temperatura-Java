package br.com.conversor.ui;

import java.util.Scanner;
import br.com.conversor.model.Temperatura;

public class Main {
    
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Conversor de Temperatura ---");
            System.out.println("1. Converter de Celsius");
            System.out.println("2. Converter de Fahrenheit");
            System.out.println("3. Converter de Kelvin");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();

            if (opcao == 4) {
                System.out.println("Obrighado por usar o conversor. Até logo!");
                break;
            }

            System.out.println("Digite o valor da temperatura: ");
            double valor = scanner.nextDouble();

            Temperatura temp;

            switch (opcao) {
                case 1: 
                    temp = Temperatura.fromCelsius(valor);
                    System.out.println("Resultado:");
                    System.out.printf(" -> Fahrenheit: %.2f °F\n", temp.getFahrenheit());
                    System.out.printf(" -> Kelvin: %.2f K\n", temp.getKelvin());
                    break;
                case 2: 
                    temp = Temperatura.fromFahrenheit(valor);
                    System.out.println("Resultado:");
                    System.out.printf(" -> Celsius: %.2f °C\n", temp.getCelsius());
                    System.out.printf(" -> Kelvin: %.2f K\n", temp.getKelvin());
                    break;
                case 3: 
                    temp = Temperatura.fromKelvin(valor);
                    System.out.println("Resultado:");
                    System.out.printf(" -> Celsius: %.2f °C\n", temp.getCelsius());
                    System.out.printf(" -> Fahrenheit: %.2f °F\n", temp.getFahrenheit());
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }

        scanner.close();
    }
}