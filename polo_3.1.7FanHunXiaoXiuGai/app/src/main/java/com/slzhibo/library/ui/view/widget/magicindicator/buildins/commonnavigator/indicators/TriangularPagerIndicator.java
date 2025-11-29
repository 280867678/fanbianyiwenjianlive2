package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5900a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5907b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p397b.C5912a;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.TriangularPagerIndicator */
/* loaded from: classes2.dex */
public class TriangularPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public List<C5912a> f8809b;

    /* renamed from: c */
    public Paint f8810c;

    /* renamed from: d */
    public int f8811d;

    /* renamed from: e */
    public int f8812e;

    /* renamed from: f */
    public int f8813f;

    /* renamed from: g */
    public int f8814g;

    /* renamed from: h */
    public boolean f8815h;

    /* renamed from: i */
    public float f8816i;

    /* renamed from: j */
    public Path f8817j = new Path();

    /* renamed from: k */
    public Interpolator f8818k = new LinearInterpolator();

    /* renamed from: l */
    public float f8819l;

    public TriangularPagerIndicator(Context context) {
        super(context);
        m13827a(context);
    }

    /* renamed from: a */
    public final void m13827a(Context context) {
        this.f8810c = new Paint(1);
        this.f8810c.setStyle(Paint.Style.FILL);
        this.f8811d = C5907b.m2075a(context, 3.0d);
        this.f8814g = C5907b.m2075a(context, 14.0d);
        this.f8813f = C5907b.m2075a(context, 8.0d);
    }

    public int getLineColor() {
        return this.f8812e;
    }

    public int getLineHeight() {
        return this.f8811d;
    }

    public Interpolator getStartInterpolator() {
        return this.f8818k;
    }

    public int getTriangleHeight() {
        return this.f8813f;
    }

    public int getTriangleWidth() {
        return this.f8814g;
    }

    public float getYOffset() {
        return this.f8816i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f8810c.setColor(this.f8812e);
        if (this.f8815h) {
            canvas.drawRect(0.0f, (getHeight() - this.f8816i) - this.f8813f, getWidth(), ((getHeight() - this.f8816i) - this.f8813f) + this.f8811d, this.f8810c);
        } else {
            canvas.drawRect(0.0f, (getHeight() - this.f8811d) - this.f8816i, getWidth(), getHeight() - this.f8816i, this.f8810c);
        }
        this.f8817j.reset();
        if (this.f8815h) {
            this.f8817j.moveTo(this.f8819l - (this.f8814g / 2), (getHeight() - this.f8816i) - this.f8813f);
            this.f8817j.lineTo(this.f8819l, getHeight() - this.f8816i);
            this.f8817j.lineTo(this.f8819l + (this.f8814g / 2), (getHeight() - this.f8816i) - this.f8813f);
        } else {
            this.f8817j.moveTo(this.f8819l - (this.f8814g / 2), getHeight() - this.f8816i);
            this.f8817j.lineTo(this.f8819l, (getHeight() - this.f8813f) - this.f8816i);
            this.f8817j.lineTo(this.f8819l + (this.f8814g / 2), getHeight() - this.f8816i);
        }
        this.f8817j.close();
        canvas.drawPath(this.f8817j, this.f8810c);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<C5912a> list = this.f8809b;
        if (list != null && !list.isEmpty()) {
            C5912a a = C5900a.m2096a(this.f8809b, i);
            C5912a a2 = C5900a.m2096a(this.f8809b, i + 1);
            int i3 = a.f19684a;
            float f2 = i3 + ((a.f19686c - i3) / 2);
            int i4 = a2.f19684a;
            this.f8819l = f2 + (((i4 + ((a2.f19686c - i4) / 2)) - f2) * this.f8818k.getInterpolation(f));
            invalidate();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setLineColor(int i) {
        this.f8812e = i;
    }

    public void setLineHeight(int i) {
        this.f8811d = i;
    }

    public void setReverse(boolean z) {
        this.f8815h = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f8818k = interpolator;
        if (this.f8818k == null) {
            this.f8818k = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i) {
        this.f8813f = i;
    }

    public void setTriangleWidth(int i) {
        this.f8814g = i;
    }

    public void setYOffset(float f) {
        this.f8816i = f;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    /* renamed from: a */
    public void mo2067a(List<C5912a> list) {
        this.f8809b = list;
    }
}
