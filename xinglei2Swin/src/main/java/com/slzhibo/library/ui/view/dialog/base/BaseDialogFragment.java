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

    @LayoutRes
    protected abstract int getLayoutRes();

    public double getWidthScale() {
        return 0.7d;
    }

    protected void initListener(View view) {
    }

    protected abstract void initView(View view);

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.fq_CenterDialog);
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
            if (this.mWindow != null) {
                int i;
                int i2;
                double d;
                double heightScale;
                int i3 = -2;
                if (getWidthScale() > 0.0d) {
                    i = this.mWidthPixels;
                    if (i > 0) {
                        double d2 = (double) i;
                        double widthScale = getWidthScale();
                        Double.isNaN(d2);
                        i = (int) (d2 * widthScale);
                        if (getHeightScale() > 0.0d) {
                            i2 = this.mHeightPixels;
                            if (i2 > 0) {
                                d = (double) i2;
                                heightScale = getHeightScale();
                                Double.isNaN(d);
                                i3 = (int) (d * heightScale);
                            }
                        }
                        this.mWindow.setLayout(i, i3);
                        this.mWindow.setDimAmount(getDimAmount());
                    }
                }
                i = -2;
                if (getHeightScale() > 0.0d) {
                    i2 = this.mHeightPixels;
                    if (i2 > 0) {
                        d = (double) i2;
                        heightScale = getHeightScale();
                        Double.isNaN(d);
                        i3 = (int) (d * heightScale);
                    }
                }
                this.mWindow.setLayout(i, i3);
                this.mWindow.setDimAmount(getDimAmount());
            }
            this.mDialog.setCancelable(getCancelOutside());
            this.mDialog.setCanceledOnTouchOutside(getCancelOutside());
        }
        super.onStart();
    }
}
