package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.view.View;
import androidx.core.view.ViewCompat;

public class ZoomFadePageTransformer extends BGAPageTransformer {
    public void handleInvisiblePage(View view, float f) {
    }

    public void handleLeftPage(View view, float f) {
        ViewCompat.setTranslationX(view, ((float) (-view.getWidth())) * f);
        ViewCompat.setPivotX(view, ((float) view.getWidth()) * 0.5f);
        ViewCompat.setPivotY(view, ((float) view.getHeight()) * 0.5f);
        f += 1.0f;
        ViewCompat.setScaleX(view, f);
        ViewCompat.setScaleY(view, f);
        ViewCompat.setAlpha(view, f);
    }

    public void handleRightPage(View view, float f) {
        ViewCompat.setTranslationX(view, ((float) (-view.getWidth())) * f);
        ViewCompat.setPivotX(view, ((float) view.getWidth()) * 0.5f);
        ViewCompat.setPivotY(view, ((float) view.getHeight()) * 0.5f);
        float f2 = 1.0f - f;
        ViewCompat.setScaleX(view, f2);
        ViewCompat.setScaleY(view, f2);
        ViewCompat.setAlpha(view, f2);
    }
}
