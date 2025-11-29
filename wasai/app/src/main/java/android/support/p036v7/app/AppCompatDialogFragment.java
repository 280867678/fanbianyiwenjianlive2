package android.support.p036v7.app;

import android.app.Dialog;
import android.os.Bundle;
import android.support.p025v4.app.DialogFragment;

/* renamed from: android.support.v7.app.AppCompatDialogFragment */
/* loaded from: classes.dex */
public class AppCompatDialogFragment extends DialogFragment {
    @Override // android.support.p025v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new AppCompatDialog(getContext(), getTheme());
    }

    @Override // android.support.p025v4.app.DialogFragment
    public void setupDialog(Dialog dialog, int i) {
        if (dialog instanceof AppCompatDialog) {
            AppCompatDialog gVar = (AppCompatDialog) dialog;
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
            gVar.m23248a(1);
            return;
        }
        super.setupDialog(dialog, i);
    }
}
