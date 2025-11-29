package com.p353ms.banner.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: com.ms.banner.view.ArcShapeView */
/* loaded from: classes.dex */
public class ArcShapeView extends View {

    /* renamed from: a */
    private Paint f25530a;

    /* renamed from: b */
    private Path f25531b;

    /* renamed from: c */
    private int f25532c;

    /* renamed from: d */
    private int f25533d;

    /* renamed from: e */
    private int f25534e;

    /* renamed from: f */
    private int f25535f;

    public ArcShapeView(Context context) {
        this(context, null);
    }

    public ArcShapeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArcShapeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25532c = 0;
        this.f25533d = -1;
        this.f25534e = -1;
        this.f25535f = 0;
        Paint paint = new Paint();
        this.f25530a = paint;
        paint.setAntiAlias(true);
        this.f25530a.setStyle(Paint.Style.FILL);
        this.f25531b = new Path();
    }

    /* renamed from: a */
    public void m5283a(int i, int i2) {
        this.f25533d = i;
        this.f25534e = i2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f25530a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), this.f25533d, this.f25534e, Shader.TileMode.CLAMP));
        if (this.f25535f == 0) {
            this.f25531b.moveTo(0.0f, getHeight());
            this.f25531b.quadTo(getWidth() / 2, getHeight() - (this.f25532c * 2), getWidth(), getHeight());
        } else {
            this.f25531b.moveTo(0.0f, getHeight() - this.f25532c);
            this.f25531b.lineTo(0.0f, getHeight());
            this.f25531b.lineTo(getWidth(), getHeight());
            this.f25531b.lineTo(getWidth(), getHeight() - this.f25532c);
            this.f25531b.quadTo(getWidth() / 2, getHeight() + this.f25532c, 0.0f, getHeight() - this.f25532c);
        }
        canvas.drawPath(this.f25531b, this.f25530a);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        super.onMeasure(i, i2);
    }

    public void setArcHeight(int i) {
        this.f25532c = i;
    }

    public void setDirection(int i) {
        this.f25535f = i;
    }
}
