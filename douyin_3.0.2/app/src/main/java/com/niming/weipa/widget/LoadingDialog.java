package com.niming.weipa.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.widget.a */
/* loaded from: classes2.dex */
public class LoadingDialog extends Dialog {

    /* renamed from: a */
    private Context f29411a;

    /* renamed from: b */
    private DYLoadingView f29412b = null;

    public LoadingDialog(@NonNull Context context) {
        super(context, R.style.LoadingDialog);
        this.f29411a = context;
    }

    public LoadingDialog(@NonNull Context context, int i) {
        super(context, i);
        this.f29411a = context;
    }

    protected LoadingDialog(@NonNull Context context, boolean z, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.f29411a = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f29412b == null) {
            this.f29412b = new DYLoadingView(this.f29411a);
            this.f29412b.m6283a(350, 50);
        }
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        setContentView(this.f29412b);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        DYLoadingView dYLoadingView = this.f29412b;
        if (dYLoadingView != null) {
            dYLoadingView.m6279b();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        DYLoadingView dYLoadingView = this.f29412b;
        if (dYLoadingView != null) {
            dYLoadingView.m6287a();
        }
    }
}
