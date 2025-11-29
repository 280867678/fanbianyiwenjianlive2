package com.youth.banner.p312b;

import android.view.View;

/* renamed from: com.youth.banner.b.e */
/* loaded from: classes2.dex */
public class CubeOutTransformer extends ABaseTransformer {
    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    public boolean mo4042b() {
        return true;
    }

    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        float f2 = 0.0f;
        if (f < 0.0f) {
            f2 = view.getWidth();
        }
        view.setPivotX(f2);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setRotationY(f * 90.0f);
    }
}
