package com.youth.banner.p312b;

import android.view.View;

/* renamed from: com.youth.banner.b.j */
/* loaded from: classes2.dex */
public class ForegroundToBackgroundTransformer extends ABaseTransformer {
    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        float height = view.getHeight();
        float width = view.getWidth();
        float f2 = 1.0f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i <= 0) {
            f2 = Math.abs(1.0f + f);
        }
        float a = m4046a(f2, 0.5f);
        view.setScaleX(a);
        view.setScaleY(a);
        view.setPivotX(width * 0.5f);
        view.setPivotY(height * 0.5f);
        view.setTranslationX(i > 0 ? width * f : (-width) * f * 0.25f);
    }
}
