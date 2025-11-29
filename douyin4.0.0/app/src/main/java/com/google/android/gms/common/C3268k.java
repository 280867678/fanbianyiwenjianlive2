package com.google.android.gms.common;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.C3156aa;

/* renamed from: com.google.android.gms.common.k */
/* loaded from: classes.dex */
public class C3268k extends DialogFragment {

    /* renamed from: a */
    private Dialog f21657a = null;

    /* renamed from: b */
    private DialogInterface.OnCancelListener f21658b = null;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.f21657a == null) {
            setShowsDialog(false);
        }
        return this.f21657a;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f21658b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    /* renamed from: a */
    public static C3268k m21253a(Dialog dialog) {
        return m21252a(dialog, null);
    }

    /* renamed from: a */
    public static C3268k m21252a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        C3268k kVar = new C3268k();
        Dialog dialog2 = (Dialog) C3156aa.m21634a(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        kVar.f21657a = dialog2;
        if (onCancelListener != null) {
            kVar.f21658b = onCancelListener;
        }
        return kVar;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        super.show(gVar, str);
    }
}
