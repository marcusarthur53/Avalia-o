import java.util.Scanner;
public class avaliação {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        //Entrda das 8 notas
        System.out.print("Digite a 1ªnota: ");
        double n1 = sc.nextDouble();
        System.out.print("Digite a 2ª nota:");
        double n2 = sc.nextDouble();
        System.out.print("Digite a 3ª nota:");
        double n3 = sc.nextDouble();
        System.out.print("Digite a 4ª nota:");
        double n4 = sc.nextDouble();
        System.out.print("Digite a 5ª nota:");
        double n5 = sc.nextByte();
        System.out.print("Digite a 6ª nota:");
        double n6 = sc.nextDouble();
        System.out.print("Digite a 7ª nota:");
        double n7 = sc.nextDouble();
        System.out.print("Digite a 8ª nota:");
        double n8 = sc.nextDouble();

        //Médias bimestrais
        double b1 = (n1 + n2) / 2;
        double b2 = (n3 + n4) / 2;
        double b3 = (n5 + n6) / 2;
        double b4 = (n7 + n8) / 2;

        //Médias semestrais
        double semestre1 = (b1 + b2) / 2;
        double semestre2 = (b3 + b4) / 2;

        //Média final
        double mediafinal = (semestre1 + semestre2);

        //resultados
        System.out.print("1ºBimestre:" + b1);
        System.out.print("2ºBimestre:" + b2);
        System.out.print("1ºSimestre:" + semestre2);
        System.out.print("------");
        System.out.print("3ºBimestre:" + b3);
        System.out.print("4ºBimestre:" + b4);
        System.out.print("2ºSemestre:" + semestre2);
        System.out.print("------");
        System.out.print("Média Final:" + mediafinal);


        sc.close();

    }
}







