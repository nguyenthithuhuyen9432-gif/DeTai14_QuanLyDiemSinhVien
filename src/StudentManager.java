import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class StudentManager {
    private MyArrayList<SinhVien> danhSach;
    private MyHashTable bangBam;
    private MyStack<GradeEditAction> lichSuSua;

    public StudentManager() {
        this.danhSach = new MyArrayList<>();
        this.bangBam = new MyHashTable(1024);
        this.lichSuSua = new MyStack<>();
    }

    public boolean themSinhVien(SinhVien sv) {
        if (bangBam.get(sv.getMaSV()) != null) return false;
        danhSach.add(sv);
        bangBam.put(sv.getMaSV(), sv);
        return true;
    }

    public SinhVien timTheoMaBangBam(String maSV) {
        return bangBam.get(maSV);
    }

    public SinhVien timTheoMaNhiPhan(String maSV) {
        MyArrayList<SinhVien> temp = danhSach.copy();
        MergeSort.sort(temp, MergeSort.theoMaSVTangDan());
        return SearchAlgorithms.binarySearch(temp, maSV);
    }

    public boolean suaDiem(String maSV, double toan, double lt, double ctdl) {
        SinhVien sv = bangBam.get(maSV);
        if (sv == null) return false;
        lichSuSua.push(new GradeEditAction(sv));
        sv.setDiemToan(toan);
        sv.setDiemLapTrinh(lt);
        sv.setDiemCTDL(ctdl);
        return true;
    }

    public boolean undoSuaDiem() {
        if (lichSuSua.isEmpty()) return false;
        GradeEditAction act = lichSuSua.pop();
        SinhVien sv = bangBam.get(act.maSV);
        if (sv != null) {
            sv.setDiemToan(act.oldToan);
            sv.setDiemLapTrinh(act.oldLapTrinh);
            sv.setDiemCTDL(act.oldCTDL);
            return true;
        }
        return false;
    }

    public void docFileCSV(String filePath) throws IOException {
        danhSach.clear();
        bangBam = new MyHashTable(1024);
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
            String line = br.readLine(); // Bo qua header
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    SinhVien sv = new SinhVien(
                            parts[0].trim(),
                            parts[1].trim(),
                            parts[2].trim(),
                            Double.parseDouble(parts[3].trim()),
                            Double.parseDouble(parts[4].trim()),
                            Double.parseDouble(parts[5].trim())
                    );
                    themSinhVien(sv);
                }
            }
        }
    }

    public void xuatBaoCaoCSV(String filePath) throws IOException {
        try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {
            pw.println("MaSV,HoTen,Lop,DiemToan,DiemLapTrinh,DiemCTDL,GPA,XepLoai");
            for (int i = 0; i < danhSach.size(); i++) {
                SinhVien sv = danhSach.get(i);
                pw.printf("%s,%.2f,%s%n", sv.toCSV(), sv.tinhGPA(), sv.xepLoai());
            }
        }
    }

    public void sapXepTheoGPA() {
        MergeSort.sort(danhSach, MergeSort.theoGPAGiamDan());
    }

    public void sapXepTheoTen() {
        MergeSort.sort(danhSach, MergeSort.theoTenTangDan());
    }

    public void sapXepTheoMaSV() {
        MergeSort.sort(danhSach, MergeSort.theoMaSVTangDan());
    }

    public void hienThiDanhSach(int limit) {
        int count = Math.min(limit, danhSach.size());
        for (int i = 0; i < count; i++) {
            System.out.printf("%3d. %s%n", (i + 1), danhSach.get(i));
        }
    }

    public void thongKeTheoLop(String tenLop) {
        int tong = 0, xuatSac = 0, gioi = 0, kha = 0, tb = 0, canhBao = 0;
        double tongGPA = 0;
        for (int i = 0; i < danhSach.size(); i++) {
            SinhVien sv = danhSach.get(i);
            if (sv.getLop().equalsIgnoreCase(tenLop)) {
                tong++;
                double gpa = sv.tinhGPA();
                tongGPA += gpa;
                if (gpa >= 3.6) xuatSac++;
                else if (gpa >= 3.2) gioi++;
                else if (gpa >= 2.5) kha++;
                else if (gpa >= 2.0) tb++;
                else canhBao++;
            }
        }
        if (tong == 0) {
            System.out.println("Khong tim thay sinh vien thuoc lop: " + tenLop);
            return;
        }
        System.out.println("--- THONG KE LOP " + tenLop + " ---");
        System.out.println("Tong so sinh vien: " + tong);
        System.out.printf("GPA trung binh lop: %.2f%n", tongGPA / tong);
        System.out.printf("Xuat sac: %d | Gioi: %d | Kha: %d | Trung binh: %d | Canh bao hoc vu: %d%n",
                xuatSac, gioi, kha, tb, canhBao);
    }

    public void locCanhBaoHocVu() {
        System.out.println("--- DANH SACH SINH VIEN CANH BAO HOC VU (GPA < 2.0) ---");
        int count = 0;
        for (int i = 0; i < danhSach.size(); i++) {
            SinhVien sv = danhSach.get(i);
            if (sv.isCanhBaoHocVu()) {
                count++;
                System.out.printf("%3d. %s%n", count, sv);
            }
        }
        System.out.println("Tong so sinh vien canh bao: " + count);
    }

    //So sanh hieu nang tim kiem tren 100.000 sinh vien
    public void chayThucNghiem100k() {
        int N = 100_000;
        int Q = 10_000; // 10.000 truy van ngau nhien
        System.out.println("--- DO THUC NGHIEM TIM KIEM TREN " + N + " SINH VIEN (" + Q + " TRUY VAN) ---");

        MyArrayList<SinhVien> list100k = new MyArrayList<>(N);
        MyHashTable hash100k = new MyHashTable(N * 2);
        Random rand = new Random(42);
        String[] ho = {"Nguyen", "Tran", "Le", "Pham", "Hoang", "Huynh", "Phan", "Vu", "Vo", "Dang"};
        String[] dem = {"Van", "Thi", "Minh", "Quoc", "Thanh", "Ngoc", "Gia", "Anh", "Duc", "Xuan"};
        String[] ten = {"An", "Binh", "Cuong", "Dung", "Hieu", "Khang", "Linh", "Mai", "Nam", "Phuc"};

        for (int i = 0; i < N; i++) {
            String ma = String.format("2511%06d", i);
            String fullName = ho[rand.nextInt(ho.length)] + " " + dem[rand.nextInt(dem.length)] + " " + ten[rand.nextInt(ten.length)];
            String lop = "25110" + (1 + rand.nextInt(5));
            double t = Math.round((2.0 + rand.nextDouble() * 8.0) * 100.0) / 100.0;
            double l = Math.round((2.0 + rand.nextDouble() * 8.0) * 100.0) / 100.0;
            double c = Math.round((2.0 + rand.nextDouble() * 8.0) * 100.0) / 100.0;
            SinhVien sv = new SinhVien(ma, fullName, lop, t, l, c);
            list100k.add(sv);
            hash100k.put(ma, sv);
        }

        String[] queries = new String[Q];
        for (int i = 0; i < Q; i++) {
            queries[i] = String.format("2511%06d", rand.nextInt(N));
        }

        // 1. Tim tuan tu O(n)
        long t1 = System.nanoTime();
        for (String q : queries) {
            SearchAlgorithms.linearSearch(list100k, q);
        }
        long t2 = System.nanoTime();

        // 2. Sap xep MergeSort + Tim nhi phan O(log n)
        long tSortStart = System.nanoTime();
        MergeSort.sort(list100k, MergeSort.theoMaSVTangDan());
        long tSortEnd = System.nanoTime();

        long t3 = System.nanoTime();
        for (String q : queries) {
            SearchAlgorithms.binarySearch(list100k, q);
        }
        long t4 = System.nanoTime();

        // 3. Tim bang Bam O(1)
        long t5 = System.nanoTime();
        for (String q : queries) {
            hash100k.get(q);
        }
        long t6 = System.nanoTime();

        System.out.printf("1. Tim kiem tuan tu O(n)     : %8.2f ms%n", (t2 - t1) / 1e6);
        System.out.printf("2. Sap xep MergeSort O(nlogn): %8.2f ms%n", (tSortEnd - tSortStart) / 1e6);
        System.out.printf("3. Tim kiem nhi phan O(log n): %8.2f ms%n", (t4 - t3) / 1e6);
        System.out.printf("4. Tim kiem Bang bam O(1)    : %8.2f ms%n", (t6 - t5) / 1e6);
    }
}
