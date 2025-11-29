package com.limit.cache.p348ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.limit.cache.R$styleable;

/* renamed from: com.limit.cache.ui.widget.CircleProgress */
/* loaded from: classes.dex */
public class CircleProgress extends View {

    /* renamed from: a */
    private float f25214a;

    /* renamed from: b */
    private float f25215b;

    /* renamed from: c */
    private int f25216c;

    /* renamed from: d */
    private int f25217d;

    /* renamed from: e */
    private float f25218e;

    /* renamed from: f */
    private float f25219f;

    /* renamed from: g */
    private Paint f25220g;

    /* renamed from: h */
    private Paint f25221h;

    /* renamed from: i */
    private float f25222i;

    /* renamed from: j */
    private RectF f25223j;

    public CircleProgress(Context context) {
        this(context, null);
    }

    public CircleProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f22200H);
        this.f25216c = obtainStyledAttributes.getColor(0, 0);
        this.f25217d = obtainStyledAttributes.getColor(2, 0);
        this.f25214a = obtainStyledAttributes.getDimension(4, 0.0f);
        this.f25218e = obtainStyledAttributes.getFloat(3, 0.0f);
        this.f25219f = obtainStyledAttributes.getFloat(1, 0.0f);
        obtainStyledAttributes.recycle();
        m5454a();
    }

    /* renamed from: a */
    private void m5454a() {
        Paint paint = new Paint();
        this.f25220g = paint;
        paint.setAntiAlias(true);
        this.f25220g.setDither(true);
        this.f25220g.setColor(this.f25216c);
        this.f25220g.setStyle(Paint.Style.STROKE);
        this.f25220g.setStrokeWidth(this.f25214a);
        Paint paint2 = new Paint();
        this.f25221h = paint2;
        paint2.setAntiAlias(true);
        this.f25221h.setDither(true);
        this.f25221h.setColor(this.f25217d);
        this.f25221h.setStyle(Paint.Style.STROKE);
        this.f25221h.setStrokeWidth(this.f25214a);
        this.f25223j = new RectF();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f = this.f25222i;
        canvas.drawCircle(f, f, this.f25215b, this.f25220g);
        float f2 = this.f25218e;
        if (f2 > 0.0f) {
            float f3 = this.f25219f;
            if (f3 <= 0.0f) {
                return;
            }
            canvas.drawArc(this.f25223j, -90.0f, (f3 / f2) * 360.0f, false, this.f25221h);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f = this.f25214a / 2.0f;
        float f2 = i / 2;
        this.f25222i = f2;
        this.f25215b = f2 - f;
        RectF rectF = new RectF();
        this.f25223j = rectF;
        rectF.left = f;
        rectF.top = f;
        float f3 = i - f;
        rectF.right = f3;
        rectF.bottom = f3;
    }

    public void setCurProgress(float f) {
        this.f25219f = f;
        invalidate();
    }

    public void setMaxProgress(float f) {
        this.f25218e = f;
    }
}
