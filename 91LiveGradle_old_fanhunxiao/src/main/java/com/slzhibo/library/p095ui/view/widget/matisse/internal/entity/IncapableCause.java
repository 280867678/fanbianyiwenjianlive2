package com.slzhibo.library.p095ui.view.widget.matisse.internal.entity;

import android.content.Context;
import android.support.p002v4.app.FragmentActivity;
import android.widget.Toast;
import com.slzhibo.library.p095ui.view.widget.matisse.internal.p098ui.widget.IncapableDialog;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause */
public class IncapableCause {
    private int mForm = 0;
    private String mMessage;
    private String mTitle;

    public IncapableCause(String str) {
        this.mMessage = str;
    }

    public static void handleCause(Context context, IncapableCause incapableCause) {
        if (incapableCause != null) {
            int i = incapableCause.mForm;
            if (i == 1) {
                IncapableDialog.newInstance(incapableCause.mTitle, incapableCause.mMessage).show(((FragmentActivity) context).getSupportFragmentManager(), IncapableDialog.class.getName());
            } else if (i != 2) {
                Toast.makeText(context, incapableCause.mMessage, 0).show();
            }
        }
    }
}
