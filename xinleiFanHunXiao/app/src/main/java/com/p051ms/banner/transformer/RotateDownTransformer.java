package com.p051ms.banner.transformer;

import android.view.View;

/* renamed from: com.ms.banner.transformer.RotateDownTransformer */
/* loaded from: classes8.dex */
public class RotateDownTransformer extends ABaseTransformer {
    private static final float ROT_MOD = -15.0f;

    @Override // com.p051ms.banner.transformer.ABaseTransformer
    protected boolean isPagingEnabled() {
        return true;
    }

    @Override // com.p051ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight());
        view.setRotation(f * ROT_MOD * (-1.25f));
    }
}
