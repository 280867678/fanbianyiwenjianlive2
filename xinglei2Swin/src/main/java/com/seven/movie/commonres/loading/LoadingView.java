package com.seven.movie.commonres.loading;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;

public class LoadingView extends FrameLayout {
    private ImageView ivLoading;
    private ObjectAnimator objectAnimator;

    private void loadView() {
    }

    public void restartLoading() {
    }

    public LoadingView(@NonNull Context context) {
        super(context);
    }

    public LoadingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R$layout.view_g_c_loading, this, true);
        initView();
        loadView();
    }

    public void startLoading() {
        this.objectAnimator.start();
    }

    public void releaseLoading() {
        this.objectAnimator.pause();
    }

    private void initView() {
        this.ivLoading = (ImageView) findViewById(R$id.iv_loading);
        this.objectAnimator = ObjectAnimator.ofFloat(this.ivLoading, "rotation", new float[]{0.0f, 360.0f}).setDuration(1000);
        this.objectAnimator.setInterpolator(new LinearInterpolator());
        this.objectAnimator.setRepeatCount(-1);
        this.objectAnimator.setRepeatMode(1);
    }

    public void showLoading(boolean z) {
        if (z) {
            setVisibility(false);
            startLoading();
            return;
        }
        setVisibility(true);
        releaseLoading();
    }
}
