package com.p348ms.banner.view;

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
    private Paint f24772a;

    /* renamed from: b */
    private Path f24773b;

    /* renamed from: c */
    private int f24774c;

    /* renamed from: d */
    private int f24775d;

    /* renamed from: e */
    private int f24776e;

    /* renamed from: f */
    private int f24777f;

    public ArcShapeView(Context context) {
        this(context, null);
    }

    public ArcShapeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArcShapeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24774c = 0;
        this.f24775d = -1;
        this.f24776e = -1;
        this.f24777f = 0;
        Paint paint = new Paint();
        this.f24772a = paint;
        paint.setAntiAlias(true);
        this.f24772a.setStyle(Paint.Style.FILL);
        this.f24773b = new Path();
    }

    /* renamed from: a */
    public void m5156a(int i, int i2) {
        this.f24775d = i;
        this.f24776e = i2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f24772a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), this.f24775d, this.f24776e, Shader.TileMode.CLAMP));
        if (this.f24777f == 0) {
            this.f24773b.moveTo(0.0f, getHeight());
            this.f24773b.quadTo(getWidth() / 2, getHeight() - (this.f24774c * 2), getWidth(), getHeight());
        } else {
            this.f24773b.moveTo(0.0f, getHeight() - this.f24774c);
            this.f24773b.lineTo(0.0f, getHeight());
            this.f24773b.lineTo(getWidth(), getHeight());
            this.f24773b.lineTo(getWidth(), getHeight() - this.f24774c);
            this.f24773b.quadTo(getWidth() / 2, getHeight() + this.f24774c, 0.0f, getHeight() - this.f24774c);
        }
        canvas.drawPath(this.f24773b, this.f24772a);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        super.onMeasure(i, i2);
    }

    public void setArcHeight(int i) {
        this.f24774c = i;
    }

    public void setDirection(int i) {
        this.f24777f = i;
    }
}
