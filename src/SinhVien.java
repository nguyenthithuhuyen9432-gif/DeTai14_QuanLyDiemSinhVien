public class SinhVien {
    private String maSV;
    private String hoTen;
    private String lop;
    private double diemToan;
    private double diemLapTrinh;
    private double diemCTDL;

    public SinhVien(String maSV, String hoTen, String lop, double diemToan, double diemLapTrinh, double diemCTDL) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.lop = lop;
        this.diemToan = diemToan;
        this.diemLapTrinh = diemLapTrinh;
        this.diemCTDL = diemCTDL;
    }

    public SinhVien(SinhVien other) {
        this.maSV = other.maSV;
        this.hoTen = other.hoTen;
        this.lop = other.lop;
        this.diemToan = other.diemToan;
        this.diemLapTrinh = other.diemLapTrinh;
        this.diemCTDL = other.diemCTDL;
    }

    private double quyDoiThang4(double diem10) {
        if (diem10 >= 9.0) return 4.0;      // A+
        else if (diem10 >= 8.5) return 3.7; // A
        else if (diem10 >= 8.0) return 3.5; // B+
        else if (diem10 >= 7.0) return 3.0; // B
        else if (diem10 >= 6.5) return 2.5; // C+
        else if (diem10 >= 5.5) return 2.0; // C
        else if (diem10 >= 5.0) return 1.5; // D+
        else return 0.0;
    }

    public double tinhGPA() {
        double gToan = quyDoiThang4(diemToan);
        double gLapTrinh = quyDoiThang4(diemLapTrinh);
        double gCTDL = quyDoiThang4(diemCTDL);

        double gpa = (gToan * 3 + gLapTrinh * 4 + gCTDL * 3) / 10.0;
        return Math.round(gpa * 100.0) / 100.0;
    }

    public String xepLoai() {
        double gpa = tinhGPA();
        if (gpa >= 3.6) return "Xuat sac";
        if (gpa >= 3.2) return "Gioi";
        if (gpa >= 2.5) return "Kha";
        if (gpa >= 2.0) return "Trung binh";
        return "Canh bao hoc vu";
    }

    public boolean isCanhBaoHocVu() {
        return tinhGPA() < 2.0;
    }

    public String getMaSV() { return maSV; }
    public String getHoTen() { return hoTen; }
    public String getLop() { return lop; }
    public double getDiemToan() { return diemToan; }
    public double getDiemLapTrinh() { return diemLapTrinh; }
    public double getDiemCTDL() { return diemCTDL; }

    public void setDiemToan(double diemToan) { this.diemToan = diemToan; }
    public void setDiemLapTrinh(double diemLapTrinh) { this.diemLapTrinh = diemLapTrinh; }
    public void setDiemCTDL(double diemCTDL) { this.diemCTDL = diemCTDL; }

    public String toCSV() {
        return String.format("%s,%s,%s,%.2f,%.2f,%.2f", maSV, hoTen, lop, diemToan, diemLapTrinh, diemCTDL);
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-22s | %-10s | Toan: %5.2f | LT: %5.2f | CTDL: %5.2f | GPA: %4.2f | %s",
                maSV, hoTen, lop, diemToan, diemLapTrinh, diemCTDL, tinhGPA(), xepLoai());
    }
}
