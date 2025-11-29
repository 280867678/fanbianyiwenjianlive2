package com.one.cucumber.widget.banner;

import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes4.dex */
public class ScaleYTransformer implements ViewPager.PageTransformer {

    /* renamed from: a */
    private static final float f37719a = 0.9f;

    @Override // android.support.p019v4.view.ViewPager.PageTransformer
    public void transformPage(View view, float f) {
        view.setScaleY(1.0f);
    }
}
