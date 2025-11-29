package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.List;
import p067e.p130f.p148b.p149a.FragmentContainerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p154b.PositionData;

/* loaded from: classes.dex */
public class TestPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public Paint f1872b;

    /* renamed from: c */
    public int f1873c;

    /* renamed from: d */
    public int f1874d;

    /* renamed from: e */
    public RectF f1875e = new RectF();

    /* renamed from: f */
    public RectF f1876f = new RectF();

    /* renamed from: g */
    public List<PositionData> f1877g;

    public TestPagerIndicator(Context context) {
        super(context);
        m19977a(context);
    }

    /* renamed from: a */
    public final void m19977a(Context context) {
        this.f1872b = new Paint(1);
        this.f1872b.setStyle(Paint.Style.STROKE);
        this.f1873c = -65536;
        this.f1874d = -16711936;
    }

    public int getInnerRectColor() {
        return this.f1874d;
    }

    public int getOutRectColor() {
        return this.f1873c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f1872b.setColor(this.f1873c);
        canvas.drawRect(this.f1875e, this.f1872b);
        this.f1872b.setColor(this.f1874d);
        canvas.drawRect(this.f1876f, this.f1872b);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.f1877g;
        if (list != null && !list.isEmpty()) {
            PositionData a = FragmentContainerHelper.m9009a(this.f1877g, i);
            PositionData a2 = FragmentContainerHelper.m9009a(this.f1877g, i + 1);
            RectF rectF = this.f1875e;
            int i3 = a.f13256a;
            rectF.left = i3 + ((a2.f13256a - i3) * f);
            int i4 = a.f13257b;
            rectF.top = i4 + ((a2.f13257b - i4) * f);
            int i5 = a.f13258c;
            rectF.right = i5 + ((a2.f13258c - i5) * f);
            int i6 = a.f13259d;
            rectF.bottom = i6 + ((a2.f13259d - i6) * f);
            RectF rectF2 = this.f1876f;
            int i7 = a.f13260e;
            rectF2.left = i7 + ((a2.f13260e - i7) * f);
            int i8 = a.f13261f;
            rectF2.top = i8 + ((a2.f13261f - i8) * f);
            int i9 = a.f13262g;
            rectF2.right = i9 + ((a2.f13262g - i9) * f);
            int i10 = a.f13263h;
            rectF2.bottom = i10 + ((a2.f13263h - i10) * f);
            invalidate();
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setInnerRectColor(int i) {
        this.f1874d = i;
    }

    public void setOutRectColor(int i) {
        this.f1873c = i;
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    /* renamed from: a */
    public void mo8980a(List<PositionData> list) {
        this.f1877g = list;
    }
}
