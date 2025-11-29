package com.p349ms.banner.view;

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
    private Paint f22620a;

    /* renamed from: b */
    private Path f22621b;

    /* renamed from: c */
    private int f22622c;

    /* renamed from: d */
    private int f22623d;

    /* renamed from: e */
    private int f22624e;

    /* renamed from: f */
    private int f22625f;

    public ArcShapeView(Context context) {
        this(context, null);
    }

    public ArcShapeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArcShapeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22622c = 0;
        this.f22623d = -1;
        this.f22624e = -1;
        this.f22625f = 0;
        Paint paint = new Paint();
        this.f22620a = paint;
        paint.setAntiAlias(true);
        this.f22620a.setStyle(Paint.Style.FILL);
        this.f22621b = new Path();
    }

    /* renamed from: a */
    public void mo22327a(int i, int i2) {
        this.f22623d = i;
        this.f22624e = i2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f22620a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), this.f22623d, this.f22624e, Shader.TileMode.CLAMP));
        if (this.f22625f == 0) {
            this.f22621b.moveTo(0.0f, getHeight());
            this.f22621b.quadTo(getWidth() / 2, getHeight() - (this.f22622c * 2), getWidth(), getHeight());
        } else {
            this.f22621b.moveTo(0.0f, getHeight() - this.f22622c);
            this.f22621b.lineTo(0.0f, getHeight());
            this.f22621b.lineTo(getWidth(), getHeight());
            this.f22621b.lineTo(getWidth(), getHeight() - this.f22622c);
            this.f22621b.quadTo(getWidth() / 2, getHeight() + this.f22622c, 0.0f, getHeight() - this.f22622c);
        }
        canvas.drawPath(this.f22621b, this.f22620a);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        super.onMeasure(i, i2);
    }

    public void setArcHeight(int i) {
        this.f22622c = i;
    }

    public void setDirection(int i) {
        this.f22625f = i;
    }
}
