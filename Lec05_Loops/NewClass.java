import java.util.Random;
import java.util.Scanner;

public class NewClass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int soLanSai = 0;
        int tongDiem = 0;

        while (soLanSai < 3) {
            int soLuongSoHang = random.nextInt(4) + 2;
            int tong = 0;

            System.out.print("Tinh: ");

            for (int i = 0; i < soLuongSoHang; i++) {
                int soHang = random.nextInt(10) + 1;
                tong += soHang;

                System.out.print(soHang);
                if (i < soLuongSoHang - 1) {
                    System.out.print(" + ");
                }
            }

            System.out.print(" = ");
            int ketQua = sc.nextInt();

            if (ketQua == tong) {
                System.out.println("Dung roi!");
                tongDiem++;
            } else {
                soLanSai++;
                System.out.println("Sai roi! Dap an dung la: " + tong);
                System.out.println("So lan sai hien tai: " + soLanSai + "/3");
            }
            System.out.println("------------------------");
        }

        System.out.println("Game Over! Tong diem cua ban: " + tongDiem);
    }
}
