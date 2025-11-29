package com.zhy.magicviewpager.transformer;

import android.annotation.TargetApi;
import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public class RotateDownPageTransformer extends BasePageTransformer {

    /* renamed from: c */
    private static final float f55546c = 15.0f;

    /* renamed from: d */
    private float f55547d;

    public RotateDownPageTransformer() {
        this.f55547d = f55546c;
    }

    public RotateDownPageTransformer(float f) {
        this(f, NonPageTransformer.f55545a);
    }

    public RotateDownPageTransformer(ViewPager.PageTransformer pageTransformer) {
        this(f55546c, pageTransformer);
    }

    public RotateDownPageTransformer(float f, ViewPager.PageTransformer pageTransformer) {
        this.f55547d = f55546c;
        this.f55544a = pageTransformer;
        this.f55547d = f;
    }

    @Override // com.zhy.magicviewpager.transformer.BasePageTransformer
    @TargetApi(11)
    /* renamed from: a */
    public void mo18245a(View view, float f) {
        if (f < -1.0f) {
            view.setRotation(this.f55547d * (-1.0f));
            view.setPivotX(view.getWidth());
            view.setPivotY(view.getHeight());
        } else if (f > 1.0f) {
            view.setRotation(this.f55547d);
            view.setPivotX(view.getWidth() * 0);
            view.setPivotY(view.getHeight());
        } else if (f < 0.0f) {
            view.setPivotX(view.getWidth() * (((-f) * 0.5f) + 0.5f));
            view.setPivotY(view.getHeight());
            view.setRotation(this.f55547d * f);
        } else {
            view.setPivotX(view.getWidth() * 0.5f * (1.0f - f));
            view.setPivotY(view.getHeight());
            view.setRotation(this.f55547d * f);
        }
    }
}
