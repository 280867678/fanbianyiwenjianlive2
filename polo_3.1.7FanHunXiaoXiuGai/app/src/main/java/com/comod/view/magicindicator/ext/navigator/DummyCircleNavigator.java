package com.comod.view.magicindicator.ext.navigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import p067e.p130f.p148b.p149a.p150d.IPagerNavigator;
import p067e.p130f.p148b.p149a.p151e.UIUtil;

/* loaded from: classes.dex */
public class DummyCircleNavigator extends View implements IPagerNavigator {

    /* renamed from: b */
    public int f1925b;

    /* renamed from: c */
    public int f1926c;

    /* renamed from: d */
    public int f1927d;

    /* renamed from: e */
    public int f1928e;

    /* renamed from: f */
    public int f1929f;

    /* renamed from: g */
    public int f1930g;

    /* renamed from: h */
    public List<PointF> f1931h = new ArrayList();

    /* renamed from: i */
    public Paint f1932i = new Paint(1);

    public DummyCircleNavigator(Context context) {
        super(context);
        this.f1925b = UIUtil.m8988a(context, 3.0d);
        this.f1928e = UIUtil.m8988a(context, 8.0d);
        this.f1927d = UIUtil.m8988a(context, 1.0d);
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    /* renamed from: a */
    public void mo8991a() {
    }

    /* renamed from: a */
    public final void m19965a(Canvas canvas) {
        this.f1932i.setStyle(Paint.Style.STROKE);
        this.f1932i.setStrokeWidth(this.f1927d);
        this.f1932i.setColor(this.f1926c);
        int size = this.f1931h.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = this.f1931h.get(i);
            canvas.drawCircle(pointF.x, pointF.y, this.f1925b, this.f1932i);
        }
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    /* renamed from: b */
    public void mo8990b() {
    }

    /* renamed from: b */
    public final void m19964b(Canvas canvas) {
        this.f1932i.setStyle(Paint.Style.FILL);
        if (this.f1931h.size() > 0) {
            canvas.drawCircle(this.f1931h.get(this.f1930g).x, getHeight() / 2, this.f1925b, this.f1932i);
        }
    }

    /* renamed from: c */
    public final void m19963c() {
        this.f1931h.clear();
        if (this.f1929f > 0) {
            int height = getHeight() / 2;
            int i = this.f1929f;
            int i2 = this.f1925b;
            int i3 = this.f1928e;
            int i4 = (i * i2 * 2) + ((i - 1) * i3);
            int i5 = (i2 * 2) + i3;
            int width = ((getWidth() - i4) / 2) + this.f1925b;
            for (int i6 = 0; i6 < this.f1929f; i6++) {
                this.f1931h.add(new PointF(width, height));
                width += i5;
            }
        }
    }

    public int getCircleColor() {
        return this.f1926c;
    }

    public int getCircleCount() {
        return this.f1929f;
    }

    public int getCircleSpacing() {
        return this.f1928e;
    }

    public int getCurrentIndex() {
        return this.f1930g;
    }

    public int getRadius() {
        return this.f1925b;
    }

    public int getStrokeWidth() {
        return this.f1927d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        m19965a(canvas);
        m19964b(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m19963c();
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageSelected(int i) {
        this.f1930g = i;
        invalidate();
    }

    public void setCircleColor(int i) {
        this.f1926c = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.f1929f = i;
    }

    public void setCircleSpacing(int i) {
        this.f1928e = i;
        m19963c();
        invalidate();
    }

    public void setRadius(int i) {
        this.f1925b = i;
        m19963c();
        invalidate();
    }

    public void setStrokeWidth(int i) {
        this.f1927d = i;
        invalidate();
    }
}
