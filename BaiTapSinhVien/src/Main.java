import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DanhSachSinhVien ds = new DanhSachSinhVien();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. In danh sách sinh viên");
            System.out.println("2. Sắp xếp theo tên (bảng chữ cái tiếng Việt)");
            System.out.println("3. Tìm sinh viên có điểm đầu vào cao nhất");
            System.out.println("4. Tính điểm đầu vào trung bình");
            System.out.println("5. Thêm sinh viên mới từ bàn phím");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    ds.inDanhSach();
                    break;
                case 2:
                    ds.sapXepTheoTen();
                    System.out.println("Đã sắp xếp theo tên:");
                    ds.inDanhSach();
                    break;
                case 3:
                    ds.timSinhVienDiemCaoNhat();
                    break;
                case 4:
                    ds.tinhDiemTrungBinh();
                    break;
                case 5:
                    ds.themSinhVienTuBanPhim();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}
