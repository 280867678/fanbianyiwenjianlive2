package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public class BlankView extends View {

    /* renamed from: b */
    public Paint f4185b = new Paint();

    /* renamed from: c */
    public RectF f4186c = null;

    /* renamed from: d */
    public int f4187d = 0;

    /* renamed from: e */
    public int f4188e = -1;

    /* renamed from: f */
    public int f4189f = Color.parseColor("#DDDDDD");

    public BlankView(Context context) {
        super(context);
    }

    /* renamed from: a */
    public final void m18587a() {
        this.f4185b.setAntiAlias(true);
        this.f4185b.setStrokeWidth(1.0f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f4185b.setColor(this.f4188e);
        RectF rectF = this.f4186c;
        int i = this.f4187d;
        canvas.drawRoundRect(rectF, i, i, this.f4185b);
        this.f4185b.setStyle(Paint.Style.STROKE);
        this.f4185b.setColor(this.f4189f);
        RectF rectF2 = this.f4186c;
        int i2 = this.f4187d;
        canvas.drawRoundRect(rectF2, i2, i2, this.f4185b);
        this.f4185b.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f4186c = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public BlankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18587a();
    }

    public BlankView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m18587a();
    }
}
