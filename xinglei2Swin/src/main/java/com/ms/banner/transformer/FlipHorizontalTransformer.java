package com.ms.banner.transformer;

import android.view.View;

public class FlipHorizontalTransformer extends ABaseTransformer {
    protected void onTransform(View view, float f) {
        float f2;
        f *= 180.0f;
        if (f <= 90.0f) {
            if (f >= -90.0f) {
                f2 = 1.0f;
                view.setAlpha(f2);
                view.setPivotX(((float) view.getWidth()) * 0.5f);
                view.setPivotY(((float) view.getHeight()) * 0.5f);
                view.setRotationY(f);
            }
        }
        f2 = 0.0f;
        view.setAlpha(f2);
        view.setPivotX(((float) view.getWidth()) * 0.5f);
        view.setPivotY(((float) view.getHeight()) * 0.5f);
        view.setRotationY(f);
    }

    protected void onPostTransform(View view, float f) {
        super.onPostTransform(view, f);
        if (f <= -0.5f || f >= 0.5f) {
            view.setVisibility(5.6E-45f);
        } else {
            view.setVisibility(0.0f);
        }
    }
}
