package com.slzhibo.library.p018ui.view.widget.bgabanner.transformer;

import android.support.p001v4.view.ViewCompat;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.AlphaPageTransformer */
/* loaded from: classes2.dex */
public class AlphaPageTransformer extends BGAPageTransformer {

    /* renamed from: a */
    public float f8394a = 0.4f;

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: a */
    public void mo14166a(View view, float f) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: b */
    public void mo14165b(View view, float f) {
        float f2 = this.f8394a;
        ViewCompat.setAlpha(view, f2 + ((1.0f - f2) * (f + 1.0f)));
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: c */
    public void mo14164c(View view, float f) {
        float f2 = this.f8394a;
        ViewCompat.setAlpha(view, f2 + ((1.0f - f2) * (1.0f - f)));
    }
}
