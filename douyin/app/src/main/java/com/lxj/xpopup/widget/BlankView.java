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
    private Paint o0 = new Paint();
    private RectF p0 = null;
    public int q0 = 0;
    public int r0 = -1;
    public int s0 = Color.parseColor("#DDDDDD");

    public BlankView(Context context) {
        super(context);
    }

    private void a() {
        this.o0.setAntiAlias(true);
        this.o0.setStrokeWidth(1.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.o0.setColor(this.r0);
        RectF rectF = this.p0;
        int i = this.q0;
        canvas.drawRoundRect(rectF, i, i, this.o0);
        this.o0.setStyle(Paint.Style.STROKE);
        this.o0.setColor(this.s0);
        RectF rectF2 = this.p0;
        int i2 = this.q0;
        canvas.drawRoundRect(rectF2, i2, i2, this.o0);
        this.o0.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.p0 = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public BlankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public BlankView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
