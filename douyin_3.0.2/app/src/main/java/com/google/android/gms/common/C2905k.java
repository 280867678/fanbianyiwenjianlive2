package com.google.android.gms.common;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.C2793aa;

/* renamed from: com.google.android.gms.common.k */
/* loaded from: classes.dex */
public class C2905k extends DialogFragment {

    /* renamed from: a */
    private Dialog f19631a = null;

    /* renamed from: b */
    private DialogInterface.OnCancelListener f19632b = null;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.f19631a == null) {
            setShowsDialog(false);
        }
        return this.f19631a;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f19632b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    /* renamed from: a */
    public static C2905k m18668a(Dialog dialog) {
        return m18667a(dialog, null);
    }

    /* renamed from: a */
    public static C2905k m18667a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        C2905k kVar = new C2905k();
        Dialog dialog2 = (Dialog) C2793aa.m19049a(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        kVar.f19631a = dialog2;
        if (onCancelListener != null) {
            kVar.f19632b = onCancelListener;
        }
        return kVar;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        super.show(gVar, str);
    }
}
