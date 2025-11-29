package tencent.p028a8;

import android.app.Dialog;
import android.os.Bundle;
import tencent.p302j.AppCompatDialogFragment;

/* renamed from: tencent.a8.e */
/* loaded from: classes.dex */
public class BottomSheetDialogFragment extends AppCompatDialogFragment {
    @Override // tencent.p768y0.DialogFragment
    /* renamed from: Y0 */
    public void mo975Y0() {
        Dialog dialog = this.f25981p0;
        if (dialog instanceof BottomSheetDialog) {
            BottomSheetDialog dVar = (BottomSheetDialog) dialog;
            if (dVar.f5423c == null) {
                dVar.m9906e();
            }
            boolean z = dVar.f5423c.f2050C;
        }
        super.mo975Y0();
    }

    @Override // tencent.p302j.AppCompatDialogFragment, tencent.p768y0.DialogFragment
    /* renamed from: a1 */
    public Dialog mo493a1(Bundle bundle) {
        return new BottomSheetDialog(m968B(), this.f25975j0);
    }
}
