package com.limit.cache.p343ui.widget;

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
    private float f22316a;

    /* renamed from: b */
    private float f22317b;

    /* renamed from: c */
    private int f22318c;

    /* renamed from: d */
    private int f22319d;

    /* renamed from: e */
    private float f22320e;

    /* renamed from: f */
    private float f22321f;

    /* renamed from: g */
    private Paint f22322g;

    /* renamed from: h */
    private Paint f22323h;

    /* renamed from: i */
    private float f22324i;

    /* renamed from: j */
    private RectF f22325j;

    public CircleProgress(Context context) {
        this(context, null);
    }

    public CircleProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f20381G);
        this.f22318c = obtainStyledAttributes.getColor(0, 0);
        this.f22319d = obtainStyledAttributes.getColor(2, 0);
        this.f22316a = obtainStyledAttributes.getDimension(4, 0.0f);
        this.f22320e = obtainStyledAttributes.getFloat(3, 0.0f);
        this.f22321f = obtainStyledAttributes.getFloat(1, 0.0f);
        obtainStyledAttributes.recycle();
        m26612a();
    }

    /* renamed from: a */
    private void m26612a() {
        Paint paint = new Paint();
        this.f22322g = paint;
        paint.setAntiAlias(true);
        this.f22322g.setDither(true);
        this.f22322g.setColor(this.f22318c);
        this.f22322g.setStyle(Paint.Style.STROKE);
        this.f22322g.setStrokeWidth(this.f22316a);
        Paint paint2 = new Paint();
        this.f22323h = paint2;
        paint2.setAntiAlias(true);
        this.f22323h.setDither(true);
        this.f22323h.setColor(this.f22319d);
        this.f22323h.setStyle(Paint.Style.STROKE);
        this.f22323h.setStrokeWidth(this.f22316a);
        this.f22325j = new RectF();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f = this.f22324i;
        canvas.drawCircle(f, f, this.f22317b, this.f22322g);
        float f2 = this.f22320e;
        if (f2 > 0.0f) {
            float f3 = this.f22321f;
            if (f3 <= 0.0f) {
                return;
            }
            canvas.drawArc(this.f22325j, -90.0f, (f3 / f2) * 360.0f, false, this.f22323h);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        float f = this.f22316a / 2.0f;
        float f2 = i / 2;
        this.f22324i = f2;
        this.f22317b = f2 - f;
        RectF rectF = new RectF();
        this.f22325j = rectF;
        rectF.left = f;
        rectF.top = f;
        float f3 = i - f;
        rectF.right = f3;
        rectF.bottom = f3;
    }

    public void setCurProgress(float f) {
        this.f22321f = f;
        invalidate();
    }

    public void setMaxProgress(float f) {
        this.f22320e = f;
    }
}
