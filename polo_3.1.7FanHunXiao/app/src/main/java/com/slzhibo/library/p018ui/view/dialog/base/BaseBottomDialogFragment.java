package com.slzhibo.library.p018ui.view.dialog.base;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.slzhibo.library.R$style;

/* renamed from: com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment */
/* loaded from: classes2.dex */
public abstract class BaseBottomDialogFragment extends BaseRxDialogFragment {

    /* renamed from: b */
    public View f7667b;

    /* renamed from: c */
    public Dialog f7668c;

    /* renamed from: d */
    public Window f7669d;

    /* renamed from: e */
    public double f7670e = 0.8d;

    /* renamed from: c */
    public void m14682c(boolean z) {
        Dialog dialog = this.f7668c;
        if (dialog != null) {
            dialog.setCancelable(z);
            this.f7668c.setCanceledOnTouchOutside(z);
        }
    }

    public boolean getCancelOutside() {
        return true;
    }

    public double getHeightScale() {
        return 0.0d;
    }

    @LayoutRes
    public abstract int getLayoutRes();

    public void initListener(View view) {
    }

    public abstract void initView(View view);

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R$style.fq_BottomDialog);
    }

    @Override // android.support.p001v4.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f7668c = getDialog();
        this.f7669d = this.f7668c.getWindow();
        Window window = this.f7669d;
        if (window != null) {
            window.requestFeature(1);
            this.f7669d.setBackgroundDrawable(new ColorDrawable(0));
        }
        View view = this.f7667b;
        if (view != null) {
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f7667b);
            }
        } else {
            this.f7667b = layoutInflater.inflate(getLayoutRes(), viewGroup, false);
            initView(this.f7667b);
            initListener(this.f7667b);
        }
        return this.f7667b;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onStart() {
        if (this.f7668c != null) {
            Window window = this.f7669d;
            if (window != null) {
                window.setLayout(-1, m14681q());
                this.f7669d.setDimAmount(getDimAmount());
                this.f7669d.setGravity(80);
            }
            m14682c(getCancelOutside());
        }
        super.onStart();
    }

    /* renamed from: q */
    public int m14681q() {
        int i;
        if (getHeightScale() <= 0.0d || (i = this.mHeightPixels) <= 0) {
            return -2;
        }
        double d = i;
        double heightScale = getHeightScale();
        Double.isNaN(d);
        return (int) (d * heightScale);
    }
}
