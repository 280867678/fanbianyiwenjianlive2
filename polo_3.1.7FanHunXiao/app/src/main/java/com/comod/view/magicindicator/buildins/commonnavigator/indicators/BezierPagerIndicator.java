package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.Arrays;
import java.util.List;
import p067e.p130f.p148b.p149a.FragmentContainerHelper;
import p067e.p130f.p148b.p149a.p151e.ArgbEvaluatorHolder;
import p067e.p130f.p148b.p149a.p151e.UIUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p154b.PositionData;

/* loaded from: classes.dex */
public class BezierPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public List<PositionData> f1829b;

    /* renamed from: c */
    public float f1830c;

    /* renamed from: d */
    public float f1831d;

    /* renamed from: e */
    public float f1832e;

    /* renamed from: f */
    public float f1833f;

    /* renamed from: g */
    public float f1834g;

    /* renamed from: h */
    public float f1835h;

    /* renamed from: i */
    public float f1836i;

    /* renamed from: j */
    public Paint f1837j;

    /* renamed from: l */
    public List<Integer> f1839l;

    /* renamed from: k */
    public Path f1838k = new Path();

    /* renamed from: m */
    public Interpolator f1840m = new AccelerateInterpolator();

    /* renamed from: n */
    public Interpolator f1841n = new DecelerateInterpolator();

    public BezierPagerIndicator(Context context) {
        super(context);
        m19981a(context);
    }

    /* renamed from: a */
    public final void m19981a(Context context) {
        this.f1837j = new Paint(1);
        this.f1837j.setStyle(Paint.Style.FILL);
        this.f1835h = UIUtil.m8988a(context, 3.5d);
        this.f1836i = UIUtil.m8988a(context, 2.0d);
        this.f1834g = UIUtil.m8988a(context, 1.5d);
    }

    public float getMaxCircleRadius() {
        return this.f1835h;
    }

    public float getMinCircleRadius() {
        return this.f1836i;
    }

    public float getYOffset() {
        return this.f1834g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f1831d, (getHeight() - this.f1834g) - this.f1835h, this.f1830c, this.f1837j);
        canvas.drawCircle(this.f1833f, (getHeight() - this.f1834g) - this.f1835h, this.f1832e, this.f1837j);
        m19980a(canvas);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.f1829b;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f1839l;
            if (list2 != null && list2.size() > 0) {
                this.f1837j.setColor(ArgbEvaluatorHolder.m8989a(f, this.f1839l.get(Math.abs(i) % this.f1839l.size()).intValue(), this.f1839l.get(Math.abs(i + 1) % this.f1839l.size()).intValue()));
            }
            PositionData a = FragmentContainerHelper.m9009a(this.f1829b, i);
            PositionData a2 = FragmentContainerHelper.m9009a(this.f1829b, i + 1);
            int i3 = a.f13256a;
            float f2 = i3 + ((a.f13258c - i3) / 2);
            int i4 = a2.f13256a;
            float f3 = (i4 + ((a2.f13258c - i4) / 2)) - f2;
            this.f1831d = (this.f1840m.getInterpolation(f) * f3) + f2;
            this.f1833f = f2 + (f3 * this.f1841n.getInterpolation(f));
            float f4 = this.f1835h;
            this.f1830c = f4 + ((this.f1836i - f4) * this.f1841n.getInterpolation(f));
            float f5 = this.f1836i;
            this.f1832e = f5 + ((this.f1835h - f5) * this.f1840m.getInterpolation(f));
            invalidate();
        }
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setColors(Integer... numArr) {
        this.f1839l = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f1841n = interpolator;
        if (this.f1841n == null) {
            this.f1841n = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f) {
        this.f1835h = f;
    }

    public void setMinCircleRadius(float f) {
        this.f1836i = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1840m = interpolator;
        if (this.f1840m == null) {
            this.f1840m = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f) {
        this.f1834g = f;
    }

    /* renamed from: a */
    public final void m19980a(Canvas canvas) {
        this.f1838k.reset();
        float height = (getHeight() - this.f1834g) - this.f1835h;
        this.f1838k.moveTo(this.f1833f, height);
        this.f1838k.lineTo(this.f1833f, height - this.f1832e);
        Path path = this.f1838k;
        float f = this.f1833f;
        float f2 = this.f1831d;
        path.quadTo(f + ((f2 - f) / 2.0f), height, f2, height - this.f1830c);
        this.f1838k.lineTo(this.f1831d, this.f1830c + height);
        Path path2 = this.f1838k;
        float f3 = this.f1833f;
        path2.quadTo(((this.f1831d - f3) / 2.0f) + f3, height, f3, this.f1832e + height);
        this.f1838k.close();
        canvas.drawPath(this.f1838k, this.f1837j);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator
    /* renamed from: a */
    public void mo8980a(List<PositionData> list) {
        this.f1829b = list;
    }
}
