package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p067e.p130f.p148b.p149a.FragmentContainerHelper;
import p067e.p130f.p148b.p149a.p151e.UIUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p154b.PositionData;

/* loaded from: classes.dex */
public class TriangularPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public List<PositionData> f1878b;

    /* renamed from: c */
    public Paint f1879c;

    /* renamed from: d */
    public int f1880d;

    /* renamed from: e */
    public int f1881e;

    /* renamed from: f */
    public int f1882f;

    /* renamed from: g */
    public int f1883g;

    /* renamed from: h */
    public boolean f1884h;

    /* renamed from: i */
    public float f1885i;

    /* renamed from: j */
    public Path f1886j = new Path();

    /* renamed from: k */
    public Interpolator f1887k = new LinearInterpolator();

    /* renamed from: l */
    public float f1888l;

    public TriangularPagerIndicator(Context context) {
        super(context);
        m19976a(context);
    }

    /* renamed from: a */
    public final void m19976a(Context context) {
        this.f1879c = new Paint(1);
        this.f1879c.setStyle(Paint.Style.FILL);
        this.f1880d = UIUtil.m8988a(context, 3.0d);
        this.f1883g = UIUtil.m8988a(context, 14.0d);
        this.f1882f = UIUtil.m8988a(context, 8.0d);
    }

    public int getLineColor() {
        return this.f1881e;
    }

    public int getLineHeight() {
        return this.f1880d;
    }

    public Interpolator getStartInterpolator() {
        return this.f1887k;
    }

    public int getTriangleHeight() {
        return this.f1882f;
    }

    public int getTriangleWidth() {
        return this.f1883g;
    }

    public float getYOffset() {
        return this.f1885i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f1879c.setColor(this.f1881e);
        if (this.f1884h) {
            canvas.drawRect(0.0f, (getHeight() - this.f1885i) - this.f1882f, getWidth(), ((getHeight() - this.f1885i) - this.f1882f) + this.f1880d, this.f1879c);
        } else {
            canvas.drawRect(0.0f, (getHeight() - this.f1880d) - this.f1885i, getWidth(), getHeight() - this.f1885i, this.f1879c);
        }
        this.f1886j.reset();
        if (this.f1884h) {
            this.f1886j.moveTo(this.f1888l - (this.f1883g / 2), (getHeight() - this.f1885i) - this.f1882f);
            this.f1886j.lineTo(this.f1888l, getHeight() - this.f1885i);
            this.f1886j.lineTo(this.f1888l + (this.f1883g / 2), (getHeight() - this.f1885i) - this.f1882f);
        } else {
            this.f1886j.moveTo(this.f1888l - (this.f1883g / 2), getHeight() - this.f1885i);
            this.f1886j.lineTo(this.f1888l, (getHeight() - this.f1882f) - this.f1885i);
            this.f1886j.lineTo(this.f1888l + (this.f1883g / 2), getHeight() - this.f1885i);
        }
        this.f1886j.close();
        canvas.drawPath(this.f1886j, this.f1879c);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.f1878b;
        if (list != null && !list.isEmpty()) {
            PositionData a = FragmentContainerHelper.m9009a(this.f1878b, i);
            PositionData a2 = FragmentContainerHelper.m9009a(this.f1878b, i + 1);
            int i3 = a.f13256a;
            float f2 = i3 + ((a.f13258c - i3) / 2);
            int i4 = a2.f13256a;
            this.f1888l = f2 + (((i4 + ((a2.f13258c - i4) / 2)) - f2) * this.f1887k.getInterpolation(f));
            invalidate();
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setLineColor(int i) {
        this.f1881e = i;
    }

    public void setLineHeight(int i) {
        this.f1880d = i;
    }

    public void setReverse(boolean z) {
        this.f1884h = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1887k = interpolator;
        if (this.f1887k == null) {
            this.f1887k = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i) {
        this.f1882f = i;
    }

    public void setTriangleWidth(int i) {
        this.f1883g = i;
    }

    public void setYOffset(float f) {
        this.f1885i = f;
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    /* renamed from: a */
    public void mo8980a(List<PositionData> list) {
        this.f1878b = list;
    }
}
