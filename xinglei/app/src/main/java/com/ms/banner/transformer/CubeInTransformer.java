package com.ms.banner.transformer;

import android.view.View;

/* loaded from: classes8.dex */
public class CubeInTransformer extends ABaseTransformer {
    @Override // com.ms.banner.transformer.ABaseTransformer
    public boolean isPagingEnabled() {
        return true;
    }

    @Override // com.ms.banner.transformer.ABaseTransformer
    protected void onTransform(View view, float f) {
        view.setPivotX(f > 0.0f ? 0.0f : view.getWidth());
        view.setPivotY(0.0f);
        view.setRotationY(f * (-90.0f));
    }
}
