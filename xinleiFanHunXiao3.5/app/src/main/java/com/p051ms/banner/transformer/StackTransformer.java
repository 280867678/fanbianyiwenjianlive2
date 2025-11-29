package com.p051ms.banner.transformer;

import android.view.View;

/* renamed from: com.ms.banner.transformer.StackTransformer */
/* loaded from: classes8.dex */
public class StackTransformer extends ABaseTransformer {
    @Override // com.p051ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = (-view.getWidth()) * f;
        }
        view.setTranslationX(f2);
    }
}
