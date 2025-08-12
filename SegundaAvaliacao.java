import java.util.Scanner;

public class SegundaAvaliacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a temperatura em celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println("Temperatura em celsius: " + celsius + "°C");
        System.out.println("Temperatura em fahrenheit: " + fahrenheit + "°F");
        System.out.println("Temperatura em lelvin: " + kelvin + "°k");
    }
}
