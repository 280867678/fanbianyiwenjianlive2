package com.tencent.smtt.sdk.ui.dialog.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes2.dex */
public class a extends View {

    /* renamed from: a  reason: collision with root package name */
    public int f7196a;

    /* renamed from: b  reason: collision with root package name */
    public int f7197b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f7198c;

    /* renamed from: d  reason: collision with root package name */
    public Paint f7199d;

    /* renamed from: e  reason: collision with root package name */
    public Path f7200e;

    /* renamed from: f  reason: collision with root package name */
    public Path f7201f;

    /* renamed from: g  reason: collision with root package name */
    public RectF f7202g;

    /* renamed from: h  reason: collision with root package name */
    public float[] f7203h;

    /* renamed from: i  reason: collision with root package name */
    public float f7204i;
    public float j;

    public a(Context context, float f2, float f3, float f4) {
        super(context, null, 0);
        a(context, f2, f3, f4);
    }

    private int a(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            return size;
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(100, size);
        }
        return 100;
    }

    public static int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void a(Context context, float f2, float f3, float f4) {
        this.f7204i = f3;
        this.j = f4;
        int parseColor = Color.parseColor("#989DB4");
        this.f7198c = new Paint();
        this.f7199d = new Paint();
        this.f7199d.setColor(-1);
        this.f7199d.setStyle(Paint.Style.FILL);
        this.f7199d.setAntiAlias(true);
        this.f7198c.setColor(parseColor);
        this.f7198c.setStyle(Paint.Style.STROKE);
        this.f7198c.setAntiAlias(true);
        this.f7198c.setStrokeWidth(a(context, 6.0f));
        this.f7198c.setStrokeJoin(Paint.Join.ROUND);
        this.f7202g = new RectF();
        this.f7203h = new float[]{f2, f2, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(0.0f);
        if (this.f7201f == null) {
            this.f7201f = new Path();
        }
        this.f7201f.reset();
        this.f7201f.addRoundRect(this.f7202g, this.f7203h, Path.Direction.CCW);
        this.f7201f.close();
        canvas.drawPath(this.f7201f, this.f7199d);
        canvas.translate(this.f7196a / 2.0f, (this.f7197b / 2.0f) + (this.j / 2.0f));
        if (this.f7200e == null) {
            this.f7200e = new Path();
        }
        this.f7200e.reset();
        this.f7200e.moveTo(0.0f, 0.0f);
        this.f7200e.lineTo((-this.f7204i) / 2.0f, (-this.j) / 2.0f);
        this.f7200e.close();
        canvas.drawPath(this.f7200e, this.f7198c);
        this.f7200e.reset();
        this.f7200e.moveTo(0.0f, 0.0f);
        this.f7200e.lineTo(this.f7204i / 2.0f, (-this.j) / 2.0f);
        this.f7200e.close();
        canvas.drawPath(this.f7200e, this.f7198c);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        setMeasuredDimension(a(i2), a(i3));
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f7196a = i2;
        this.f7197b = i3;
        RectF rectF = this.f7202g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f7196a;
        rectF.bottom = this.f7197b;
    }
}
