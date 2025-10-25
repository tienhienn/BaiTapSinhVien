import java.util.*;
import java.text.Collator;

public class DanhSachSinhVien {

    private List<SinhVien> danhSach;

    public DanhSachSinhVien() {
        danhSach = new ArrayList<>();

        danhSach.add(new SinhVien("SV01", "Nguyễn Văn An", 8.5));
        danhSach.add(new SinhVien("SV02", "Trần Thị Bích", 7.2));
        danhSach.add(new SinhVien("SV03", "Lê Hoàng Nam", 9.1));
        danhSach.add(new SinhVien("SV04", "Phạm Thu Hà", 6.8));
        danhSach.add(new SinhVien("SV05", "Võ Minh Quân", 7.9));
        danhSach.add(new SinhVien("SV06", "Nguyễn Thị Lan", 8.7));
        danhSach.add(new SinhVien("SV07", "Đỗ Văn Hùng", 9.3));
        danhSach.add(new SinhVien("SV08", "Bùi Thị Hương", 5.6));
        danhSach.add(new SinhVien("SV09", "Phan Quốc Khánh", 7.5));
        danhSach.add(new SinhVien("SV10", "Hoàng Ngọc Ánh", 8.1));
        danhSach.add(new SinhVien("SV11", "Nguyễn Đức Long", 6.4));
        danhSach.add(new SinhVien("SV12", "Trần Thanh Mai", 7.0));
        danhSach.add(new SinhVien("SV13", "Lê Văn Phúc", 9.5));
        danhSach.add(new SinhVien("SV14", "Phạm Thị Ngọc", 8.8));
        danhSach.add(new SinhVien("SV15", "Võ Hữu Tài", 6.9));
        danhSach.add(new SinhVien("SV16", "Nguyễn Thu Trang", 7.7));
        danhSach.add(new SinhVien("SV17", "Đỗ Huy Hoàng", 8.2));
        danhSach.add(new SinhVien("SV18", "Bùi Minh Anh", 9.0));
        danhSach.add(new SinhVien("SV19", "Phan Thị Yến", 7.8));
        danhSach.add(new SinhVien("SV20", "Hoàng Tuấn Kiệt", 8.9));
    }

    public void inDanhSach() {
        System.out.println("================== DANH SÁCH SINH VIÊN ==================");
        for (SinhVien sv : danhSach) {
            System.out.println("Mã SV: " + sv.getMaSinhVien());
            System.out.println("Tên SV: " + sv.getTenSinhVien());
            System.out.printf("Điểm đầu vào: %.2f\n", sv.getDiemDauVao());
            System.out.println("-------------------------------------------------------");
        }
    }

    public void sapXepTheoTen() {
        Collator collator = Collator.getInstance(new Locale("vi", "VN"));

        Collections.sort(danhSach, new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien sv1, SinhVien sv2) {
                // Lấy phần tên cuối cùng
                String ten1 = sv1.getTenSinhVien().substring(sv1.getTenSinhVien().lastIndexOf(" ") + 1);
                String ten2 = sv2.getTenSinhVien().substring(sv2.getTenSinhVien().lastIndexOf(" ") + 1);

                return collator.compare(ten1, ten2);
            }
        });
    }

    public void timSinhVienDiemCaoNhat() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        double max = danhSach.get(0).getDiemDauVao();
        for (SinhVien sv : danhSach) {
            if (sv.getDiemDauVao() > max) {
                max = sv.getDiemDauVao();
            }
        }

        System.out.printf("\nĐiểm đầu vào cao nhất: %.2f\n", max);
        System.out.println("=== DANH SÁCH SINH VIÊN CÓ ĐIỂM CAO NHẤT ===");

        for (SinhVien sv : danhSach) {
            if (sv.getDiemDauVao() == max) {
                System.out.println("Mã SV: " + sv.getMaSinhVien());
                System.out.println("Tên SV: " + sv.getTenSinhVien());
                System.out.printf("Điểm đầu vào: %.2f\n", sv.getDiemDauVao());
                System.out.println("-------------------------------------------------------");
            }
        }
    }

    public void tinhDiemTrungBinh() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        double tong = 0;
        for (SinhVien sv : danhSach) {
            tong += sv.getDiemDauVao();
        }

        double tb = tong / danhSach.size();
        System.out.println("\n=== ĐIỂM ĐẦU VÀO TRUNG BÌNH ===");
        System.out.printf("Điểm đầu vào trung bình của %d sinh viên là: %.2f\n", danhSach.size(), tb);
        System.out.println("-------------------------------------------------------");
    }

    public void themSinhVienTuBanPhim() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng sinh viên muốn thêm: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhập thông tin sinh viên thứ " + (i + 1) + ":");
            System.out.print("Mã SV: ");
            String ma = sc.nextLine();
            System.out.print("Tên SV: ");
            String ten = sc.nextLine();
            System.out.print("Điểm đầu vào: ");
            double diem = sc.nextDouble();
            sc.nextLine(); // bỏ dòng

            danhSach.add(new SinhVien(ma, ten, diem));
        }

        System.out.println("\nĐã thêm " + n + " sinh viên mới vào danh sách!");
    }
}
