package cd;

import android.app.Dialog;
import android.os.Bundle;
import android.support.annotation.RestrictTo;
import android.support.p019v4.app.DialogFragment;

/* renamed from: cd.̗̗̙̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22867 extends DialogFragment {
    @Override // android.support.p019v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new DialogC22868(getContext(), getTheme());
    }

    @Override // android.support.p019v4.app.DialogFragment
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public void setupDialog(Dialog dialog, int i) {
        if (dialog instanceof DialogC22868) {
            DialogC22868 r0 = (DialogC22868) dialog;
            switch (i) {
                case 1:
                case 2:
                    break;
                default:
                    return;
                case 3:
                    dialog.getWindow().addFlags(24);
                    break;
            }
            r0.m73311(1);
            return;
        }
        super.setupDialog(dialog, i);
    }
}
