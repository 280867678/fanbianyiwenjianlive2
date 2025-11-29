package com.limit.cache.p342ui.widget;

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
    private float f24468a;

    /* renamed from: b */
    private float f24469b;

    /* renamed from: c */
    private int f24470c;

    /* renamed from: d */
    private int f24471d;

    /* renamed from: e */
    private float f24472e;

    /* renamed from: f */
    private float f24473f;

    /* renamed from: g */
    private Paint f24474g;

    /* renamed from: h */
    private Paint f24475h;

    /* renamed from: i */
    private float f24476i;

    /* renamed from: j */
    private RectF f24477j;

    public CircleProgress(Context context) {
        this(context, null);
    }

    public CircleProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f22002G);
        this.f24470c = obtainStyledAttributes.getColor(0, 0);
        this.f24471d = obtainStyledAttributes.getColor(2, 0);
        this.f24468a = obtainStyledAttributes.getDimension(4, 0.0f);
        this.f24472e = obtainStyledAttributes.getFloat(3, 0.0f);
        this.f24473f = obtainStyledAttributes.getFloat(1, 0.0f);
        obtainStyledAttributes.recycle();
        m5323a();
    }

    /* renamed from: a */
    private void m5323a() {
        Paint paint = new Paint();
        this.f24474g = paint;
        paint.setAntiAlias(true);
        this.f24474g.setDither(true);
        this.f24474g.setColor(this.f24470c);
        this.f24474g.setStyle(Paint.Style.STROKE);
        this.f24474g.setStrokeWidth(this.f24468a);
        Paint paint2 = new Paint();
        this.f24475h = paint2;
        paint2.setAntiAlias(true);
        this.f24475h.setDither(true);
        this.f24475h.setColor(this.f24471d);
        this.f24475h.setStyle(Paint.Style.STROKE);
        this.f24475h.setStrokeWidth(this.f24468a);
        this.f24477j = new RectF();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f = this.f24476i;
        canvas.drawCircle(f, f, this.f24469b, this.f24474g);
        float f2 = this.f24472e;
        if (f2 > 0.0f) {
            float f3 = this.f24473f;
            if (f3 <= 0.0f) {
                return;
            }
            canvas.drawArc(this.f24477j, -90.0f, (f3 / f2) * 360.0f, false, this.f24475h);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f = this.f24468a / 2.0f;
        float f2 = i / 2;
        this.f24476i = f2;
        this.f24469b = f2 - f;
        RectF rectF = new RectF();
        this.f24477j = rectF;
        rectF.left = f;
        rectF.top = f;
        float f3 = i - f;
        rectF.right = f3;
        rectF.bottom = f3;
    }

    public void setCurProgress(float f) {
        this.f24473f = f;
        invalidate();
    }

    public void setMaxProgress(float f) {
        this.f24472e = f;
    }
}
