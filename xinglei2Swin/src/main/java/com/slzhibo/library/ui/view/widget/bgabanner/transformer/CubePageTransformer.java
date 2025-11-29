package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.view.View;
import androidx.core.view.ViewCompat;

public class CubePageTransformer extends BGAPageTransformer {
    private float mMaxRotation = 90.0f;

    public CubePageTransformer(float f) {
        setMaxRotation(f);
    }

    public void handleInvisiblePage(View view, float f) {
        ViewCompat.setPivotX(view, (float) view.getMeasuredWidth());
        ViewCompat.setPivotY(view, ((float) view.getMeasuredHeight()) * 0.5f);
        ViewCompat.setRotationY(view, 0.0f);
    }

    public void handleLeftPage(View view, float f) {
        ViewCompat.setPivotX(view, (float) view.getMeasuredWidth());
        ViewCompat.setPivotY(view, ((float) view.getMeasuredHeight()) * 0.5f);
        ViewCompat.setRotationY(view, this.mMaxRotation * f);
    }

    public void handleRightPage(View view, float f) {
        ViewCompat.setPivotX(view, 0.0f);
        ViewCompat.setPivotY(view, ((float) view.getMeasuredHeight()) * 0.5f);
        ViewCompat.setRotationY(view, this.mMaxRotation * f);
    }

    public void setMaxRotation(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            this.mMaxRotation = f;
        }
    }
}
