package com.tencent.smtt.sdk.p059ui.dialog.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.a */
/* loaded from: classes2.dex */
public class C3773a extends View {

    /* renamed from: a */
    public int f11323a;

    /* renamed from: b */
    public int f11324b;

    /* renamed from: c */
    public Paint f11325c;

    /* renamed from: d */
    public Paint f11326d;

    /* renamed from: e */
    public Path f11327e;

    /* renamed from: f */
    public Path f11328f;

    /* renamed from: g */
    public RectF f11329g;

    /* renamed from: h */
    public float[] f11330h;

    /* renamed from: i */
    public float f11331i;

    /* renamed from: j */
    public float f11332j;

    public C3773a(Context context, float f, float f2, float f3) {
        super(context, null, 0);
        m11473a(context, f, f2, f3);
    }

    /* renamed from: a */
    private int m11475a(int i) {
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
    public static int m11474a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    private void m11473a(Context context, float f, float f2, float f3) {
        this.f11331i = f2;
        this.f11332j = f3;
        int parseColor = Color.parseColor("#989DB4");
        this.f11325c = new Paint();
        this.f11326d = new Paint();
        this.f11326d.setColor(-1);
        this.f11326d.setStyle(Paint.Style.FILL);
        this.f11326d.setAntiAlias(true);
        this.f11325c.setColor(parseColor);
        this.f11325c.setStyle(Paint.Style.STROKE);
        this.f11325c.setAntiAlias(true);
        this.f11325c.setStrokeWidth(m11474a(context, 6.0f));
        this.f11325c.setStrokeJoin(Paint.Join.ROUND);
        this.f11329g = new RectF();
        this.f11330h = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(0.0f);
        if (this.f11328f == null) {
            this.f11328f = new Path();
        }
        this.f11328f.reset();
        this.f11328f.addRoundRect(this.f11329g, this.f11330h, Path.Direction.CCW);
        this.f11328f.close();
        canvas.drawPath(this.f11328f, this.f11326d);
        canvas.translate(this.f11323a / 2.0f, (this.f11324b / 2.0f) + (this.f11332j / 2.0f));
        if (this.f11327e == null) {
            this.f11327e = new Path();
        }
        this.f11327e.reset();
        this.f11327e.moveTo(0.0f, 0.0f);
        this.f11327e.lineTo((-this.f11331i) / 2.0f, (-this.f11332j) / 2.0f);
        this.f11327e.close();
        canvas.drawPath(this.f11327e, this.f11325c);
        this.f11327e.reset();
        this.f11327e.moveTo(0.0f, 0.0f);
        this.f11327e.lineTo(this.f11331i / 2.0f, (-this.f11332j) / 2.0f);
        this.f11327e.close();
        canvas.drawPath(this.f11327e, this.f11325c);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m11475a(i), m11475a(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f11323a = i;
        this.f11324b = i2;
        RectF rectF = this.f11329g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f11323a;
        rectF.bottom = this.f11324b;
    }
}
