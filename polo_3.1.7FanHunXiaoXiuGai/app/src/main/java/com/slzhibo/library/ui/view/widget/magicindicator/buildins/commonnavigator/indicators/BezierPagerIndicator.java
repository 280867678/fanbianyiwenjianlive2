package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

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
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5900a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5906a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5907b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p397b.C5912a;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator */
/* loaded from: classes2.dex */
public class BezierPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public List<C5912a> f8778b;

    /* renamed from: c */
    public float f8779c;

    /* renamed from: d */
    public float f8780d;

    /* renamed from: e */
    public float f8781e;

    /* renamed from: f */
    public float f8782f;

    /* renamed from: g */
    public float f8783g;

    /* renamed from: h */
    public float f8784h;

    /* renamed from: i */
    public float f8785i;

    /* renamed from: j */
    public Paint f8786j;

    /* renamed from: l */
    public List<Integer> f8788l;

    /* renamed from: k */
    public Path f8787k = new Path();

    /* renamed from: m */
    public Interpolator f8789m = new AccelerateInterpolator();

    /* renamed from: n */
    public Interpolator f8790n = new DecelerateInterpolator();

    public BezierPagerIndicator(Context context) {
        super(context);
        m13831a(context);
    }

    /* renamed from: a */
    public final void m13831a(Context context) {
        this.f8786j = new Paint(1);
        this.f8786j.setStyle(Paint.Style.FILL);
        this.f8784h = C5907b.m2075a(context, 3.5d);
        this.f8785i = C5907b.m2075a(context, 2.0d);
        this.f8783g = C5907b.m2075a(context, 1.5d);
    }

    public float getMaxCircleRadius() {
        return this.f8784h;
    }

    public float getMinCircleRadius() {
        return this.f8785i;
    }

    public float getYOffset() {
        return this.f8783g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f8780d, (getHeight() - this.f8783g) - this.f8784h, this.f8779c, this.f8786j);
        canvas.drawCircle(this.f8782f, (getHeight() - this.f8783g) - this.f8784h, this.f8781e, this.f8786j);
        m13830a(canvas);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<C5912a> list = this.f8778b;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f8788l;
            if (list2 != null && list2.size() > 0) {
                this.f8786j.setColor(C5906a.m2076a(f, this.f8788l.get(Math.abs(i) % this.f8788l.size()).intValue(), this.f8788l.get(Math.abs(i + 1) % this.f8788l.size()).intValue()));
            }
            C5912a a = C5900a.m2096a(this.f8778b, i);
            C5912a a2 = C5900a.m2096a(this.f8778b, i + 1);
            int i3 = a.f19684a;
            float f2 = i3 + ((a.f19686c - i3) / 2);
            int i4 = a2.f19684a;
            float f3 = (i4 + ((a2.f19686c - i4) / 2)) - f2;
            this.f8780d = (this.f8789m.getInterpolation(f) * f3) + f2;
            this.f8782f = f2 + (f3 * this.f8790n.getInterpolation(f));
            float f4 = this.f8784h;
            this.f8779c = f4 + ((this.f8785i - f4) * this.f8790n.getInterpolation(f));
            float f5 = this.f8785i;
            this.f8781e = f5 + ((this.f8784h - f5) * this.f8789m.getInterpolation(f));
            invalidate();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setColors(Integer... numArr) {
        this.f8788l = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f8790n = interpolator;
        if (this.f8790n == null) {
            this.f8790n = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f) {
        this.f8784h = f;
    }

    public void setMinCircleRadius(float f) {
        this.f8785i = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f8789m = interpolator;
        if (this.f8789m == null) {
            this.f8789m = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f) {
        this.f8783g = f;
    }

    /* renamed from: a */
    public final void m13830a(Canvas canvas) {
        this.f8787k.reset();
        float height = (getHeight() - this.f8783g) - this.f8784h;
        this.f8787k.moveTo(this.f8782f, height);
        this.f8787k.lineTo(this.f8782f, height - this.f8781e);
        Path path = this.f8787k;
        float f = this.f8782f;
        float f2 = this.f8780d;
        path.quadTo(f + ((f2 - f) / 2.0f), height, f2, height - this.f8779c);
        this.f8787k.lineTo(this.f8780d, this.f8779c + height);
        Path path2 = this.f8787k;
        float f3 = this.f8782f;
        path2.quadTo(((this.f8780d - f3) / 2.0f) + f3, height, f3, this.f8781e + height);
        this.f8787k.close();
        canvas.drawPath(this.f8787k, this.f8786j);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    /* renamed from: a */
    public void mo2067a(List<C5912a> list) {
        this.f8778b = list;
    }
}
