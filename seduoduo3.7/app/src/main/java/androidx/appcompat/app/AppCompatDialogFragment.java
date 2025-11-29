package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

/* loaded from: classes.dex */
public class AppCompatDialogFragment extends DialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    /* renamed from: a */
    public void mo38829a(@NonNull Dialog dialog, int i) {
        if (dialog instanceof AppCompatDialog) {
            AppCompatDialog appCompatDialog = (AppCompatDialog) dialog;
            if (!(i == 1 || i == 2)) {
                if (i == 3) {
                    dialog.getWindow().addFlags(24);
                } else {
                    return;
                }
            }
            appCompatDialog.m42565a(1);
            return;
        }
        super.mo38829a(dialog, i);
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* renamed from: n */
    public Dialog mo363n(@Nullable Bundle bundle) {
        return new AppCompatDialog(m38707l(), m38832La());
    }
}
