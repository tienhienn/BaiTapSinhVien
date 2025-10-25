public class SinhVien {
    private String maSinhVien;
    private String tenSinhVien;
    private double diemDauVao;

    public SinhVien(String maSinhVien, String tenSinhVien, double diemDauVao) {
        this.maSinhVien = maSinhVien;
        this.tenSinhVien = tenSinhVien;
        this.diemDauVao = diemDauVao;
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getTenSinhVien() {
        return tenSinhVien;
    }

    public void setTenSinhVien(String tenSinhVien) {
        this.tenSinhVien = tenSinhVien;
    }

    public double getDiemDauVao() {
        return diemDauVao;
    }

    public void setDiemDauVao(double diemDauVao) {
        this.diemDauVao = diemDauVao;
    }
}
