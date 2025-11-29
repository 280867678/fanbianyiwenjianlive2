package com.zhy.magicviewpager.transformer;

import android.annotation.TargetApi;
import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public class RotateYTransformer extends BasePageTransformer {

    /* renamed from: c */
    private static final float f55550c = 35.0f;

    /* renamed from: d */
    private float f55551d;

    public RotateYTransformer() {
        this.f55551d = f55550c;
    }

    public RotateYTransformer(float f) {
        this(f, NonPageTransformer.f55545a);
    }

    public RotateYTransformer(ViewPager.PageTransformer pageTransformer) {
        this(f55550c, pageTransformer);
    }

    public RotateYTransformer(float f, ViewPager.PageTransformer pageTransformer) {
        this.f55551d = f55550c;
        this.f55551d = f;
        this.f55544a = pageTransformer;
    }

    @Override // com.zhy.magicviewpager.transformer.BasePageTransformer
    @TargetApi(11)
    /* renamed from: a */
    public void mo18245a(View view, float f) {
        view.setPivotY(view.getHeight() / 2);
        if (f < -1.0f) {
            view.setRotationY(this.f55551d * (-1.0f));
            view.setPivotX(view.getWidth());
        } else if (f <= 1.0f) {
            view.setRotationY(this.f55551d * f);
            if (f < 0.0f) {
                view.setPivotX(view.getWidth() * (((-f) * 0.5f) + 0.5f));
                view.setPivotX(view.getWidth());
                return;
            }
            view.setPivotX(view.getWidth() * 0.5f * (1.0f - f));
            view.setPivotX(0.0f);
        } else {
            view.setRotationY(this.f55551d * 1.0f);
            view.setPivotX(0.0f);
        }
    }
}
