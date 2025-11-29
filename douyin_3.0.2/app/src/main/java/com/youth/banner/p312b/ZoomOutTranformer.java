package com.youth.banner.p312b;

import android.view.View;

/* renamed from: com.youth.banner.b.r */
/* loaded from: classes2.dex */
public class ZoomOutTranformer extends ABaseTransformer {
    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        float abs = Math.abs(f) + 1.0f;
        view.setScaleX(abs);
        view.setScaleY(abs);
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setAlpha((f < -1.0f || f > 1.0f) ? 0.0f : 1.0f - (abs - 1.0f));
        if (f == -1.0f) {
            view.setTranslationX(view.getWidth() * (-1));
        }
    }
}
