package com.wasai.apk.banner;

import android.support.p025v4.view.ViewPager;
import android.view.View;

/* renamed from: com.wasai.apk.banner.a */
/* loaded from: classes2.dex */
public class CoverModeTransformer implements ViewPager.AbstractC0468g {

    /* renamed from: d */
    private int f22018d;

    /* renamed from: g */
    private ViewPager f22021g;

    /* renamed from: a */
    private float f22015a = 0.0f;

    /* renamed from: b */
    private float f22016b = 0.0f;

    /* renamed from: c */
    private float f22017c = 0.0f;

    /* renamed from: e */
    private float f22019e = 1.0f;

    /* renamed from: f */
    private float f22020f = 0.9f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CoverModeTransformer(ViewPager viewPager) {
        this.f22021g = viewPager;
    }

    @Override // android.support.p025v4.view.ViewPager.AbstractC0468g
    /* renamed from: a */
    public void mo4507a(View view, float f) {
        if (this.f22017c == 0.0f) {
            float paddingLeft = this.f22021g.getPaddingLeft();
            this.f22017c = paddingLeft / ((this.f22021g.getMeasuredWidth() - paddingLeft) - this.f22021g.getPaddingRight());
        }
        float f2 = f - this.f22017c;
        if (this.f22016b == 0.0f) {
            this.f22016b = view.getWidth();
            this.f22015a = (((2.0f - this.f22019e) - this.f22020f) * this.f22016b) / 2.0f;
        }
        if (f2 <= -1.0f) {
            view.setTranslationX(this.f22015a + this.f22018d);
            view.setScaleX(this.f22020f);
            view.setScaleY(this.f22020f);
            return;
        }
        double d = f2;
        if (d <= 1.0d) {
            float abs = (this.f22019e - this.f22020f) * Math.abs(1.0f - Math.abs(f2));
            float f3 = (-this.f22015a) * f2;
            if (d <= -0.5d) {
                view.setTranslationX(f3 + ((this.f22018d * Math.abs(Math.abs(f2) - 0.5f)) / 0.5f));
            } else if (f2 <= 0.0f) {
                view.setTranslationX(f3);
            } else if (d >= 0.5d) {
                view.setTranslationX(f3 - ((this.f22018d * Math.abs(Math.abs(f2) - 0.5f)) / 0.5f));
            } else {
                view.setTranslationX(f3);
            }
            view.setScaleX(this.f22020f + abs);
            view.setScaleY(abs + this.f22020f);
            return;
        }
        view.setScaleX(this.f22020f);
        view.setScaleY(this.f22020f);
        view.setTranslationX((-this.f22015a) - this.f22018d);
    }
}
