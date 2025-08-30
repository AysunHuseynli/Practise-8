import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Ededlerin sayini daxil edin: ");
        int a = input.nextInt();
        int sumOdd=0;
        int sumEven=0;
        for (int i = 1; i <= a; i++) {
            Scanner input2 = new Scanner(System.in);
            System.out.print("Ededi daxil et: ");
            int b = input2.nextInt();
            if (b%2==0) {
                sumEven+=b;
            }
            else {
                sumOdd+=b;
            }
        }
        System.out.println("Cutlerin cemi:" + sumEven);
        System.out.println("Teklerin cemi:" + sumOdd);
    }
}