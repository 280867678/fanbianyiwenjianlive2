package com.zhy.magicviewpager.transformer;

import android.annotation.TargetApi;
import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public class RotateUpPageTransformer extends BasePageTransformer {

    /* renamed from: c */
    private static final float f55548c = 15.0f;

    /* renamed from: d */
    private float f55549d;

    public RotateUpPageTransformer() {
        this.f55549d = f55548c;
    }

    public RotateUpPageTransformer(float f) {
        this(f, NonPageTransformer.f55545a);
    }

    public RotateUpPageTransformer(ViewPager.PageTransformer pageTransformer) {
        this(f55548c, pageTransformer);
    }

    public RotateUpPageTransformer(float f, ViewPager.PageTransformer pageTransformer) {
        this.f55549d = f55548c;
        this.f55549d = f;
        this.f55544a = pageTransformer;
    }

    @Override // com.zhy.magicviewpager.transformer.BasePageTransformer
    @TargetApi(11)
    /* renamed from: a */
    public void mo18245a(View view, float f) {
        if (f < -1.0f) {
            view.setRotation(this.f55549d);
            view.setPivotX(view.getWidth());
            view.setPivotY(0.0f);
        } else if (f > 1.0f) {
            view.setRotation(-this.f55549d);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
        } else if (f < 0.0f) {
            view.setPivotX(view.getWidth() * (((-f) * 0.5f) + 0.5f));
            view.setPivotY(0.0f);
            view.setRotation((-this.f55549d) * f);
        } else {
            view.setPivotX(view.getWidth() * 0.5f * (1.0f - f));
            view.setPivotY(0.0f);
            view.setRotation((-this.f55549d) * f);
        }
    }
}
