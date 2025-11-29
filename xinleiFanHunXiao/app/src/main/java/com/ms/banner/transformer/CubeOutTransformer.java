package com.ms.banner.transformer;

import android.view.View;

/* loaded from: classes8.dex */
public class CubeOutTransformer extends ABaseTransformer {
    @Override // com.ms.banner.transformer.ABaseTransformer
    public boolean isPagingEnabled() {
        return true;
    }

    @Override // com.ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        float f2 = 0.0f;
        if (f < 0.0f) {
            f2 = view.getWidth();
        }
        view.setPivotX(f2);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setRotationY(f * 90.0f);
    }
}
