package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public class BlankView extends View {

    /* renamed from: d */
    private Paint f25954d = new Paint();

    /* renamed from: e */
    private RectF f25955e = null;

    /* renamed from: a */
    public int f25951a = 0;

    /* renamed from: b */
    public int f25952b = -1;

    /* renamed from: c */
    public int f25953c = Color.parseColor("#DDDDDD");

    public BlankView(Context context) {
        super(context);
    }

    public BlankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m10425a();
    }

    public BlankView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m10425a();
    }

    /* renamed from: a */
    private void m10425a() {
        this.f25954d.setAntiAlias(true);
        this.f25954d.setStrokeWidth(1.0f);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f25955e = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f25954d.setColor(this.f25952b);
        RectF rectF = this.f25955e;
        int i = this.f25951a;
        canvas.drawRoundRect(rectF, i, i, this.f25954d);
        this.f25954d.setStyle(Paint.Style.STROKE);
        this.f25954d.setColor(this.f25953c);
        RectF rectF2 = this.f25955e;
        int i2 = this.f25951a;
        canvas.drawRoundRect(rectF2, i2, i2, this.f25954d);
        this.f25954d.setStyle(Paint.Style.FILL);
    }
}
