package com.tencent.smtt.sdk.p394ui.dialog.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.a */
/* loaded from: classes5.dex */
public class C13249a extends View {

    /* renamed from: a */
    private int f46375a;

    /* renamed from: b */
    private int f46376b;

    /* renamed from: c */
    private Paint f46377c;

    /* renamed from: d */
    private Paint f46378d;

    /* renamed from: e */
    private Path f46379e;

    /* renamed from: f */
    private Path f46380f;

    /* renamed from: g */
    private RectF f46381g;

    /* renamed from: h */
    private float[] f46382h;

    /* renamed from: i */
    private float f46383i;

    /* renamed from: j */
    private float f46384j;

    public C13249a(Context context, float f, float f2, float f3) {
        super(context, null, 0);
        m26734a(context, f, f2, f3);
    }

    /* renamed from: a */
    private int m26736a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(100, size);
        }
        return 100;
    }

    /* renamed from: a */
    public static int m26735a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    private void m26734a(Context context, float f, float f2, float f3) {
        this.f46383i = f2;
        this.f46384j = f3;
        int parseColor = Color.parseColor("#989DB4");
        this.f46377c = new Paint();
        this.f46378d = new Paint();
        this.f46378d.setColor(-1);
        this.f46378d.setStyle(Paint.Style.FILL);
        this.f46378d.setAntiAlias(true);
        this.f46377c.setColor(parseColor);
        this.f46377c.setStyle(Paint.Style.STROKE);
        this.f46377c.setAntiAlias(true);
        this.f46377c.setStrokeWidth(m26735a(context, 6.0f));
        this.f46377c.setStrokeJoin(Paint.Join.ROUND);
        this.f46381g = new RectF();
        this.f46382h = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(0.0f);
        if (this.f46380f == null) {
            this.f46380f = new Path();
        }
        this.f46380f.reset();
        this.f46380f.addRoundRect(this.f46381g, this.f46382h, Path.Direction.CCW);
        this.f46380f.close();
        canvas.drawPath(this.f46380f, this.f46378d);
        canvas.translate(this.f46375a / 2.0f, (this.f46376b / 2.0f) + (this.f46384j / 2.0f));
        if (this.f46379e == null) {
            this.f46379e = new Path();
        }
        this.f46379e.reset();
        this.f46379e.moveTo(0.0f, 0.0f);
        this.f46379e.lineTo((-this.f46383i) / 2.0f, (-this.f46384j) / 2.0f);
        this.f46379e.close();
        canvas.drawPath(this.f46379e, this.f46377c);
        this.f46379e.reset();
        this.f46379e.moveTo(0.0f, 0.0f);
        this.f46379e.lineTo(this.f46383i / 2.0f, (-this.f46384j) / 2.0f);
        this.f46379e.close();
        canvas.drawPath(this.f46379e, this.f46377c);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m26736a(i), m26736a(i2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f46375a = i;
        this.f46376b = i2;
        RectF rectF = this.f46381g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f46375a;
        rectF.bottom = this.f46376b;
    }
}
