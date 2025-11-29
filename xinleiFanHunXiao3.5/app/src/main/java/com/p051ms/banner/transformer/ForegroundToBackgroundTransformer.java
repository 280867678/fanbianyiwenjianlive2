package com.p051ms.banner.transformer;

import android.view.View;

/* renamed from: com.ms.banner.transformer.ForegroundToBackgroundTransformer */
/* loaded from: classes8.dex */
public class ForegroundToBackgroundTransformer extends ABaseTransformer {
    @Override // com.p051ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        float height = view.getHeight();
        float width = view.getWidth();
        float f2 = 1.0f;
        if (f <= 0.0f) {
            f2 = Math.abs(1.0f + f);
        }
        float min = ABaseTransformer.min(f2, 0.5f);
        view.setScaleX(min);
        view.setScaleY(min);
        view.setPivotX(width * 0.5f);
        view.setPivotY(height * 0.5f);
        view.setTranslationX(f > 0.0f ? width * f : (-width) * f * 0.25f);
    }
}
