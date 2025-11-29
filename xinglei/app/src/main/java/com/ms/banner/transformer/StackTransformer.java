package com.ms.banner.transformer;

import android.view.View;

/* loaded from: classes8.dex */
public class StackTransformer extends ABaseTransformer {
    @Override // com.ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = (-view.getWidth()) * f;
        }
        view.setTranslationX(f2);
    }
}
