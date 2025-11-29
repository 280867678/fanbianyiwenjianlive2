package com.youth.banner.p312b;

import android.view.View;

/* renamed from: com.youth.banner.b.l */
/* loaded from: classes2.dex */
public class RotateUpTransformer extends ABaseTransformer {

    /* renamed from: a */
    private static final float f31635a = -15.0f;

    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected boolean mo4042b() {
        return true;
    }

    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        float f2 = f * f31635a;
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(0.0f);
        view.setTranslationX(0.0f);
        view.setRotation(f2);
    }
}
