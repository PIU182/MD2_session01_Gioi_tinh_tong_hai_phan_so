import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nhập tử số phân số thứ nhất: ");
        int a = Integer.parseInt(input.nextLine());

        System.out.print("Nhập mẫu số phân số thứ nhất: ");
        int b = Integer.parseInt(input.nextLine());

        System.out.print("Nhập tử số phân số thứ hai: ");
        int c = Integer.parseInt(input.nextLine());

        System.out.print("Nhập mẫu số phân số thứ hai: ");
        int d = Integer.parseInt(input.nextLine());

        System.out.printf("Tổng của 2 phân số là: %d/%d", a * d + b * c, b * d);
    }
}
