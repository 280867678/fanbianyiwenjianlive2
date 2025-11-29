package com.seven.movie.commonres.loading;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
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
        LayoutInflater.from(context).inflate(C4053R.C4060layout.view_g_c_loading, (ViewGroup) this, true);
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
        this.ivLoading = (ImageView) findViewById(C4053R.C4058id.iv_loading);
        this.objectAnimator = ObjectAnimator.ofFloat(this.ivLoading, "rotation", 0.0f, 360.0f).setDuration(1000L);
        this.objectAnimator.setInterpolator(new LinearInterpolator());
        this.objectAnimator.setRepeatCount(-1);
        this.objectAnimator.setRepeatMode(1);
    }

    public void showLoading(boolean z) {
        if (z) {
            setVisibility(0);
            startLoading();
            return;
        }
        setVisibility(8);
        releaseLoading();
    }
}
