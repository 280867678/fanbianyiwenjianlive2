package com.p051ms.banner.transformer;

import android.view.View;

/* renamed from: com.ms.banner.transformer.AccordionTransformer */
/* loaded from: classes8.dex */
public class AccordionTransformer extends ABaseTransformer {
    @Override // com.p051ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        view.setPivotX(f < 0.0f ? 0.0f : view.getWidth());
        view.setScaleX(f < 0.0f ? f + 1.0f : 1.0f - f);
    }
}
