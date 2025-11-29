package com.zhihu.matisse.internal.p456ui.widget;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.DialogFragment;
import android.support.p022v7.app.AlertDialog;
import android.text.TextUtils;
import com.zhihu.matisse.C17369R;

/* renamed from: com.zhihu.matisse.internal.ui.widget.IncapableDialog */
/* loaded from: classes5.dex */
public class IncapableDialog extends DialogFragment {

    /* renamed from: a */
    public static final String f55426a = "extra_title";

    /* renamed from: b */
    public static final String f55427b = "extra_message";

    /* renamed from: a */
    public static IncapableDialog m18321a(String str, String str2) {
        IncapableDialog incapableDialog = new IncapableDialog();
        Bundle bundle = new Bundle();
        bundle.putString("extra_title", str);
        bundle.putString("extra_message", str2);
        incapableDialog.setArguments(bundle);
        return incapableDialog;
    }

    @Override // android.support.p019v4.app.DialogFragment
    @AbstractC0208af
    public Dialog onCreateDialog(Bundle bundle) {
        String string = getArguments().getString("extra_title");
        String string2 = getArguments().getString("extra_message");
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        if (!TextUtils.isEmpty(string)) {
            builder.setTitle(string);
        }
        if (!TextUtils.isEmpty(string2)) {
            builder.setMessage(string2);
        }
        builder.setPositiveButton(C17369R.string.button_ok, new DialogInterface.OnClickListener() { // from class: com.zhihu.matisse.internal.ui.widget.IncapableDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return builder.create();
    }
}
