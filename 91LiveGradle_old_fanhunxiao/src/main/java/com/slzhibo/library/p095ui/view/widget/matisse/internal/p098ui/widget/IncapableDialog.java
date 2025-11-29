package com.slzhibo.library.p095ui.view.widget.matisse.internal.p098ui.widget;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p002v4.app.DialogFragment;
import android.support.p005v7.app.AlertDialog;
import android.text.TextUtils;
import com.slzhibo.library.R$string;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog */
public class IncapableDialog extends DialogFragment {
    public static IncapableDialog newInstance(String str, String str2) {
        IncapableDialog incapableDialog = new IncapableDialog();
        Bundle bundle = new Bundle();
        bundle.putString(com.gen.p060mh.webapp_extensions.matisse.internal.p061ui.widget.IncapableDialog.EXTRA_TITLE, str);
        bundle.putString(com.gen.p060mh.webapp_extensions.matisse.internal.p061ui.widget.IncapableDialog.EXTRA_MESSAGE, str2);
        incapableDialog.setArguments(bundle);
        return incapableDialog;
    }

    @Override // android.support.p002v4.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        String string = getArguments().getString(com.gen.p060mh.webapp_extensions.matisse.internal.p061ui.widget.IncapableDialog.EXTRA_TITLE);
        String string2 = getArguments().getString(com.gen.p060mh.webapp_extensions.matisse.internal.p061ui.widget.IncapableDialog.EXTRA_MESSAGE);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        if (!TextUtils.isEmpty(string)) {
            builder.setTitle(string);
        }
        if (!TextUtils.isEmpty(string2)) {
            builder.setMessage(string2);
        }
        builder.setPositiveButton(R$string.fq_matisse_button_ok, new DialogInterface.OnClickListener(this) {
            /* class com.slzhibo.library.p095ui.view.widget.matisse.internal.p098ui.widget.IncapableDialog.DialogInterface$OnClickListenerC41371 */

            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return builder.create();
    }
}
