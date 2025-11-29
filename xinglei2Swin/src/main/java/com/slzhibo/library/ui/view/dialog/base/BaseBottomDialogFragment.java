package com.slzhibo.library.ui.view.dialog.base;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import com.slzhibo.library.R;

public abstract class BaseBottomDialogFragment extends BaseRxDialogFragment {
    protected Dialog mDialog;
    protected Window mWindow;
    protected double maxHeightScale = 0.8d;
    public View rootView;

    protected boolean getCancelOutside() {
        return true;
    }

    protected double getHeightScale() {
        return 0.0d;
    }

    @LayoutRes
    protected abstract int getLayoutRes();

    public double getWidthScale() {
        return 0.0d;
    }

    protected void initListener(View view) {
    }

    protected abstract void initView(View view);

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.fq_BottomDialog);
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.mDialog = getDialog();
        this.mWindow = this.mDialog.getWindow();
        bundle = this.mWindow;
        if (bundle != null) {
            bundle.requestFeature(1);
            this.mWindow.setBackgroundDrawable(new ColorDrawable(0));
        }
        bundle = this.rootView;
        if (bundle != null) {
            ViewGroup viewGroup2 = (ViewGroup) bundle.getParent();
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

    public void onStart() {
        if (this.mDialog != null) {
            Window window = this.mWindow;
            if (window != null) {
                window.setLayout(getDialogWidth(), getDialogHeight());
                this.mWindow.setDimAmount(getDimAmount());
                this.mWindow.setGravity(80);
            }
            setDialogCancelable(getCancelOutside());
        }
        super.onStart();
    }

    protected int getDialogHeight() {
        if (getHeightScale() > 0.0d) {
            int i = this.mHeightPixels;
            if (i > 0) {
                double d = (double) i;
                double heightScale = getHeightScale();
                Double.isNaN(d);
                return (int) (d * heightScale);
            }
        }
        return -2;
    }

    private int getDialogWidth() {
        double widthScale = getWidthScale();
        if (widthScale > 0.0d) {
            int i = this.mWidthPixels;
            if (i > 0) {
                double d = (double) i;
                Double.isNaN(d);
                return (int) (d * widthScale);
            }
        }
        return -1;
    }

    protected void setDialogCancelable(boolean z) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCancelable(z);
            this.mDialog.setCanceledOnTouchOutside(z);
        }
    }
}
