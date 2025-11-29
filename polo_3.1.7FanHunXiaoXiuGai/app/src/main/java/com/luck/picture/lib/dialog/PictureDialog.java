package com.luck.picture.lib.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.luck.picture.lib.C1668R;

/* loaded from: classes.dex */
public class PictureDialog extends Dialog {
    public Context context;

    public PictureDialog(Context context) {
        super(context, C1668R.style.picture_alert_dialog);
        this.context = context;
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        getWindow().setWindowAnimations(C1668R.style.DialogWindowStyle);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1668R.C1672layout.picture_alert_dialog);
    }
}
