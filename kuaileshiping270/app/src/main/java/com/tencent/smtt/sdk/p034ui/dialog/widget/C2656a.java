package com.tencent.smtt.sdk.p034ui.dialog.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.a */
/* loaded from: classes4.dex */
public class C2656a extends View {

    /* renamed from: a */
    public int f1889a;

    /* renamed from: b */
    public int f1890b;

    /* renamed from: c */
    public Paint f1891c;

    /* renamed from: d */
    public Paint f1892d;

    /* renamed from: e */
    public Path f1893e;

    /* renamed from: f */
    public Path f1894f;

    /* renamed from: g */
    public RectF f1895g;

    /* renamed from: h */
    public float[] f1896h;

    /* renamed from: i */
    public float f1897i;

    /* renamed from: j */
    public float f1898j;

    public C2656a(Context context, float f, float f2, float f3) {
        super(context, null, 0);
        m369a(context, f, f2, f3);
    }

    /* renamed from: a */
    private int m371a(int i) {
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
    public static int m370a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    private void m369a(Context context, float f, float f2, float f3) {
        this.f1897i = f2;
        this.f1898j = f3;
        int parseColor = Color.parseColor("#989DB4");
        this.f1891c = new Paint();
        Paint paint = new Paint();
        this.f1892d = paint;
        paint.setColor(-1);
        this.f1892d.setStyle(Paint.Style.FILL);
        this.f1892d.setAntiAlias(true);
        this.f1891c.setColor(parseColor);
        this.f1891c.setStyle(Paint.Style.STROKE);
        this.f1891c.setAntiAlias(true);
        this.f1891c.setStrokeWidth(m370a(context, 6.0f));
        this.f1891c.setStrokeJoin(Paint.Join.ROUND);
        this.f1895g = new RectF();
        this.f1896h = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(0.0f);
        if (this.f1894f == null) {
            this.f1894f = new Path();
        }
        this.f1894f.reset();
        this.f1894f.addRoundRect(this.f1895g, this.f1896h, Path.Direction.CCW);
        this.f1894f.close();
        canvas.drawPath(this.f1894f, this.f1892d);
        canvas.translate(this.f1889a / 2.0f, (this.f1890b / 2.0f) + (this.f1898j / 2.0f));
        if (this.f1893e == null) {
            this.f1893e = new Path();
        }
        this.f1893e.reset();
        this.f1893e.moveTo(0.0f, 0.0f);
        this.f1893e.lineTo((-this.f1897i) / 2.0f, (-this.f1898j) / 2.0f);
        this.f1893e.close();
        canvas.drawPath(this.f1893e, this.f1891c);
        this.f1893e.reset();
        this.f1893e.moveTo(0.0f, 0.0f);
        this.f1893e.lineTo(this.f1897i / 2.0f, (-this.f1898j) / 2.0f);
        this.f1893e.close();
        canvas.drawPath(this.f1893e, this.f1891c);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m371a(i), m371a(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f1889a = i;
        this.f1890b = i2;
        RectF rectF = this.f1895g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = i;
        rectF.bottom = i2;
    }
}
