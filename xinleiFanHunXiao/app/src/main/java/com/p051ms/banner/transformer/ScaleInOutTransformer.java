package com.p051ms.banner.transformer;

import android.view.View;

/* renamed from: com.ms.banner.transformer.ScaleInOutTransformer */
/* loaded from: classes8.dex */
public class ScaleInOutTransformer extends ABaseTransformer {
    @Override // com.p051ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        view.setPivotX(f < 0.0f ? 0.0f : view.getWidth());
        view.setPivotY(view.getHeight() / 2.0f);
        float f2 = f < 0.0f ? f + 1.0f : 1.0f - f;
        view.setScaleX(f2);
        view.setScaleY(f2);
    }
}
