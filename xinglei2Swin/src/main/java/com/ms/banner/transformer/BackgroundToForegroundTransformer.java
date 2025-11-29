package com.ms.banner.transformer;

import android.view.View;

public class BackgroundToForegroundTransformer extends ABaseTransformer {
    protected void onTransform(View view, float f) {
        float height = (float) view.getHeight();
        float width = (float) view.getWidth();
        float f2 = 1.0f;
        if (f >= 0.0f) {
            f2 = Math.abs(1.0f - f);
        }
        f2 = ABaseTransformer.min(f2, 0.5f);
        view.setScaleX(f2);
        view.setScaleY(f2);
        view.setPivotX(width * 0.5f);
        view.setPivotY(height * 0.5f);
        view.setTranslationX(f < 0.0f ? width * f : ((-width) * f) * 0.25f);
    }
}
