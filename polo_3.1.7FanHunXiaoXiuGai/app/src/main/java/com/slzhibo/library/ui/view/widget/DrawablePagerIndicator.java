package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5900a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p397b.C5912a;

/* renamed from: com.slzhibo.library.ui.view.widget.DrawablePagerIndicator */
/* loaded from: classes2.dex */
public class DrawablePagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public int f8092b;

    /* renamed from: c */
    public Drawable f8093c;

    /* renamed from: f */
    public float f8096f;

    /* renamed from: g */
    public float f8097g;

    /* renamed from: h */
    public float f8098h;

    /* renamed from: i */
    public float f8099i;

    /* renamed from: j */
    public List<C5912a> f8100j;

    /* renamed from: d */
    public Interpolator f8094d = new LinearInterpolator();

    /* renamed from: e */
    public Interpolator f8095e = new LinearInterpolator();

    /* renamed from: k */
    public Rect f8101k = new Rect();

    public DrawablePagerIndicator(Context context) {
        super(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    /* renamed from: a */
    public void mo2067a(List<C5912a> list) {
        this.f8100j = list;
    }

    public float getDrawableHeight() {
        return this.f8096f;
    }

    public float getDrawableWidth() {
        return this.f8097g;
    }

    public Interpolator getEndInterpolator() {
        return this.f8095e;
    }

    public Drawable getIndicatorDrawable() {
        return this.f8093c;
    }

    public int getMode() {
        return this.f8092b;
    }

    public Interpolator getStartInterpolator() {
        return this.f8094d;
    }

    public float getXOffset() {
        return this.f8099i;
    }

    public float getYOffset() {
        return this.f8098h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = this.f8093c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<C5912a> list;
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.f8093c != null && (list = this.f8100j) != null && !list.isEmpty()) {
            C5912a a = C5900a.m2096a(this.f8100j, i);
            C5912a a2 = C5900a.m2096a(this.f8100j, i + 1);
            int i3 = this.f8092b;
            if (i3 == 0) {
                float f6 = this.f8099i;
                f5 = a.f19684a + f6;
                f4 = a2.f19684a + f6;
                f2 = a.f19686c - f6;
                f3 = a2.f19686c - f6;
                Rect rect = this.f8101k;
                rect.top = (int) this.f8098h;
                rect.bottom = (int) (getHeight() - this.f8098h);
            } else if (i3 == 1) {
                float f7 = this.f8099i;
                f5 = a.f19688e + f7;
                f4 = a2.f19688e + f7;
                f2 = a.f19690g - f7;
                f3 = a2.f19690g - f7;
                Rect rect2 = this.f8101k;
                float f8 = this.f8098h;
                rect2.top = (int) (a.f19689f - f8);
                rect2.bottom = (int) (a.f19691h + f8);
            } else {
                f5 = a.f19684a + ((a.m2061b() - this.f8097g) / 2.0f);
                f4 = a2.f19684a + ((a2.m2061b() - this.f8097g) / 2.0f);
                f2 = ((a.m2061b() + this.f8097g) / 2.0f) + a.f19684a;
                f3 = ((a2.m2061b() + this.f8097g) / 2.0f) + a2.f19684a;
                this.f8101k.top = (int) ((getHeight() - this.f8096f) - this.f8098h);
                this.f8101k.bottom = (int) (getHeight() - this.f8098h);
            }
            this.f8101k.left = (int) (f5 + ((f4 - f5) * this.f8094d.getInterpolation(f)));
            this.f8101k.right = (int) (f2 + ((f3 - f2) * this.f8095e.getInterpolation(f)));
            this.f8093c.setBounds(this.f8101k);
            invalidate();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setDrawableHeight(float f) {
        this.f8096f = f;
    }

    public void setDrawableWidth(float f) {
        this.f8097g = f;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f8095e = interpolator;
    }

    public void setIndicatorDrawable(Drawable drawable) {
        this.f8093c = drawable;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.f8092b = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f8094d = interpolator;
    }

    public void setXOffset(float f) {
        this.f8099i = f;
    }

    public void setYOffset(float f) {
        this.f8098h = f;
    }
}
