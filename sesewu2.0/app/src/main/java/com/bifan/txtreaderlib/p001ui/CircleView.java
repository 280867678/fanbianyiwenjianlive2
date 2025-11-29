package com.bifan.txtreaderlib.p001ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import tencent.p676v1.C5709b;

/* renamed from: com.bifan.txtreaderlib.ui.CircleView */
/* loaded from: classes.dex */
public class CircleView extends View {

    /* renamed from: a */
    public Paint f1340a;

    /* renamed from: b */
    public float f1341b = 0.0f;

    /* renamed from: c */
    public int f1342c = Color.parseColor("#66ffffff");

    public CircleView(Context context) {
        super(context);
        m12059b();
    }

    /* renamed from: a */
    public final void m12060a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5709b.f21685a);
        this.f1341b = obtainStyledAttributes.getDimension(1, this.f1341b);
        this.f1342c = obtainStyledAttributes.getColor(0, this.f1342c);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final void m12059b() {
        Paint paint = new Paint();
        this.f1340a = paint;
        paint.setAntiAlias(true);
        this.f1340a.setColor(this.f1342c);
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(height, width) / 2;
        float f = this.f1341b;
        if (f > 0.0f) {
            max = (int) f;
        }
        float f2 = width / 2;
        float f3 = height / 2;
        this.f1340a.setColor(-1);
        float f4 = max;
        canvas.drawCircle(f2, f3, f4, this.f1340a);
        this.f1340a.setColor(this.f1342c);
        canvas.drawCircle(f2, f3, f4 - 3.0f, this.f1340a);
    }

    public void setCoverColor(int i) {
        this.f1342c = i;
        this.f1340a.setColor(i);
        postInvalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12060a(attributeSet);
        m12059b();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12060a(attributeSet);
        m12059b();
    }
}
