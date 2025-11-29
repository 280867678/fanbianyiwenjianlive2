package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5907b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.AbstractC5909b;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView */
/* loaded from: classes2.dex */
public class ClipPagerTitleView extends View implements AbstractC5909b {

    /* renamed from: b */
    public String f8830b;

    /* renamed from: c */
    public int f8831c;

    /* renamed from: d */
    public int f8832d;

    /* renamed from: e */
    public boolean f8833e;

    /* renamed from: f */
    public float f8834f;

    /* renamed from: g */
    public Paint f8835g;

    /* renamed from: h */
    public Rect f8836h = new Rect();

    public ClipPagerTitleView(Context context) {
        super(context);
        m13823a(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: a */
    public void mo2066a(int i, int i2) {
    }

    /* renamed from: a */
    public final void m13823a(Context context) {
        int a = C5907b.m2075a(context, 16.0d);
        this.f8835g = new Paint(1);
        this.f8835g.setTextSize(a);
        int a2 = C5907b.m2075a(context, 10.0d);
        setPadding(a2, 0, a2, 0);
    }

    /* renamed from: b */
    public final int m13822b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f8836h.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f8836h.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: b */
    public void mo2064b(int i, int i2) {
    }

    public int getClipColor() {
        return this.f8832d;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f8835g.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f8836h.width() / 2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f8836h.width() / 2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5909b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f8835g.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f8830b;
    }

    public int getTextColor() {
        return this.f8831c;
    }

    public float getTextSize() {
        return this.f8835g.getTextSize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f8835g.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f8835g.setColor(this.f8831c);
        float width = (getWidth() - this.f8836h.width()) / 2;
        float f = height;
        canvas.drawText(this.f8830b, width, f, this.f8835g);
        canvas.save();
        if (this.f8833e) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f8834f, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f8834f), 0.0f, getWidth(), getHeight());
        }
        this.f8835g.setColor(this.f8832d);
        canvas.drawText(this.f8830b, width, f, this.f8835g);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        m13825a();
        setMeasuredDimension(m13822b(i), m13824a(i2));
    }

    public void setClipColor(int i) {
        this.f8832d = i;
        invalidate();
    }

    public void setText(String str) {
        this.f8830b = str;
        requestLayout();
    }

    public void setTextColor(int i) {
        this.f8831c = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f8835g.setTextSize(f);
        requestLayout();
    }

    /* renamed from: a */
    public final int m13824a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f8836h.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f8836h.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: b */
    public void mo2063b(int i, int i2, float f, boolean z) {
        this.f8833e = !z;
        this.f8834f = 1.0f - f;
        invalidate();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.IPagerTitleView
    /* renamed from: a */
    public void mo2065a(int i, int i2, float f, boolean z) {
        this.f8833e = z;
        this.f8834f = f;
        invalidate();
    }

    /* renamed from: a */
    public final void m13825a() {
        Paint paint = this.f8835g;
        String str = this.f8830b;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f8836h);
    }
}
