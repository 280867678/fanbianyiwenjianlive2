package com.comod.view.magicindicator.ext.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p067e.p130f.p148b.p149a.FragmentContainerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p154b.PositionData;

/* loaded from: classes.dex */
public class CommonPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public int f1915b;

    /* renamed from: c */
    public Drawable f1916c;

    /* renamed from: f */
    public float f1919f;

    /* renamed from: g */
    public float f1920g;

    /* renamed from: h */
    public float f1921h;

    /* renamed from: i */
    public float f1922i;

    /* renamed from: j */
    public List<PositionData> f1923j;

    /* renamed from: d */
    public Interpolator f1917d = new LinearInterpolator();

    /* renamed from: e */
    public Interpolator f1918e = new LinearInterpolator();

    /* renamed from: k */
    public Rect f1924k = new Rect();

    public CommonPagerIndicator(Context context) {
        super(context);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    /* renamed from: a */
    public void mo8980a(List<PositionData> list) {
        this.f1923j = list;
    }

    public float getDrawableHeight() {
        return this.f1919f;
    }

    public float getDrawableWidth() {
        return this.f1920g;
    }

    public Interpolator getEndInterpolator() {
        return this.f1918e;
    }

    public Drawable getIndicatorDrawable() {
        return this.f1916c;
    }

    public int getMode() {
        return this.f1915b;
    }

    public Interpolator getStartInterpolator() {
        return this.f1917d;
    }

    public float getXOffset() {
        return this.f1922i;
    }

    public float getYOffset() {
        return this.f1921h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = this.f1916c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list;
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.f1916c != null && (list = this.f1923j) != null && !list.isEmpty()) {
            PositionData a = FragmentContainerHelper.m9009a(this.f1923j, i);
            PositionData a2 = FragmentContainerHelper.m9009a(this.f1923j, i + 1);
            int i3 = this.f1915b;
            if (i3 == 0) {
                float f6 = this.f1922i;
                f5 = a.f13256a + f6;
                f4 = a2.f13256a + f6;
                f2 = a.f13258c - f6;
                f3 = a2.f13258c - f6;
                Rect rect = this.f1924k;
                rect.top = (int) this.f1921h;
                rect.bottom = (int) (getHeight() - this.f1921h);
            } else if (i3 == 1) {
                float f7 = this.f1922i;
                f5 = a.f13260e + f7;
                f4 = a2.f13260e + f7;
                f2 = a.f13262g - f7;
                f3 = a2.f13262g - f7;
                Rect rect2 = this.f1924k;
                float f8 = this.f1921h;
                rect2.top = (int) (a.f13261f - f8);
                rect2.bottom = (int) (a.f13263h + f8);
            } else {
                f5 = a.f13256a + ((a.m8974b() - this.f1920g) / 2.0f);
                f4 = a2.f13256a + ((a2.m8974b() - this.f1920g) / 2.0f);
                f2 = ((a.m8974b() + this.f1920g) / 2.0f) + a.f13256a;
                f3 = ((a2.m8974b() + this.f1920g) / 2.0f) + a2.f13256a;
                this.f1924k.top = (int) ((getHeight() - this.f1919f) - this.f1921h);
                this.f1924k.bottom = (int) (getHeight() - this.f1921h);
            }
            this.f1924k.left = (int) (f5 + ((f4 - f5) * this.f1917d.getInterpolation(f)));
            this.f1924k.right = (int) (f2 + ((f3 - f2) * this.f1918e.getInterpolation(f)));
            this.f1916c.setBounds(this.f1924k);
            invalidate();
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setDrawableHeight(float f) {
        this.f1919f = f;
    }

    public void setDrawableWidth(float f) {
        this.f1920g = f;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f1918e = interpolator;
    }

    public void setIndicatorDrawable(Drawable drawable) {
        this.f1916c = drawable;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.f1915b = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1917d = interpolator;
    }

    public void setXOffset(float f) {
        this.f1922i = f;
    }

    public void setYOffset(float f) {
        this.f1921h = f;
    }
}
