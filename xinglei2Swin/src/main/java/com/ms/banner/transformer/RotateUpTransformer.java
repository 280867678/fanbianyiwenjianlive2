package com.ms.banner.transformer;

import android.view.View;

public class RotateUpTransformer extends ABaseTransformer {
    private static final float ROT_MOD = -15.0f;

    protected boolean isPagingEnabled() {
        return true;
    }

    protected void onTransform(View view, float f) {
        f *= ROT_MOD;
        view.setPivotX(((float) view.getWidth()) * 0.5f);
        view.setPivotY(0.0f);
        view.setTranslationX(0.0f);
        view.setRotation(f);
    }
}
