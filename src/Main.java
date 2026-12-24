import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        String defaultFile = "data/sinhvien_mau.csv";

        try {
            manager.docFileCSV(defaultFile);
            System.out.println("Da tai du lieu mau tu " + defaultFile);
        } catch (Exception e) {
            System.out.println("Chua tai duoc file mac dinh: " + e.getMessage());
        }

        while (true) {
            System.out.println("---------------- QUAN LY DIEM SINH VIEN (DE TAI 14) ----------------");
            System.out.println("1. Hien thi danh sach sinh vien");
            System.out.println("2. Them sinh vien moi");
            System.out.println("3. Tim sinh vien theo MSSV (Bang bam O(1) & Nhi phan O(log n))");
            System.out.println("4. Sap xep bang Merge Sort (1: GPA giam dan | 2: Ten A-Z | 3: MSSV)");
            System.out.println("5. Sua diem sinh vien");
            System.out.println("6. Hoan tac (Undo) thao tac sua diem gan nhat");
            System.out.println("7. Thong ke ket qua theo lop");
            System.out.println("8. Loc danh sach sinh vien canh bao hoc vu (GPA < 2.0)");
            System.out.println("9. Xuat bao cao ra file CSV");
            System.out.println("10. Do thuc nghiem toc do tim kiem voi 100.000 sinh vien");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Vui long nhap so hop le!");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.hienThiDanhSach(Integer.MAX_VALUE);
                    break;
                case 2:
                    System.out.print("Nhap MSSV: "); String ma = sc.nextLine().trim();
                    System.out.print("Nhap Ho ten: "); String ten = sc.nextLine().trim();
                    System.out.print("Nhap Lop: "); String lop = sc.nextLine().trim();
                    System.out.print("Diem Toan: "); double d1 = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Diem Lap trinh: "); double d2 = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Diem CTDL: "); double d3 = Double.parseDouble(sc.nextLine().trim());
                    if (manager.themSinhVien(new SinhVien(ma, ten, lop, d1, d2, d3))) {
                        System.out.println("Them thanh cong!");
                    } else {
                        System.out.println("Loi: MSSV da ton tai!");
                    }
                    break;
                case 3:
                    System.out.print("Nhap MSSV can tim: ");
                    String findId = sc.nextLine().trim();
                    long t1 = System.nanoTime();
                    SinhVien svHash = manager.timTheoMaBangBam(findId);
                    long t2 = System.nanoTime();
                    SinhVien svBin = manager.timTheoMaNhiPhan(findId);
                    long t3 = System.nanoTime();
                    if (svHash != null) {
                        System.out.println("Ket qua: " + svHash);
                        System.out.printf("Thoi gian Bang bam: %d ns | Nhi phan (gom sort): %d ns%n", (t2 - t1), (t3 - t2));
                    } else {
                        System.out.println("Khong tim thay sinh vien co ma " + findId);
                    }
                    break;
                case 4:
                    System.out.print("Chon tieu chi (1-GPA, 2-Ten, 3-MSSV): ");
                    int scChoice = Integer.parseInt(sc.nextLine().trim());
                    if (scChoice == 1) manager.sapXepTheoGPA();
                    else if (scChoice == 2) manager.sapXepTheoTen();
                    else manager.sapXepTheoMaSV();
                    System.out.println("Da sap xep xong!");
                    manager.hienThiDanhSach(20);
                    break;
                case 5:
                    System.out.print("Nhap MSSV can sua diem: ");
                    String editId = sc.nextLine().trim();
                    System.out.print("Diem Toan moi: "); double nd1 = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Diem Lap trinh moi: "); double nd2 = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Diem CTDL moi: "); double nd3 = Double.parseDouble(sc.nextLine().trim());
                    if (manager.suaDiem(editId, nd1, nd2, nd3)) {
                        System.out.println("Cap nhat diem thanh cong (da luu lich su Undo)!");
                    } else {
                        System.out.println("Khong tim thay MSSV!");
                    }
                    break;
                case 6:
                    if (manager.undoSuaDiem()) {
                        System.out.println("Da hoan tac thao tac sua diem gan nhat!");
                    } else {
                        System.out.println("Khong co thao tac nao de hoan tac!");
                    }
                    break;
                case 7:
                    System.out.print("Nhap ten lop (VD: 251101): ");
                    manager.thongKeTheoLop(sc.nextLine().trim());
                    break;
                case 8:
                    manager.locCanhBaoHocVu();
                    break;
                case 9:
                    try {
                        manager.xuatBaoCaoCSV("data/baocao_xeploai.csv");
                        System.out.println("Da xuat file data/baocao_xeploai.csv thanh cong!");
                    } catch (Exception e) {
                        System.out.println("Loi xuat file: " + e.getMessage());
                    }
                    break;
                case 10:
                    manager.chayThucNghiem100k();
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh.");
                    sc.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
