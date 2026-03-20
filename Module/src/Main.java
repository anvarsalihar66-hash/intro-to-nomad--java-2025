import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
             int X = scanner.nextInt();
             int Y = scanner.nextInt();

             double totalPrice = 0;

             switch (X) {
                 case 1:
                     totalPrice = Y * 4.00;
                     break;
                 case 2:
                     totalPrice = Y * 4.50;
                     break;
                 case 3:
                     totalPrice = Y * 5.00;
                     break;
                 case 4:
                     totalPrice = Y * 2.00;
                     break;
                 case 5:
                     totalPrice = Y * 1.50;
                     break;
                 default:
                     System.out.println("Введён неверный код товара");
                     break;
             }
             System.out.printf("Total: R$ %.2f\n" , totalPrice);
             scanner.close();
    }
}