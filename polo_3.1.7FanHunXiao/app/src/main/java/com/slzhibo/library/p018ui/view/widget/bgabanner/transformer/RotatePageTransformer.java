package com.slzhibo.library.p018ui.view.widget.bgabanner.transformer;

import android.support.p001v4.view.ViewCompat;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.RotatePageTransformer */
/* loaded from: classes2.dex */
public class RotatePageTransformer extends BGAPageTransformer {

    /* renamed from: a */
    public float f8398a = 15.0f;

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: a */
    public void mo14166a(View view, float f) {
        ViewCompat.setPivotX(view, view.getMeasuredWidth() * 0.5f);
        ViewCompat.setPivotY(view, view.getMeasuredHeight());
        ViewCompat.setRotation(view, 0.0f);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: b */
    public void mo14165b(View view, float f) {
        float f2 = this.f8398a * f;
        ViewCompat.setPivotX(view, view.getMeasuredWidth() * 0.5f);
        ViewCompat.setPivotY(view, view.getMeasuredHeight());
        ViewCompat.setRotation(view, f2);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer
    /* renamed from: c */
    public void mo14164c(View view, float f) {
        mo14165b(view, f);
    }
}
