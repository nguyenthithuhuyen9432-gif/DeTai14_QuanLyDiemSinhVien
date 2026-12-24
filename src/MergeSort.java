import java.util.Comparator;

public class MergeSort {
    public static void sort(MyArrayList<SinhVien> list, Comparator<SinhVien> comparator) {
        if (list == null || list.size() <= 1) return;
        SinhVien[] aux = new SinhVien[list.size()];
        mergeSort(list, aux, 0, list.size() - 1, comparator);
    }

    private static void mergeSort(MyArrayList<SinhVien> list, SinhVien[] aux, int left, int right, Comparator<SinhVien> comp) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(list, aux, left, mid, comp);
        mergeSort(list, aux, mid + 1, right, comp);
        merge(list, aux, left, mid, right, comp);
    }

    private static void merge(MyArrayList<SinhVien> list, SinhVien[] aux, int left, int mid, int right, Comparator<SinhVien> comp) {
        for (int k = left; k <= right; k++) {
            aux[k] = list.get(k);
        }
        int i = left;
        int j = mid + 1;
        for (int k = left; k <= right; k++) {
            if (i > mid) {
                list.set(k, aux[j++]);
            } else if (j > right) {
                list.set(k, aux[i++]);
            } else if (comp.compare(aux[i], aux[j]) <= 0) {
                // <= 0 giu nguyen thu tu tuong doi 
                list.set(k, aux[i++]);
            } else {
                list.set(k, aux[j++]);
            }
        }
    }

    public static Comparator<SinhVien> theoGPAGiamDan() {
        return (a, b) -> {
            int cmp = Double.compare(b.tinhGPA(), a.tinhGPA());
            if (cmp != 0) return cmp;
            return a.getMaSV().compareTo(b.getMaSV());
        };
    }

    public static Comparator<SinhVien> theoMaSVTangDan() {
        return Comparator.comparing(SinhVien::getMaSV);
    }

    private static String tachTen(String hoTen) {
        if (hoTen == null) return "";
        String trimmed = hoTen.trim();
        int lastSpace = trimmed.lastIndexOf(' ');
        return (lastSpace == -1) ? trimmed : trimmed.substring(lastSpace + 1);
    }

    public static Comparator<SinhVien> theoTenTangDan() {
        return (a, b) -> {
            // So sanh theo ten
            int cmpTen = tachTen(a.getHoTen()).compareToIgnoreCase(tachTen(b.getHoTen()));
            if (cmpTen != 0) return cmpTen;

            // Trung ten thi so sanh ho va ten dem
            int cmpHoTen = a.getHoTen().compareToIgnoreCase(b.getHoTen());
            if (cmpHoTen != 0) return cmpHoTen;

            // Trung het thi so sanh gpa (gpa cao hon thi dung truoc)
            return Double.compare(b.tinhGPA(), a.tinhGPA());
        };
    }

}
