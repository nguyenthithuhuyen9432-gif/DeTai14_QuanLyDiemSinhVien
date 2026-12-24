public class GradeEditAction {
    public final String maSV;
    public final double oldToan;
    public final double oldLapTrinh;
    public final double oldCTDL;

    public GradeEditAction(SinhVien sv) {
        this.maSV = sv.getMaSV();
        this.oldToan = sv.getDiemToan();
        this.oldLapTrinh = sv.getDiemLapTrinh();
        this.oldCTDL = sv.getDiemCTDL();
    }
}
