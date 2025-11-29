package com.zhy.magicviewpager.transformer;

import android.annotation.TargetApi;
import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public abstract class BasePageTransformer implements ViewPager.PageTransformer {

    /* renamed from: b */
    public static final float f55543b = 0.5f;

    /* renamed from: a */
    protected ViewPager.PageTransformer f55544a = NonPageTransformer.f55545a;

    /* renamed from: a */
    protected abstract void mo18245a(View view, float f);

    @Override // android.support.p019v4.view.ViewPager.PageTransformer
    @TargetApi(11)
    public void transformPage(View view, float f) {
        ViewPager.PageTransformer pageTransformer = this.f55544a;
        if (pageTransformer != null) {
            pageTransformer.transformPage(view, f);
        }
        mo18245a(view, f);
    }
}
