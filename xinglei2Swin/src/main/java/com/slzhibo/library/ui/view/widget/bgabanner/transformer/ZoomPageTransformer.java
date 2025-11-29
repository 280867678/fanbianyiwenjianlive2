package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.view.View;
import androidx.core.view.ViewCompat;

public class ZoomPageTransformer extends BGAPageTransformer {
    private float mMinAlpha = 0.65f;
    private float mMinScale = 0.85f;

    public ZoomPageTransformer(float f, float f2) {
        setMinAlpha(f);
        setMinScale(f2);
    }

    public void handleInvisiblePage(View view, float f) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    public void handleLeftPage(View view, float f) {
        f = Math.max(this.mMinScale, f + 1.0f);
        float f2 = 1.0f - f;
        ViewCompat.setTranslationX(view, ((((float) view.getWidth()) * f2) / 2.0f) - (((((float) view.getHeight()) * f2) / 2.0f) / 2.0f));
        ViewCompat.setScaleX(view, f);
        ViewCompat.setScaleY(view, f);
        float f3 = this.mMinAlpha;
        f2 = this.mMinScale;
        ViewCompat.setAlpha(view, f3 + (((f - f2) / (1.0f - f2)) * (1.0f - f3)));
    }

    public void handleRightPage(View view, float f) {
        f = Math.max(this.mMinScale, 1.0f - f);
        float f2 = 1.0f - f;
        ViewCompat.setTranslationX(view, (-((((float) view.getWidth()) * f2) / 2.0f)) + (((((float) view.getHeight()) * f2) / 2.0f) / 2.0f));
        ViewCompat.setScaleX(view, f);
        ViewCompat.setScaleY(view, f);
        float f3 = this.mMinAlpha;
        f2 = this.mMinScale;
        ViewCompat.setAlpha(view, f3 + (((f - f2) / (1.0f - f2)) * (1.0f - f3)));
    }

    public void setMinAlpha(float f) {
        if (f >= 0.6f && f <= 1.0f) {
            this.mMinAlpha = f;
        }
    }

    public void setMinScale(float f) {
        if (f >= 0.6f && f <= 1.0f) {
            this.mMinScale = f;
        }
    }
}
