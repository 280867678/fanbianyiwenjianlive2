package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.p253c.XPopupUtils;

/* loaded from: classes2.dex */
public class CheckView extends View {

    /* renamed from: a */
    Paint f25956a;

    /* renamed from: b */
    int f25957b;

    /* renamed from: c */
    Path f25958c;

    public CheckView(Context context) {
        this(context, null);
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25957b = 0;
        this.f25958c = new Path();
        this.f25956a = new Paint(1);
        this.f25956a.setStrokeWidth(XPopupUtils.m10690a(context, 2.0f));
        this.f25956a.setStyle(Paint.Style.STROKE);
    }

    public void setColor(int i) {
        this.f25957b = i;
        this.f25956a.setColor(i);
        postInvalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f25957b != 0) {
            this.f25958c.moveTo(getMeasuredWidth() / 4, getMeasuredHeight() / 2);
            this.f25958c.lineTo(getMeasuredWidth() / 2, (getMeasuredHeight() * 3) / 4);
            this.f25958c.lineTo(getMeasuredWidth(), getMeasuredHeight() / 4);
            canvas.drawPath(this.f25958c, this.f25956a);
        }
    }
}
