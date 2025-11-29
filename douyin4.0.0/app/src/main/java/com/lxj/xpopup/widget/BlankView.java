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
    private Paint f28138d = new Paint();

    /* renamed from: e */
    private RectF f28139e = null;

    /* renamed from: a */
    public int f28135a = 0;

    /* renamed from: b */
    public int f28136b = -1;

    /* renamed from: c */
    public int f28137c = Color.parseColor("#DDDDDD");

    public BlankView(Context context) {
        super(context);
    }

    public BlankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12838a();
    }

    public BlankView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12838a();
    }

    /* renamed from: a */
    private void m12838a() {
        this.f28138d.setAntiAlias(true);
        this.f28138d.setStrokeWidth(1.0f);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f28139e = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f28138d.setColor(this.f28136b);
        RectF rectF = this.f28139e;
        int i = this.f28135a;
        canvas.drawRoundRect(rectF, i, i, this.f28138d);
        this.f28138d.setStyle(Paint.Style.STROKE);
        this.f28138d.setColor(this.f28137c);
        RectF rectF2 = this.f28139e;
        int i2 = this.f28135a;
        canvas.drawRoundRect(rectF2, i2, i2, this.f28138d);
        this.f28138d.setStyle(Paint.Style.FILL);
    }
}
