package com.lxj.xpopup.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.lxj.xpopup.C3278R;
import com.lxj.xpopup.photoview.PhotoView;

/* loaded from: classes8.dex */
public class PagerImgLoadingView extends LinearLayout {
    private DonutProgress donutProgress;
    private FrameLayout flLoading;
    private PhotoView pvImg;

    public PagerImgLoadingView(Context context) {
        this(context, null);
    }

    public PagerImgLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PagerImgLoadingView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C3278R.C3285layout._xpopup_img_loading_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.pvImg = (PhotoView) findViewById(C3278R.C3283id.pv_img);
        this.flLoading = (FrameLayout) findViewById(C3278R.C3283id.fl_loading);
        this.donutProgress = (DonutProgress) findViewById(C3278R.C3283id.cp_bar);
    }

    public void setProgress(int i) {
        this.donutProgress.setProgress(i);
    }

    public void showLoading(Boolean bool) {
        if (bool.booleanValue()) {
            if (this.flLoading.getVisibility() != 0) {
                this.flLoading.setVisibility(0);
            }
            if (this.pvImg.getVisibility() != 8) {
                this.pvImg.setVisibility(8);
                return;
            }
            return;
        }
        if (this.flLoading.getVisibility() == 0) {
            cancelAnimation();
            this.flLoading.setVisibility(8);
        }
        if (this.pvImg.getVisibility() == 8) {
            this.pvImg.setVisibility(0);
        }
    }

    public void showSpinLoading() {
        startAnimation();
    }

    public void cancelSpinLoading() {
        cancelAnimation();
    }

    public void startAnimation() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(800L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.donutProgress.setProgress(10.0f);
        this.donutProgress.startAnimation(rotateAnimation);
    }

    public void cancelAnimation() {
        this.donutProgress.setProgress(0.0f);
        this.donutProgress.clearAnimation();
    }

    public PhotoView getPvImg() {
        return this.pvImg;
    }
}
