package com.ms.banner.transformer;

import android.view.View;

public class ScaleInOutTransformer extends ABaseTransformer {
    protected void onTransform(View view, float f) {
        view.setPivotX(f < 0.0f ? 0.0f : (float) view.getWidth());
        view.setPivotY(((float) view.getHeight()) / 2.0f);
        f = f < 0.0f ? f + 1.0f : 1.0f - f;
        view.setScaleX(f);
        view.setScaleY(f);
    }
}
