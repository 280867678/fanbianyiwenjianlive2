package com.wasai.apk.banner;

import android.support.p025v4.view.ViewPager;
import android.view.View;

/* renamed from: com.wasai.apk.banner.d */
/* loaded from: classes2.dex */
public class ScaleYTransformer implements ViewPager.AbstractC0468g {
    @Override // android.support.p025v4.view.ViewPager.AbstractC0468g
    /* renamed from: a */
    public void mo4507a(View view, float f) {
        if (f < -1.0f) {
            view.setScaleY(0.9f);
        } else if (f <= 1.0f) {
            view.setScaleY(Math.max(0.9f, 1.0f - Math.abs(f)));
        } else {
            view.setScaleY(0.9f);
        }
    }
}
