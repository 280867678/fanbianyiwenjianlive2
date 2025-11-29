package com.huawei.hms.common;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.os.Bundle;
import com.huawei.hms.common.internal.C3262i;

/* loaded from: classes.dex */
public class ErrDlgFragmentForSupport extends DialogFragment {

    /* renamed from: a */
    private Dialog f15460a = null;

    /* renamed from: b */
    private DialogInterface.OnCancelListener f15461b = null;

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        C3262i.m9092a(fragmentManager, "FragmentManager cannot be null!");
        super.show(fragmentManager, str);
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.f15460a == null) {
            setShowsDialog(false);
        }
        return this.f15460a;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f15461b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
