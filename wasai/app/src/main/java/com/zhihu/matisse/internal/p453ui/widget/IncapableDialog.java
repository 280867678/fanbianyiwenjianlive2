package com.zhihu.matisse.internal.p453ui.widget;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.p025v4.app.DialogFragment;
import android.support.p036v7.app.AlertDialog;
import android.text.TextUtils;
import com.zhihu.matisse.C6783R;

/* renamed from: com.zhihu.matisse.internal.ui.widget.IncapableDialog */
/* loaded from: classes2.dex */
public class IncapableDialog extends DialogFragment {
    public static final String EXTRA_MESSAGE = "extra_message";
    public static final String EXTRA_TITLE = "extra_title";

    public static IncapableDialog newInstance(String str, String str2) {
        IncapableDialog incapableDialog = new IncapableDialog();
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TITLE, str);
        bundle.putString(EXTRA_MESSAGE, str2);
        incapableDialog.setArguments(bundle);
        return incapableDialog;
    }

    @Override // android.support.p025v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        String string = getArguments().getString(EXTRA_TITLE);
        String string2 = getArguments().getString(EXTRA_MESSAGE);
        AlertDialog.C0541a aVar = new AlertDialog.C0541a(getActivity());
        if (!TextUtils.isEmpty(string)) {
            aVar.m23339a(string);
        }
        if (!TextUtils.isEmpty(string2)) {
            aVar.m23335b(string2);
        }
        aVar.m23344a(C6783R.string.button_ok, new DialogInterface.OnClickListener() { // from class: com.zhihu.matisse.internal.ui.widget.IncapableDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return aVar.m23336b();
    }
}
