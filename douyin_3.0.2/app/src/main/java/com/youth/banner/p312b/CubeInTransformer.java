package com.youth.banner.p312b;

import android.view.View;

/* renamed from: com.youth.banner.b.d */
/* loaded from: classes2.dex */
public class CubeInTransformer extends ABaseTransformer {
    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    public boolean mo4042b() {
        return true;
    }

    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        view.setPivotX(f > 0.0f ? 0.0f : view.getWidth());
        view.setPivotY(0.0f);
        view.setRotationY(f * (-90.0f));
    }
}
