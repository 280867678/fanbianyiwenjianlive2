package tencent.p302j;

import android.app.Dialog;
import android.os.Bundle;
import tencent.p768y0.DialogFragment;

/* renamed from: tencent.j.o */
/* loaded from: classes.dex */
public class AppCompatDialogFragment extends DialogFragment {
    @Override // tencent.p768y0.DialogFragment
    /* renamed from: a1 */
    public Dialog mo493a1(Bundle bundle) {
        return new AppCompatDialog(m968B(), this.f25975j0);
    }

    @Override // tencent.p768y0.DialogFragment
    /* renamed from: c1 */
    public void mo972c1(Dialog dialog, int i) {
        if (dialog instanceof AppCompatDialog) {
            AppCompatDialog nVar = (AppCompatDialog) dialog;
            if (!(i == 1 || i == 2)) {
                if (i == 3) {
                    dialog.getWindow().addFlags(24);
                } else {
                    return;
                }
            }
            nVar.m7994c(1);
            return;
        }
        super.mo972c1(dialog, i);
    }
}
