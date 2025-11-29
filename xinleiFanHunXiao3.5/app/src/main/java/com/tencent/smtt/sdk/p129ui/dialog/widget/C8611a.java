package com.tencent.smtt.sdk.p129ui.dialog.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.a */
/* loaded from: classes9.dex */
public class C8611a extends View {

    /* renamed from: a */
    private int f3918a;

    /* renamed from: b */
    private int f3919b;

    /* renamed from: c */
    private Paint f3920c;

    /* renamed from: d */
    private Paint f3921d;

    /* renamed from: e */
    private Path f3922e;

    /* renamed from: f */
    private Path f3923f;

    /* renamed from: g */
    private RectF f3924g;

    /* renamed from: h */
    private float[] f3925h;

    /* renamed from: i */
    private float f3926i;

    /* renamed from: j */
    private float f3927j;

    public C8611a(Context context, float f, float f2, float f3) {
        super(context, null, 0);
        m533a(context, f, f2, f3);
    }

    /* renamed from: a */
    private int m535a(int i) {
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
    public static int m534a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    private void m533a(Context context, float f, float f2, float f3) {
        this.f3926i = f2;
        this.f3927j = f3;
        int parseColor = Color.parseColor("#989DB4");
        this.f3920c = new Paint();
        this.f3921d = new Paint();
        this.f3921d.setColor(-1);
        this.f3921d.setStyle(Paint.Style.FILL);
        this.f3921d.setAntiAlias(true);
        this.f3920c.setColor(parseColor);
        this.f3920c.setStyle(Paint.Style.STROKE);
        this.f3920c.setAntiAlias(true);
        this.f3920c.setStrokeWidth(m534a(context, 6.0f));
        this.f3920c.setStrokeJoin(Paint.Join.ROUND);
        this.f3924g = new RectF();
        this.f3925h = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(0.0f);
        if (this.f3923f == null) {
            this.f3923f = new Path();
        }
        this.f3923f.reset();
        this.f3923f.addRoundRect(this.f3924g, this.f3925h, Path.Direction.CCW);
        this.f3923f.close();
        canvas.drawPath(this.f3923f, this.f3921d);
        canvas.translate(this.f3918a / 2.0f, (this.f3919b / 2.0f) + (this.f3927j / 2.0f));
        if (this.f3922e == null) {
            this.f3922e = new Path();
        }
        this.f3922e.reset();
        this.f3922e.moveTo(0.0f, 0.0f);
        this.f3922e.lineTo((-this.f3926i) / 2.0f, (-this.f3927j) / 2.0f);
        this.f3922e.close();
        canvas.drawPath(this.f3922e, this.f3920c);
        this.f3922e.reset();
        this.f3922e.moveTo(0.0f, 0.0f);
        this.f3922e.lineTo(this.f3926i / 2.0f, (-this.f3927j) / 2.0f);
        this.f3922e.close();
        canvas.drawPath(this.f3922e, this.f3920c);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m535a(i), m535a(i2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f3918a = i;
        this.f3919b = i2;
        RectF rectF = this.f3924g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f3918a;
        rectF.bottom = this.f3919b;
    }
}
