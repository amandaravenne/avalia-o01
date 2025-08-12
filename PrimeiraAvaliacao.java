import java.util.Scanner;

public class PrimeiraAvaliacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.print("Nota1");
        double nota1 = scanner.nextDouble();

        System.out.print("Nota2");
        double nota2 = scanner.nextDouble();

         System.out.print("Nota 3");
         double nota3 = scanner.nextDouble();

         System.out.print("Nota 4");
         double nota4 = scanner.nextDouble();

         System.out.print("Nota 5");
         double nota5 = scanner.nextDouble();

         System.out.print("Nota 6");
         double nota6 = scanner.nextDouble();

         System.out.print("Nota 7");
         double nota7 = scanner.nextDouble();

         System.out.print("Nota 8");
         double nota8 = scanner.nextDouble();

         double Bimestre1 = (nota1 + nota2)/2;
         double Bimestre2 = (nota3 + nota4)/2;
         double Bimestre3 = (nota5 + nota6)/2;
         double Bimestre4 = (nota7 + nota8)/2;

         double semestre1 = (Bimestre1 + Bimestre2)/2;
         double semestre2 = (Bimestre3 + Bimestre4)/2;

         double mediaFinal = (semestre1 + semestre2) /2;

         System.out.println("----------RESULTADO--------------");
         System.out.println("Nota do 1° Bimestre:" + Bimestre1);
         System.out.println("Nota do 2° Bimestre:" + Bimestre2);
         System.out.println("Nota do 1° Semestre:" + semestre1);
         System.out.println("--------------------------------");
         System.out.println("Nota do 3° Bimestre:" + Bimestre3);
         System.out.println("Nota do 4° Bimestre:" + Bimestre4);
         System.out.println("Nota do 2° Semestre:" + semestre2);
         System.out.println("--------------------------------");
         System.out.println("O resultado final:" + mediaFinal);











    }
}
