package com.slzhibo.library.p018ui.view.widget.bgabanner.transformer;

import android.support.p001v4.view.ViewCompat;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.ZoomPageTransformer */
/* loaded from: classes2.dex */
public class ZoomPageTransformer extends BGAPageTransformer {

    /* renamed from: a */
    public float f8399a = 0.85f;

    /* renamed from: b */
    public float f8400b = 0.65f;

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: a */
    public void mo14166a(View view, float f) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: b */
    public void mo14165b(View view, float f) {
        float max = Math.max(this.f8399a, f + 1.0f);
        float f2 = 1.0f - max;
        ViewCompat.setTranslationX(view, ((view.getWidth() * f2) / 2.0f) - (((view.getHeight() * f2) / 2.0f) / 2.0f));
        ViewCompat.setScaleX(view, max);
        ViewCompat.setScaleY(view, max);
        float f3 = this.f8400b;
        float f4 = this.f8399a;
        ViewCompat.setAlpha(view, f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: c */
    public void mo14164c(View view, float f) {
        float max = Math.max(this.f8399a, 1.0f - f);
        float f2 = 1.0f - max;
        ViewCompat.setTranslationX(view, (-((view.getWidth() * f2) / 2.0f)) + (((view.getHeight() * f2) / 2.0f) / 2.0f));
        ViewCompat.setScaleX(view, max);
        ViewCompat.setScaleY(view, max);
        float f3 = this.f8400b;
        float f4 = this.f8399a;
        ViewCompat.setAlpha(view, f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }
}
