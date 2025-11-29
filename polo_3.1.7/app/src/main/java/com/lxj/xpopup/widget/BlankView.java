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

    /* renamed from: b  reason: collision with root package name */
    public Paint f2898b = new Paint();

    /* renamed from: c  reason: collision with root package name */
    public RectF f2899c = null;

    /* renamed from: d  reason: collision with root package name */
    public int f2900d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f2901e = -1;

    /* renamed from: f  reason: collision with root package name */
    public int f2902f = Color.parseColor("#DDDDDD");

    public BlankView(Context context) {
        super(context);
    }

    public final void a() {
        this.f2898b.setAntiAlias(true);
        this.f2898b.setStrokeWidth(1.0f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f2898b.setColor(this.f2901e);
        RectF rectF = this.f2899c;
        int i2 = this.f2900d;
        canvas.drawRoundRect(rectF, i2, i2, this.f2898b);
        this.f2898b.setStyle(Paint.Style.STROKE);
        this.f2898b.setColor(this.f2902f);
        RectF rectF2 = this.f2899c;
        int i3 = this.f2900d;
        canvas.drawRoundRect(rectF2, i3, i3, this.f2898b);
        this.f2898b.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f2899c = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public BlankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public BlankView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }
}
