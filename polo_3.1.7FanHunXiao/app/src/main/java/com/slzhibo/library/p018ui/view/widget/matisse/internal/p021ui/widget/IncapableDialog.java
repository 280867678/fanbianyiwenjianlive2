package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.app.DialogFragment;
import android.support.p004v7.app.AlertDialog;
import android.text.TextUtils;
import com.slzhibo.library.R$string;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog */
/* loaded from: classes2.dex */
public class IncapableDialog extends DialogFragment {

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog$a */
    /* loaded from: classes2.dex */
    public class DialogInterface$OnClickListenerC2934a implements DialogInterface.OnClickListener {
        public DialogInterface$OnClickListenerC2934a(IncapableDialog incapableDialog) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: a */
    public static IncapableDialog m13732a(String str, String str2) {
        IncapableDialog incapableDialog = new IncapableDialog();
        Bundle bundle = new Bundle();
        bundle.putString("extra_title", str);
        bundle.putString("extra_message", str2);
        incapableDialog.setArguments(bundle);
        return incapableDialog;
    }

    @Override // android.support.p001v4.app.DialogFragment
    @NonNull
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
        builder.setPositiveButton(R$string.fq_matisse_button_ok, new DialogInterface$OnClickListenerC2934a(this));
        return builder.create();
    }
}
