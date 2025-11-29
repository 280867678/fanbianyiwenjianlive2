package com.github.piasy.biv.indicator.progresspie;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.github.piasy.biv.C2478R;
import com.github.piasy.biv.indicator.ProgressIndicator;
import com.github.piasy.biv.view.BigImageView;
import java.util.Locale;

/* loaded from: classes7.dex */
public class ProgressPieIndicator implements ProgressIndicator {
    private ProgressPieView mProgressPieView;
    private RotateLoadingView mRotateLoadingView;

    @Override // com.github.piasy.biv.indicator.ProgressIndicator
    public View getView(BigImageView bigImageView, boolean z) {
        if (z) {
            this.mProgressPieView = (ProgressPieView) LayoutInflater.from(bigImageView.getContext()).inflate(C2478R.C2481layout.ui_biv_progress_pie_indicator, (ViewGroup) bigImageView, false);
            return this.mProgressPieView;
        }
        this.mRotateLoadingView = (RotateLoadingView) LayoutInflater.from(bigImageView.getContext()).inflate(C2478R.C2481layout.ui_biv_progress_loading, (ViewGroup) bigImageView, false);
        return this.mRotateLoadingView;
    }

    @Override // com.github.piasy.biv.indicator.ProgressIndicator
    public void onStart() {
        Log.i("BigImage", "onStart");
        RotateLoadingView rotateLoadingView = this.mRotateLoadingView;
        if (rotateLoadingView != null) {
            rotateLoadingView.start();
        }
    }

    @Override // com.github.piasy.biv.indicator.ProgressIndicator
    public void onProgress(int i) {
        if (i >= 0 && i <= 100 && this.mProgressPieView != null) {
            Log.i("BigImage", "view progress:" + i);
            this.mProgressPieView.setProgress(i);
            this.mProgressPieView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf(i)));
        }
    }

    @Override // com.github.piasy.biv.indicator.ProgressIndicator
    public void onFinish() {
        Log.i("BigImage", "onFinish");
        RotateLoadingView rotateLoadingView = this.mRotateLoadingView;
        if (rotateLoadingView != null) {
            rotateLoadingView.stop();
        }
    }
}
