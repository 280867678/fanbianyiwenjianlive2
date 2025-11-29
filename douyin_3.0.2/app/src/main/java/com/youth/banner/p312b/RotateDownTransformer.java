package com.youth.banner.p312b;

import android.view.View;

/* renamed from: com.youth.banner.b.k */
/* loaded from: classes2.dex */
public class RotateDownTransformer extends ABaseTransformer {

    /* renamed from: a */
    private static final float f31634a = -15.0f;

    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected boolean mo4042b() {
        return true;
    }

    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight());
        view.setRotation(f * f31634a * (-1.25f));
    }
}
