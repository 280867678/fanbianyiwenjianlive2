package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5900a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5907b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p397b.C5912a;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.WrapPagerIndicator */
/* loaded from: classes2.dex */
public class WrapPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public int f8820b;

    /* renamed from: c */
    public int f8821c;

    /* renamed from: d */
    public int f8822d;

    /* renamed from: e */
    public float f8823e;

    /* renamed from: h */
    public List<C5912a> f8826h;

    /* renamed from: i */
    public Paint f8827i;

    /* renamed from: k */
    public boolean f8829k;

    /* renamed from: f */
    public Interpolator f8824f = new LinearInterpolator();

    /* renamed from: g */
    public Interpolator f8825g = new LinearInterpolator();

    /* renamed from: j */
    public RectF f8828j = new RectF();

    public WrapPagerIndicator(Context context) {
        super(context);
        m13826a(context);
    }

    /* renamed from: a */
    public final void m13826a(Context context) {
        this.f8827i = new Paint(1);
        this.f8827i.setStyle(Paint.Style.FILL);
        this.f8820b = C5907b.m2075a(context, 6.0d);
        this.f8821c = C5907b.m2075a(context, 10.0d);
    }

    public Interpolator getEndInterpolator() {
        return this.f8825g;
    }

    public int getFillColor() {
        return this.f8822d;
    }

    public int getHorizontalPadding() {
        return this.f8821c;
    }

    public Paint getPaint() {
        return this.f8827i;
    }

    public float getRoundRadius() {
        return this.f8823e;
    }

    public Interpolator getStartInterpolator() {
        return this.f8824f;
    }

    public int getVerticalPadding() {
        return this.f8820b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f8827i.setColor(this.f8822d);
        RectF rectF = this.f8828j;
        float f = this.f8823e;
        canvas.drawRoundRect(rectF, f, f, this.f8827i);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<C5912a> list = this.f8826h;
        if (list != null && !list.isEmpty()) {
            C5912a a = C5900a.m2096a(this.f8826h, i);
            C5912a a2 = C5900a.m2096a(this.f8826h, i + 1);
            RectF rectF = this.f8828j;
            int i3 = a.f19688e;
            rectF.left = (i3 - this.f8821c) + ((a2.f19688e - i3) * this.f8825g.getInterpolation(f));
            RectF rectF2 = this.f8828j;
            rectF2.top = a.f19689f - this.f8820b;
            int i4 = a.f19690g;
            rectF2.right = this.f8821c + i4 + ((a2.f19690g - i4) * this.f8824f.getInterpolation(f));
            RectF rectF3 = this.f8828j;
            rectF3.bottom = a.f19691h + this.f8820b;
            if (!this.f8829k) {
                this.f8823e = rectF3.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f8825g = interpolator;
        if (this.f8825g == null) {
            this.f8825g = new LinearInterpolator();
        }
    }

    public void setFillColor(int i) {
        this.f8822d = i;
    }

    public void setHorizontalPadding(int i) {
        this.f8821c = i;
    }

    public void setRoundRadius(float f) {
        this.f8823e = f;
        this.f8829k = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f8824f = interpolator;
        if (this.f8824f == null) {
            this.f8824f = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i) {
        this.f8820b = i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    /* renamed from: a */
    public void mo2067a(List<C5912a> list) {
        this.f8826h = list;
    }
}
