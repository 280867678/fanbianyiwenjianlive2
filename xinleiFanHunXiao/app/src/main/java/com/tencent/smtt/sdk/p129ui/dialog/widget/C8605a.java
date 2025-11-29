package com.tencent.smtt.sdk.p129ui.dialog.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.a */
/* loaded from: classes12.dex */
public class C8605a extends View {

    /* renamed from: a */
    private int f3920a;

    /* renamed from: b */
    private int f3921b;

    /* renamed from: c */
    private Paint f3922c;

    /* renamed from: d */
    private Paint f3923d;

    /* renamed from: e */
    private Path f3924e;

    /* renamed from: f */
    private Path f3925f;

    /* renamed from: g */
    private RectF f3926g;

    /* renamed from: h */
    private float[] f3927h;

    /* renamed from: i */
    private float f3928i;

    /* renamed from: j */
    private float f3929j;

    public C8605a(Context context, float f, float f2, float f3) {
        super(context, null, 0);
        m660a(context, f, f2, f3);
    }

    /* renamed from: a */
    private int m662a(int i) {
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
    public static int m661a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    private void m660a(Context context, float f, float f2, float f3) {
        this.f3928i = f2;
        this.f3929j = f3;
        int parseColor = Color.parseColor("#989DB4");
        this.f3922c = new Paint();
        this.f3923d = new Paint();
        this.f3923d.setColor(-1);
        this.f3923d.setStyle(Paint.Style.FILL);
        this.f3923d.setAntiAlias(true);
        this.f3922c.setColor(parseColor);
        this.f3922c.setStyle(Paint.Style.STROKE);
        this.f3922c.setAntiAlias(true);
        this.f3922c.setStrokeWidth(m661a(context, 6.0f));
        this.f3922c.setStrokeJoin(Paint.Join.ROUND);
        this.f3926g = new RectF();
        this.f3927h = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(0.0f);
        if (this.f3925f == null) {
            this.f3925f = new Path();
        }
        this.f3925f.reset();
        this.f3925f.addRoundRect(this.f3926g, this.f3927h, Path.Direction.CCW);
        this.f3925f.close();
        canvas.drawPath(this.f3925f, this.f3923d);
        canvas.translate(this.f3920a / 2.0f, (this.f3921b / 2.0f) + (this.f3929j / 2.0f));
        if (this.f3924e == null) {
            this.f3924e = new Path();
        }
        this.f3924e.reset();
        this.f3924e.moveTo(0.0f, 0.0f);
        this.f3924e.lineTo((-this.f3928i) / 2.0f, (-this.f3929j) / 2.0f);
        this.f3924e.close();
        canvas.drawPath(this.f3924e, this.f3922c);
        this.f3924e.reset();
        this.f3924e.moveTo(0.0f, 0.0f);
        this.f3924e.lineTo(this.f3928i / 2.0f, (-this.f3929j) / 2.0f);
        this.f3924e.close();
        canvas.drawPath(this.f3924e, this.f3922c);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m662a(i), m662a(i2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f3920a = i;
        this.f3921b = i2;
        RectF rectF = this.f3926g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f3920a;
        rectF.bottom = this.f3921b;
    }
}
