package com.zhy.magicviewpager.transformer;

import android.annotation.TargetApi;
import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public class ScaleInTransformer extends BasePageTransformer {

    /* renamed from: c */
    private static final float f55552c = 0.85f;

    /* renamed from: d */
    private float f55553d;

    public ScaleInTransformer() {
        this.f55553d = f55552c;
    }

    public ScaleInTransformer(float f) {
        this(f, NonPageTransformer.f55545a);
    }

    public ScaleInTransformer(ViewPager.PageTransformer pageTransformer) {
        this(f55552c, pageTransformer);
    }

    public ScaleInTransformer(float f, ViewPager.PageTransformer pageTransformer) {
        this.f55553d = f55552c;
        this.f55553d = f;
        this.f55544a = pageTransformer;
    }

    @Override // com.zhy.magicviewpager.transformer.BasePageTransformer
    @TargetApi(11)
    /* renamed from: a */
    public void mo18245a(View view, float f) {
        int width = view.getWidth();
        view.setPivotY(view.getHeight() / 2);
        view.setPivotX(width / 2);
        if (f < -1.0f) {
            view.setScaleX(this.f55553d);
            view.setScaleY(this.f55553d);
            view.setPivotX(width);
        } else if (f > 1.0f) {
            view.setPivotX(0.0f);
            view.setScaleX(this.f55553d);
            view.setScaleY(this.f55553d);
        } else if (f < 0.0f) {
            float f2 = this.f55553d;
            float f3 = ((f + 1.0f) * (1.0f - f2)) + f2;
            view.setScaleX(f3);
            view.setScaleY(f3);
            view.setPivotX(width * (((-f) * 0.5f) + 0.5f));
        } else {
            float f4 = 1.0f - f;
            float f5 = this.f55553d;
            float f6 = ((1.0f - f5) * f4) + f5;
            view.setScaleX(f6);
            view.setScaleY(f6);
            view.setPivotX(width * f4 * 0.5f);
        }
    }
}
