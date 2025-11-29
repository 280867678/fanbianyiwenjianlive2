package com.youth.banner.p312b;

import android.view.View;

/* renamed from: com.youth.banner.b.b */
/* loaded from: classes2.dex */
public class AccordionTransformer extends ABaseTransformer {
    @Override // com.youth.banner.p312b.ABaseTransformer
    /* renamed from: b */
    protected void mo4040b(View view, float f) {
        float f2 = 0.0f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i >= 0) {
            f2 = view.getWidth();
        }
        view.setPivotX(f2);
        view.setScaleX(i < 0 ? f + 1.0f : 1.0f - f);
    }
}
