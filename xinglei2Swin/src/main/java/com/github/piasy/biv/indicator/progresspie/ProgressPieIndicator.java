package com.github.piasy.biv.indicator.progresspie;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import com.github.piasy.biv.R;
import com.github.piasy.biv.indicator.ProgressIndicator;
import com.github.piasy.biv.view.BigImageView;
import java.util.Locale;

public class ProgressPieIndicator implements ProgressIndicator {
    private ProgressPieView mProgressPieView;
    private RotateLoadingView mRotateLoadingView;

    public View getView(BigImageView bigImageView, boolean z) {
        if (z) {
            this.mProgressPieView = (ProgressPieView) LayoutInflater.from(bigImageView.getContext()).inflate(R.layout.ui_biv_progress_pie_indicator, bigImageView, false);
            return this.mProgressPieView;
        }
        this.mRotateLoadingView = (RotateLoadingView) LayoutInflater.from(bigImageView.getContext()).inflate(R.layout.ui_biv_progress_loading, bigImageView, false);
        return this.mRotateLoadingView;
    }

    public void onStart() {
        Log.i("BigImage", "onStart");
        RotateLoadingView rotateLoadingView = this.mRotateLoadingView;
        if (rotateLoadingView != null) {
            rotateLoadingView.start();
        }
    }

    public void onProgress(int i) {
        if (i >= 0 && i <= 100) {
            if (this.mProgressPieView != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("view progress:");
                stringBuilder.append(i);
                Log.i("BigImage", stringBuilder.toString());
                this.mProgressPieView.setProgress(i);
                this.mProgressPieView.setText(String.format(Locale.getDefault(), "%d%%", new Object[]{Integer.valueOf(i)}));
            }
        }
    }

    public void onFinish() {
        Log.i("BigImage", "onFinish");
        RotateLoadingView rotateLoadingView = this.mRotateLoadingView;
        if (rotateLoadingView != null) {
            rotateLoadingView.stop();
        }
    }
}
