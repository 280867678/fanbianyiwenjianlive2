package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public class CheckView extends View {

    /* renamed from: b */
    public Paint f4190b;

    /* renamed from: c */
    public int f4191c;

    /* renamed from: d */
    public Path f4192d;

    public CheckView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f4191c != 0) {
            this.f4192d.moveTo(getMeasuredWidth() / 4, getMeasuredHeight() / 2);
            this.f4192d.lineTo(getMeasuredWidth() / 2, (getMeasuredHeight() * 3) / 4);
            this.f4192d.lineTo(getMeasuredWidth(), getMeasuredHeight() / 4);
            canvas.drawPath(this.f4192d, this.f4190b);
        }
    }

    public void setColor(int i) {
        this.f4191c = i;
        this.f4190b.setColor(i);
        postInvalidate();
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4191c = 0;
        this.f4192d = new Path();
        this.f4190b = new Paint(1);
        this.f4190b.setStrokeWidth(XPopupUtils.m4772a(context, 2.0f));
        this.f4190b.setStyle(Paint.Style.STROKE);
    }
}
