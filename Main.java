import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QLCB ql = new QLCB();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("----- MENU -----");
            System.out.println("1. Nhap can bo moi");
            System.out.println("2. TTim kiem theo ho ten");
            System.out.println("3. Hien thi tat ca");
            System.out.println("4. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    ql.nhapCanBo();
                    break;
                case 2:
                    System.out.print("Nhap ho ten can tim: ");
                    String ten = sc.nextLine();
                    ql.timKiemTheoHoTen(ten);
                    break;
                case 3:
                    ql.hienThiTatCa();
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Chon sai!");
            }
        }
    }
}
