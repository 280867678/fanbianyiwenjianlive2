package com.slzhibo.library.p018ui.view.widget.bgabanner.transformer;

import android.support.p001v4.view.ViewCompat;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.FlipPageTransformer */
/* loaded from: classes2.dex */
public class FlipPageTransformer extends BGAPageTransformer {
    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: a */
    public void mo14166a(View view, float f) {
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: b */
    public void mo14165b(View view, float f) {
        ViewCompat.setTranslationX(view, (-view.getWidth()) * f);
        ViewCompat.setRotationY(view, 180.0f * f);
        if (f > -0.5d) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: c */
    public void mo14164c(View view, float f) {
        ViewCompat.setTranslationX(view, (-view.getWidth()) * f);
        ViewCompat.setRotationY(view, 180.0f * f);
        if (f < 0.5d) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }
}
