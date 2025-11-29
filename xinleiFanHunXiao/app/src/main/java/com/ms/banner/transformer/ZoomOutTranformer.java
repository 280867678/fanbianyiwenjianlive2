package com.ms.banner.transformer;

import android.view.View;

/* loaded from: classes8.dex */
public class ZoomOutTranformer extends ABaseTransformer {
    @Override // com.ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        float abs = Math.abs(f) + 1.0f;
        view.setScaleX(abs);
        view.setScaleY(abs);
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setAlpha((f < -1.0f || f > 1.0f) ? 0.0f : 1.0f - (abs - 1.0f));
        if (f == -1.0f) {
            view.setTranslationX(view.getWidth() * (-1));
        }
    }
}
