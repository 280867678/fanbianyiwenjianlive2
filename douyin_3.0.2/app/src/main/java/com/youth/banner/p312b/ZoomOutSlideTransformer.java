package com.youth.banner.p312b;

import android.view.View;

/* renamed from: com.youth.banner.b.q */
/* loaded from: classes2.dex */
public class ZoomOutSlideTransformer extends ABaseTransformer {

    /* renamed from: a */
    private static final float f31639a = 0.85f;

    /* renamed from: b */
    private static final float f31640b = 0.5f;

    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        if (f >= -1.0f || f <= 1.0f) {
            float height = view.getHeight();
            float width = view.getWidth();
            float max = Math.max((float) f31639a, 1.0f - Math.abs(f));
            float f2 = 1.0f - max;
            float f3 = (height * f2) / 2.0f;
            float f4 = (f2 * width) / 2.0f;
            view.setPivotY(height * 0.5f);
            view.setPivotX(width * 0.5f);
            if (f < 0.0f) {
                view.setTranslationX(f4 - (f3 / 2.0f));
            } else {
                view.setTranslationX((-f4) + (f3 / 2.0f));
            }
            view.setScaleX(max);
            view.setScaleY(max);
            view.setAlpha((((max - f31639a) / 0.14999998f) * 0.5f) + 0.5f);
        }
    }
}
