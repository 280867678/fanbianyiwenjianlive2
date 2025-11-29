package com.zhy.magicviewpager.transformer;

import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public class NonPageTransformer implements ViewPager.PageTransformer {

    /* renamed from: a */
    public static final ViewPager.PageTransformer f55545a = new NonPageTransformer();

    @Override // android.support.p019v4.view.ViewPager.PageTransformer
    public void transformPage(View view, float f) {
        view.setScaleX(0.999f);
    }
}
