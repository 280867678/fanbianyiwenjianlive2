package com.zhouwei.mzbanner.transformer;

import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public class CoverModeTransformer implements ViewPager.PageTransformer {

    /* renamed from: d */
    private int f55530d;

    /* renamed from: g */
    private ViewPager f55533g;

    /* renamed from: a */
    private float f55527a = 0.0f;

    /* renamed from: b */
    private float f55528b = 0.0f;

    /* renamed from: c */
    private float f55529c = 0.0f;

    /* renamed from: e */
    private float f55531e = 1.0f;

    /* renamed from: f */
    private float f55532f = 0.9f;

    public CoverModeTransformer(ViewPager viewPager) {
        this.f55533g = viewPager;
    }

    @Override // android.support.p019v4.view.ViewPager.PageTransformer
    public void transformPage(View view, float f) {
        if (this.f55529c == 0.0f) {
            float paddingLeft = this.f55533g.getPaddingLeft();
            this.f55529c = paddingLeft / ((this.f55533g.getMeasuredWidth() - paddingLeft) - this.f55533g.getPaddingRight());
        }
        float f2 = f - this.f55529c;
        if (this.f55528b == 0.0f) {
            this.f55528b = view.getWidth();
            this.f55527a = (((2.0f - this.f55531e) - this.f55532f) * this.f55528b) / 2.0f;
        }
        if (f2 <= -1.0f) {
            view.setTranslationX(this.f55527a + this.f55530d);
            view.setScaleX(this.f55532f);
            view.setScaleY(this.f55532f);
            return;
        }
        double d = f2;
        if (d <= 1.0d) {
            float abs = (this.f55531e - this.f55532f) * Math.abs(1.0f - Math.abs(f2));
            float f3 = (-this.f55527a) * f2;
            if (d <= -0.5d) {
                view.setTranslationX(f3 + ((this.f55530d * Math.abs(Math.abs(f2) - 0.5f)) / 0.5f));
            } else if (f2 <= 0.0f) {
                view.setTranslationX(f3);
            } else if (d >= 0.5d) {
                view.setTranslationX(f3 - ((this.f55530d * Math.abs(Math.abs(f2) - 0.5f)) / 0.5f));
            } else {
                view.setTranslationX(f3);
            }
            view.setScaleX(this.f55532f + abs);
            view.setScaleY(abs + this.f55532f);
            return;
        }
        view.setScaleX(this.f55532f);
        view.setScaleY(this.f55532f);
        view.setTranslationX((-this.f55527a) - this.f55530d);
    }
}
