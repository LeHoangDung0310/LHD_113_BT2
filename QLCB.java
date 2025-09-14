import java.util.ArrayList;
import java.util.Scanner;

class QLCB {
    private ArrayList<CanBo> danhSach = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Nhập cán bộ mới
    public void nhapCanBo() {
        System.out.println("Chon loai can bo (1: CCong nhan, 2: Ky su, 3: Nhan vien): ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Ho ten: ");
        String hoTen = sc.nextLine();
        System.out.print("Ngay sinh: ");
        String ngaySinh = sc.nextLine();
        System.out.print("Gioi tinh: ");
        String gioiTinh = sc.nextLine();
        System.out.print("Dia chi: ");
        String diaChi = sc.nextLine();

        switch (loai) {
            case 1:
                System.out.print("BBac (1-7): ");
                int bac = Integer.parseInt(sc.nextLine());
                danhSach.add(new CongNhan(hoTen, ngaySinh, gioiTinh, diaChi, bac));
                break;
            case 2:
                System.out.print("Nganh dao tao: ");
                String nganh = sc.nextLine();
                danhSach.add(new KySu(hoTen, ngaySinh, gioiTinh, diaChi, nganh));
                break;
            case 3:
                System.out.print("CCong viec: ");
                String congViec = sc.nextLine();
                danhSach.add(new NhanVien(hoTen, ngaySinh, gioiTinh, diaChi, congViec));
                break;
            default:
                System.out.println("Loai khong hop le!");
        }
    }

    // Tìm kiếm theo họ tên
    public void timKiemTheoHoTen(String ten) {
        for (CanBo cb : danhSach) {
            if (cb.getHoTen().equalsIgnoreCase(ten)) {
                System.out.println("Thong tin can bo tim thay:");
                cb.hienThiThongTin();
                return;
            }
        }
        System.out.println("Khong tim thay can bo co ten: " + ten);
    }

    // Hiển thị toàn bộ danh sách
    public void hienThiTatCa() {
        for (CanBo cb : danhSach) {
            cb.hienThiThongTin();
            System.out.println("--------------------");
        }
    }
}
