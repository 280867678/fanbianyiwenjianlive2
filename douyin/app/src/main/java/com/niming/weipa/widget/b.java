package com.niming.weipa.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: LoadingDialog.java */
/* loaded from: classes2.dex */
public class b extends Dialog {
    private Context o0;
    private DYLoadingView p0 = null;

    public b(@NonNull Context context) {
        super(context, R.style.LoadingDialog);
        this.o0 = context;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        DYLoadingView dYLoadingView = this.p0;
        if (dYLoadingView != null) {
            dYLoadingView.b();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.p0 == null) {
            this.p0 = new DYLoadingView(this.o0);
            this.p0.a(350, 50);
        }
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        setContentView(this.p0);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        DYLoadingView dYLoadingView = this.p0;
        if (dYLoadingView != null) {
            dYLoadingView.a();
        }
    }

    public b(@NonNull Context context, int i) {
        super(context, i);
        this.o0 = context;
    }

    protected b(@NonNull Context context, boolean z, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.o0 = context;
    }
}
