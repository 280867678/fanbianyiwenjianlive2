package com.ms.banner.transformer;

import android.view.View;

/* loaded from: classes8.dex */
public class RotateUpTransformer extends ABaseTransformer {
    private static final float ROT_MOD = -15.0f;

    @Override // com.ms.banner.transformer.ABaseTransformer
    protected boolean isPagingEnabled() {
        return true;
    }

    @Override // com.ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        float f2 = f * ROT_MOD;
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(0.0f);
        view.setTranslationX(0.0f);
        view.setRotation(f2);
    }
}
