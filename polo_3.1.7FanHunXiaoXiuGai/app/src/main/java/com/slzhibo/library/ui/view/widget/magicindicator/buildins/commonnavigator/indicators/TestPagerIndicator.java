package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5900a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p397b.C5912a;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.TestPagerIndicator */
/* loaded from: classes2.dex */
public class TestPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: b */
    public Paint f8803b;

    /* renamed from: c */
    public int f8804c;

    /* renamed from: d */
    public int f8805d;

    /* renamed from: e */
    public RectF f8806e = new RectF();

    /* renamed from: f */
    public RectF f8807f = new RectF();

    /* renamed from: g */
    public List<C5912a> f8808g;

    public TestPagerIndicator(Context context) {
        super(context);
        m13828a(context);
    }

    /* renamed from: a */
    public final void m13828a(Context context) {
        this.f8803b = new Paint(1);
        this.f8803b.setStyle(Paint.Style.STROKE);
        this.f8804c = -65536;
        this.f8805d = -16711936;
    }

    public int getInnerRectColor() {
        return this.f8805d;
    }

    public int getOutRectColor() {
        return this.f8804c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f8803b.setColor(this.f8804c);
        canvas.drawRect(this.f8806e, this.f8803b);
        this.f8803b.setColor(this.f8805d);
        canvas.drawRect(this.f8807f, this.f8803b);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<C5912a> list = this.f8808g;
        if (list != null && !list.isEmpty()) {
            C5912a a = C5900a.m2096a(this.f8808g, i);
            C5912a a2 = C5900a.m2096a(this.f8808g, i + 1);
            RectF rectF = this.f8806e;
            int i3 = a.f19684a;
            rectF.left = i3 + ((a2.f19684a - i3) * f);
            int i4 = a.f19685b;
            rectF.top = i4 + ((a2.f19685b - i4) * f);
            int i5 = a.f19686c;
            rectF.right = i5 + ((a2.f19686c - i5) * f);
            int i6 = a.f19687d;
            rectF.bottom = i6 + ((a2.f19687d - i6) * f);
            RectF rectF2 = this.f8807f;
            int i7 = a.f19688e;
            rectF2.left = i7 + ((a2.f19688e - i7) * f);
            int i8 = a.f19689f;
            rectF2.top = i8 + ((a2.f19689f - i8) * f);
            int i9 = a.f19690g;
            rectF2.right = i9 + ((a2.f19690g - i9) * f);
            int i10 = a.f19691h;
            rectF2.bottom = i10 + ((a2.f19691h - i10) * f);
            invalidate();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setInnerRectColor(int i) {
        this.f8805d = i;
    }

    public void setOutRectColor(int i) {
        this.f8804c = i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerIndicator
    /* renamed from: a */
    public void mo2067a(List<C5912a> list) {
        this.f8808g = list;
    }
}
