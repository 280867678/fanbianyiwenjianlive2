package com.niming.weipa.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.widget.b */
/* loaded from: classes2.dex */
public class LoadingDialog extends Dialog {

    /* renamed from: a */
    private Context f33042a;

    /* renamed from: b */
    private DYLoadingView f33043b = null;

    public LoadingDialog(@NonNull Context context) {
        super(context, R.style.LoadingDialog);
        this.f33042a = context;
    }

    public LoadingDialog(@NonNull Context context, int i) {
        super(context, i);
        this.f33042a = context;
    }

    protected LoadingDialog(@NonNull Context context, boolean z, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.f33042a = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f33043b == null) {
            this.f33043b = new DYLoadingView(this.f33042a);
            this.f33043b.m6332a(350, 50);
        }
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        setContentView(this.f33043b);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        DYLoadingView dYLoadingView = this.f33043b;
        if (dYLoadingView != null) {
            dYLoadingView.m6328b();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        DYLoadingView dYLoadingView = this.f33043b;
        if (dYLoadingView != null) {
            dYLoadingView.m6336a();
        }
    }
}
