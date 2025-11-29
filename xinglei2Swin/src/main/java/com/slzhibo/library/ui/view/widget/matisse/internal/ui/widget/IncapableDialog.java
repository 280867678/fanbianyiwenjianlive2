package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog.Builder;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;

public class IncapableDialog extends DialogFragment {
    public static final String EXTRA_MESSAGE = "extra_message";
    public static final String EXTRA_TITLE = "extra_title";

    public static IncapableDialog newInstance(String str, String str2) {
        Fragment incapableDialog = new IncapableDialog();
        Bundle bundle = new Bundle();
        bundle.putString("extra_title", str);
        bundle.putString("extra_message", str2);
        incapableDialog.setArguments(bundle);
        return incapableDialog;
    }

    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        bundle = getArguments().getString("extra_title");
        CharSequence string = getArguments().getString("extra_message");
        Builder builder = new Builder(getActivity());
        if (!TextUtils.isEmpty(bundle)) {
            builder.setTitle(bundle);
        }
        if (TextUtils.isEmpty(string) == null) {
            builder.setMessage(string);
        }
        builder.setPositiveButton(R.string.fq_matisse_button_ok, new OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return builder.create();
    }
}
