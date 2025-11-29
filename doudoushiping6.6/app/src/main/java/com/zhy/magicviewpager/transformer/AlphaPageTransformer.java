package com.zhy.magicviewpager.transformer;

import android.annotation.TargetApi;
import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public class AlphaPageTransformer extends BasePageTransformer {

    /* renamed from: c */
    private static final float f55541c = 0.5f;

    /* renamed from: d */
    private float f55542d;

    public AlphaPageTransformer() {
        this.f55542d = 0.5f;
    }

    public AlphaPageTransformer(float f) {
        this(f, NonPageTransformer.f55545a);
    }

    public AlphaPageTransformer(ViewPager.PageTransformer pageTransformer) {
        this(0.5f, pageTransformer);
    }

    public AlphaPageTransformer(float f, ViewPager.PageTransformer pageTransformer) {
        this.f55542d = 0.5f;
        this.f55542d = f;
        this.f55544a = pageTransformer;
    }

    @Override // com.zhy.magicviewpager.transformer.BasePageTransformer
    @TargetApi(11)
    /* renamed from: a */
    public void mo18245a(View view, float f) {
        view.setScaleX(0.999f);
        if (f < -1.0f) {
            view.setAlpha(this.f55542d);
        } else if (f > 1.0f) {
            view.setAlpha(this.f55542d);
        } else if (f < 0.0f) {
            float f2 = this.f55542d;
            view.setAlpha(f2 + ((1.0f - f2) * (f + 1.0f)));
        } else {
            float f3 = this.f55542d;
            view.setAlpha(f3 + ((1.0f - f3) * (1.0f - f)));
        }
    }
}
