package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.view.View;
import androidx.core.view.ViewCompat;

public class FlipPageTransformer extends BGAPageTransformer {
    private static final float ROTATION = 180.0f;

    public void handleInvisiblePage(View view, float f) {
    }

    public void handleLeftPage(View view, float f) {
        ViewCompat.setTranslationX(view, ((float) (-view.getWidth())) * f);
        ViewCompat.setRotationY(view, ROTATION * f);
        if (((double) f) > -0.5d) {
            view.setVisibility(0.0f);
        } else {
            view.setVisibility(5.6E-45f);
        }
    }

    public void handleRightPage(View view, float f) {
        ViewCompat.setTranslationX(view, ((float) (-view.getWidth())) * f);
        ViewCompat.setRotationY(view, ROTATION * f);
        if (((double) f) < 0.5d) {
            view.setVisibility(0.0f);
        } else {
            view.setVisibility(5.6E-45f);
        }
    }
}
