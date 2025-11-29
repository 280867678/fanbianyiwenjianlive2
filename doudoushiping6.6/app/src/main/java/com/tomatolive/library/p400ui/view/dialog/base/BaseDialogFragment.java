package com.tomatolive.library.p400ui.view.dialog.base;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.dialog.base.BaseDialogFragment */
/* loaded from: classes5.dex */
public abstract class BaseDialogFragment extends BaseRxDialogFragment {
    protected Dialog mDialog;
    protected Window mWindow;
    public View rootView;

    public boolean getCancelOutside() {
        return true;
    }

    public double getHeightScale() {
        return 0.0d;
    }

    @AbstractC0203aa
    protected abstract int getLayoutRes();

    public double getWidthScale() {
        return 0.7d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initListener(View view) {
    }

    protected abstract void initView(View view);

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment, com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, C14375R.style.fq_CenterDialog);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.mDialog = getDialog();
        this.mWindow = this.mDialog.getWindow();
        Window window = this.mWindow;
        if (window != null) {
            window.requestFeature(1);
            this.mWindow.setBackgroundDrawable(new ColorDrawable(0));
        }
        View view = this.rootView;
        if (view != null) {
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.rootView);
            }
        } else {
            this.rootView = layoutInflater.inflate(getLayoutRes(), viewGroup, false);
            initView(this.rootView);
            initListener(this.rootView);
        }
        return this.rootView;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment, com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.DialogFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        int i;
        if (this.mDialog != null) {
            if (this.mWindow != null) {
                int i2 = -2;
                if (getWidthScale() <= 0.0d || this.mWidthPixels <= 0) {
                    i = -2;
                } else {
                    double d = this.mWidthPixels;
                    double widthScale = getWidthScale();
                    Double.isNaN(d);
                    i = (int) (d * widthScale);
                }
                if (getHeightScale() > 0.0d && this.mHeightPixels > 0) {
                    double d2 = this.mHeightPixels;
                    double heightScale = getHeightScale();
                    Double.isNaN(d2);
                    i2 = (int) (d2 * heightScale);
                }
                this.mWindow.setLayout(i, i2);
                this.mWindow.setDimAmount(getDimAmount());
            }
            this.mDialog.setCancelable(getCancelOutside());
            this.mDialog.setCanceledOnTouchOutside(getCancelOutside());
        }
        super.onStart();
    }
}
