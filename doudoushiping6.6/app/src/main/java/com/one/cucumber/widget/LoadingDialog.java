package com.one.cucumber.widget;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import com.one.cucumber.C8607R;

/* loaded from: classes3.dex */
public class LoadingDialog extends ProgressDialog {
    public LoadingDialog(Context context) {
        super(context, C8607R.style.Loading_Dialog);
    }

    public LoadingDialog(Context context, int i) {
        super(context, i);
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8607R.C8611layout.dialog_loading);
        setCancelable(true);
        setCanceledOnTouchOutside(false);
    }
}
