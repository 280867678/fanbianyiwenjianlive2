package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p067e.p130f.p148b.p149a.FragmentContainerHelper;
import p067e.p130f.p148b.p149a.p151e.UIUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p154b.PositionData;

/* loaded from: classes.dex */
public class WrapPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public int f1889b;

    /* renamed from: c */
    public int f1890c;

    /* renamed from: d */
    public int f1891d;

    /* renamed from: e */
    public float f1892e;

    /* renamed from: h */
    public List<PositionData> f1895h;

    /* renamed from: i */
    public Paint f1896i;

    /* renamed from: k */
    public boolean f1898k;

    /* renamed from: f */
    public Interpolator f1893f = new LinearInterpolator();

    /* renamed from: g */
    public Interpolator f1894g = new LinearInterpolator();

    /* renamed from: j */
    public RectF f1897j = new RectF();

    public WrapPagerIndicator(Context context) {
        super(context);
        m19975a(context);
    }

    /* renamed from: a */
    public final void m19975a(Context context) {
        this.f1896i = new Paint(1);
        this.f1896i.setStyle(Paint.Style.FILL);
        this.f1889b = UIUtil.m8988a(context, 6.0d);
        this.f1890c = UIUtil.m8988a(context, 10.0d);
    }

    public Interpolator getEndInterpolator() {
        return this.f1894g;
    }

    public int getFillColor() {
        return this.f1891d;
    }

    public int getHorizontalPadding() {
        return this.f1890c;
    }

    public Paint getPaint() {
        return this.f1896i;
    }

    public float getRoundRadius() {
        return this.f1892e;
    }

    public Interpolator getStartInterpolator() {
        return this.f1893f;
    }

    public int getVerticalPadding() {
        return this.f1889b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f1896i.setColor(this.f1891d);
        RectF rectF = this.f1897j;
        float f = this.f1892e;
        canvas.drawRoundRect(rectF, f, f, this.f1896i);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.f1895h;
        if (list != null && !list.isEmpty()) {
            PositionData a = FragmentContainerHelper.m9009a(this.f1895h, i);
            PositionData a2 = FragmentContainerHelper.m9009a(this.f1895h, i + 1);
            RectF rectF = this.f1897j;
            int i3 = a.f13260e;
            rectF.left = (i3 - this.f1890c) + ((a2.f13260e - i3) * this.f1894g.getInterpolation(f));
            RectF rectF2 = this.f1897j;
            rectF2.top = a.f13261f - this.f1889b;
            int i4 = a.f13262g;
            rectF2.right = this.f1890c + i4 + ((a2.f13262g - i4) * this.f1893f.getInterpolation(f));
            RectF rectF3 = this.f1897j;
            rectF3.bottom = a.f13263h + this.f1889b;
            if (!this.f1898k) {
                this.f1892e = rectF3.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f1894g = interpolator;
        if (this.f1894g == null) {
            this.f1894g = new LinearInterpolator();
        }
    }

    public void setFillColor(int i) {
        this.f1891d = i;
    }

    public void setHorizontalPadding(int i) {
        this.f1890c = i;
    }

    public void setRoundRadius(float f) {
        this.f1892e = f;
        this.f1898k = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1893f = interpolator;
        if (this.f1893f == null) {
            this.f1893f = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i) {
        this.f1889b = i;
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    /* renamed from: a */
    public void mo8980a(List<PositionData> list) {
        this.f1895h = list;
    }
}
