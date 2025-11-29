package com.ms.banner.transformer;

import android.view.View;

public class ZoomOutTranformer extends ABaseTransformer {
    protected void onTransform(View view, float f) {
        float f2;
        float abs = Math.abs(f) + 1.0f;
        view.setScaleX(abs);
        view.setScaleY(abs);
        view.setPivotX(((float) view.getWidth()) * 0.5f);
        view.setPivotY(((float) view.getHeight()) * 0.5f);
        if (f >= -1.0f) {
            if (f <= 1.0f) {
                f2 = 1.0f - (abs - 1.0f);
                view.setAlpha(f2);
                if (f == -1.0f) {
                    view.setTranslationX((float) (view.getWidth() * -1));
                }
            }
        }
        f2 = 0.0f;
        view.setAlpha(f2);
        if (f == -1.0f) {
            view.setTranslationX((float) (view.getWidth() * -1));
        }
    }
}
