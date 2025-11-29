package com.slzhibo.library.p018ui.view.widget.bgabanner.transformer;

import android.support.p001v4.view.ViewCompat;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.DepthPageTransformer */
/* loaded from: classes2.dex */
public class DepthPageTransformer extends BGAPageTransformer {

    /* renamed from: a */
    public float f8397a = 0.8f;

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: a */
    public void mo14166a(View view, float f) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: b */
    public void mo14165b(View view, float f) {
        ViewCompat.setAlpha(view, 1.0f);
        ViewCompat.setTranslationX(view, 0.0f);
        ViewCompat.setScaleX(view, 1.0f);
        ViewCompat.setScaleY(view, 1.0f);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: c */
    public void mo14164c(View view, float f) {
        float f2 = 1.0f - f;
        ViewCompat.setAlpha(view, f2);
        ViewCompat.setTranslationX(view, (-view.getWidth()) * f);
        float f3 = this.f8397a;
        float f4 = f3 + ((1.0f - f3) * f2);
        ViewCompat.setScaleX(view, f4);
        ViewCompat.setScaleY(view, f4);
    }
}
