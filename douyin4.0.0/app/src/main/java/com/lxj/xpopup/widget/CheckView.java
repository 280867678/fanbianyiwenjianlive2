package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.p277c.XPopupUtils;

/* loaded from: classes2.dex */
public class CheckView extends View {

    /* renamed from: a */
    Paint f28140a;

    /* renamed from: b */
    int f28141b;

    /* renamed from: c */
    Path f28142c;

    public CheckView(Context context) {
        this(context, null);
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28141b = 0;
        this.f28142c = new Path();
        this.f28140a = new Paint(1);
        this.f28140a.setStrokeWidth(XPopupUtils.m13092a(context, 2.0f));
        this.f28140a.setStyle(Paint.Style.STROKE);
    }

    public void setColor(int i) {
        this.f28141b = i;
        this.f28140a.setColor(i);
        postInvalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f28141b != 0) {
            this.f28142c.moveTo(getMeasuredWidth() / 4, getMeasuredHeight() / 2);
            this.f28142c.lineTo(getMeasuredWidth() / 2, (getMeasuredHeight() * 3) / 4);
            this.f28142c.lineTo(getMeasuredWidth(), getMeasuredHeight() / 4);
            canvas.drawPath(this.f28142c, this.f28140a);
        }
    }
}
