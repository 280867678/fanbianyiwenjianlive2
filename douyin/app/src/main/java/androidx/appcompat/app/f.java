package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.b;

/* compiled from: AppCompatDialogFragment.java */
/* loaded from: classes.dex */
public class f extends b {
    @Override // androidx.fragment.app.b
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        return new e(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.b
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setupDialog(@NonNull Dialog dialog, int i) {
        if (dialog instanceof e) {
            e eVar = (e) dialog;
            if (!(i == 1 || i == 2)) {
                if (i == 3) {
                    dialog.getWindow().addFlags(24);
                } else {
                    return;
                }
            }
            eVar.a(1);
            return;
        }
        super.setupDialog(dialog, i);
    }
}
