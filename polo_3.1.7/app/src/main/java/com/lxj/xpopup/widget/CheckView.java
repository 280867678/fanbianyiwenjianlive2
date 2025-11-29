package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import e.q.c.f.c;

/* loaded from: classes.dex */
public class CheckView extends View {

    /* renamed from: b  reason: collision with root package name */
    public Paint f2903b;

    /* renamed from: c  reason: collision with root package name */
    public int f2904c;

    /* renamed from: d  reason: collision with root package name */
    public Path f2905d;

    public CheckView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f2904c != 0) {
            this.f2905d.moveTo(getMeasuredWidth() / 4, getMeasuredHeight() / 2);
            this.f2905d.lineTo(getMeasuredWidth() / 2, (getMeasuredHeight() * 3) / 4);
            this.f2905d.lineTo(getMeasuredWidth(), getMeasuredHeight() / 4);
            canvas.drawPath(this.f2905d, this.f2903b);
        }
    }

    public void setColor(int i2) {
        this.f2904c = i2;
        this.f2903b.setColor(i2);
        postInvalidate();
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2904c = 0;
        this.f2905d = new Path();
        this.f2903b = new Paint(1);
        this.f2903b.setStrokeWidth(c.a(context, 2.0f));
        this.f2903b.setStyle(Paint.Style.STROKE);
    }
}
