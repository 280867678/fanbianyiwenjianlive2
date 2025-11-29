package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5900a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5906a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5907b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p397b.C5912a;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator */
/* loaded from: classes2.dex */
public class LinePagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public int f8791b;

    /* renamed from: e */
    public float f8794e;

    /* renamed from: f */
    public float f8795f;

    /* renamed from: g */
    public float f8796g;

    /* renamed from: h */
    public float f8797h;

    /* renamed from: i */
    public float f8798i;

    /* renamed from: j */
    public Paint f8799j;

    /* renamed from: k */
    public List<C5912a> f8800k;

    /* renamed from: l */
    public List<Integer> f8801l;

    /* renamed from: c */
    public Interpolator f8792c = new LinearInterpolator();

    /* renamed from: d */
    public Interpolator f8793d = new LinearInterpolator();

    /* renamed from: m */
    public RectF f8802m = new RectF();

    public LinePagerIndicator(Context context) {
        super(context);
        m13829a(context);
    }

    /* renamed from: a */
    public final void m13829a(Context context) {
        this.f8799j = new Paint(1);
        this.f8799j.setStyle(Paint.Style.FILL);
        this.f8795f = C5907b.m2075a(context, 3.0d);
        this.f8797h = C5907b.m2075a(context, 10.0d);
    }

    public List<Integer> getColors() {
        return this.f8801l;
    }

    public Interpolator getEndInterpolator() {
        return this.f8793d;
    }

    public float getLineHeight() {
        return this.f8795f;
    }

    public float getLineWidth() {
        return this.f8797h;
    }

    public int getMode() {
        return this.f8791b;
    }

    public Paint getPaint() {
        return this.f8799j;
    }

    public float getRoundRadius() {
        return this.f8798i;
    }

    public Interpolator getStartInterpolator() {
        return this.f8792c;
    }

    public float getXOffset() {
        return this.f8796g;
    }

    public float getYOffset() {
        return this.f8794e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f8802m;
        float f = this.f8798i;
        canvas.drawRoundRect(rectF, f, f, this.f8799j);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        List<C5912a> list = this.f8800k;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f8801l;
            if (list2 != null && list2.size() > 0) {
                this.f8799j.setColor(C5906a.m2076a(f, this.f8801l.get(Math.abs(i) % this.f8801l.size()).intValue(), this.f8801l.get(Math.abs(i + 1) % this.f8801l.size()).intValue()));
            }
            C5912a a = C5900a.m2096a(this.f8800k, i);
            C5912a a2 = C5900a.m2096a(this.f8800k, i + 1);
            int i4 = this.f8791b;
            if (i4 == 0) {
                f6 = this.f8796g;
                f5 = a.f19684a + f6;
                f4 = a2.f19684a + f6;
                f2 = a.f19686c - f6;
                i3 = a2.f19686c;
            } else if (i4 == 1) {
                f6 = this.f8796g;
                f5 = a.f19688e + f6;
                f4 = a2.f19688e + f6;
                f2 = a.f19690g - f6;
                i3 = a2.f19690g;
            } else {
                f5 = a.f19684a + ((a.m2061b() - this.f8797h) / 2.0f);
                f4 = a2.f19684a + ((a2.m2061b() - this.f8797h) / 2.0f);
                f2 = ((a.m2061b() + this.f8797h) / 2.0f) + a.f19684a;
                f3 = ((a2.m2061b() + this.f8797h) / 2.0f) + a2.f19684a;
                this.f8802m.left = f5 + ((f4 - f5) * this.f8792c.getInterpolation(f));
                this.f8802m.right = f2 + ((f3 - f2) * this.f8793d.getInterpolation(f));
                this.f8802m.top = (getHeight() - this.f8795f) - this.f8794e;
                this.f8802m.bottom = getHeight() - this.f8794e;
                invalidate();
            }
            f3 = i3 - f6;
            this.f8802m.left = f5 + ((f4 - f5) * this.f8792c.getInterpolation(f));
            this.f8802m.right = f2 + ((f3 - f2) * this.f8793d.getInterpolation(f));
            this.f8802m.top = (getHeight() - this.f8795f) - this.f8794e;
            this.f8802m.bottom = getHeight() - this.f8794e;
            invalidate();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setColors(Integer... numArr) {
        this.f8801l = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f8793d = interpolator;
        if (this.f8793d == null) {
            this.f8793d = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f) {
        this.f8795f = f;
    }

    public void setLineWidth(float f) {
        this.f8797h = f;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.f8791b = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public void setRoundRadius(float f) {
        this.f8798i = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f8792c = interpolator;
        if (this.f8792c == null) {
            this.f8792c = new LinearInterpolator();
        }
    }

    public void setXOffset(float f) {
        this.f8796g = f;
    }

    public void setYOffset(float f) {
        this.f8794e = f;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    /* renamed from: a */
    public void mo2067a(List<C5912a> list) {
        this.f8800k = list;
    }
}
