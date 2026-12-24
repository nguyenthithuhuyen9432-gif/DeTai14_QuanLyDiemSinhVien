public class SearchAlgorithms {
    public static SinhVien linearSearch(MyArrayList<SinhVien> list, String maSV) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getMaSV().equals(maSV)) {
                return list.get(i);
            }
        }
        return null;
    }

    // Yeu cau list da duoc sap xep tang dan theo maSV
    public static SinhVien binarySearch(MyArrayList<SinhVien> sortedList, String maSV) {
        int left = 0;
        int right = sortedList.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = sortedList.get(mid).getMaSV().compareTo(maSV);
            if (cmp == 0) return sortedList.get(mid);
            if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }
}
