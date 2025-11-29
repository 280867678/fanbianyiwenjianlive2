package com.google.android.gms.common;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.b;
import androidx.fragment.app.g;
import com.google.android.gms.common.internal.a0;

/* loaded from: classes.dex */
public class k extends b {
    private Dialog o0 = null;
    private DialogInterface.OnCancelListener p0 = null;

    public static k a(Dialog dialog) {
        return a(dialog, null);
    }

    @Override // androidx.fragment.app.b, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.p0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.b
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.o0 == null) {
            setShowsDialog(false);
        }
        return this.o0;
    }

    @Override // androidx.fragment.app.b
    public void show(g gVar, String str) {
        super.show(gVar, str);
    }

    public static k a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        k kVar = new k();
        Dialog dialog2 = (Dialog) a0.a(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        kVar.o0 = dialog2;
        if (onCancelListener != null) {
            kVar.p0 = onCancelListener;
        }
        return kVar;
    }
}
