package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.e.c;

/* loaded from: classes2.dex */
public class CheckView extends View {
    Paint o0;
    int p0;
    Path q0;

    public CheckView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.p0 != 0) {
            this.q0.moveTo(getMeasuredWidth() / 4, getMeasuredHeight() / 2);
            this.q0.lineTo(getMeasuredWidth() / 2, (getMeasuredHeight() * 3) / 4);
            this.q0.lineTo(getMeasuredWidth(), getMeasuredHeight() / 4);
            canvas.drawPath(this.q0, this.o0);
        }
    }

    public void setColor(int i) {
        this.p0 = i;
        this.o0.setColor(i);
        postInvalidate();
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p0 = 0;
        this.q0 = new Path();
        this.o0 = new Paint(1);
        this.o0.setStrokeWidth(c.a(context, 2.0f));
        this.o0.setStyle(Paint.Style.STROKE);
    }
}
