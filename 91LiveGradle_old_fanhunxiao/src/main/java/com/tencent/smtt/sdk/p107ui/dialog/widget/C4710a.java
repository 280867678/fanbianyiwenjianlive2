package com.tencent.smtt.sdk.p107ui.dialog.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.a */
public class C4710a extends View {

    /* renamed from: a */
    private int f2668a;

    /* renamed from: b */
    private int f2669b;

    /* renamed from: c */
    private Paint f2670c;

    /* renamed from: d */
    private Paint f2671d;

    /* renamed from: e */
    private Path f2672e;

    /* renamed from: f */
    private Path f2673f;

    /* renamed from: g */
    private RectF f2674g;

    /* renamed from: h */
    private float[] f2675h;

    /* renamed from: i */
    private float f2676i;

    /* renamed from: j */
    private float f2677j;

    public C4710a(Context context, float f, float f2, float f3) {
        super(context, null, 0);
        m2832a(context, f, f2, f3);
    }

    /* renamed from: a */
    private int m2830a(int i) {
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
    public static int m2831a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    private void m2832a(Context context, float f, float f2, float f3) {
        this.f2676i = f2;
        this.f2677j = f3;
        int parseColor = Color.parseColor("#989DB4");
        this.f2670c = new Paint();
        this.f2671d = new Paint();
        this.f2671d.setColor(-1);
        this.f2671d.setStyle(Paint.Style.FILL);
        this.f2671d.setAntiAlias(true);
        this.f2670c.setColor(parseColor);
        this.f2670c.setStyle(Paint.Style.STROKE);
        this.f2670c.setAntiAlias(true);
        this.f2670c.setStrokeWidth((float) m2831a(context, 6.0f));
        this.f2670c.setStrokeJoin(Paint.Join.ROUND);
        this.f2674g = new RectF();
        this.f2675h = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(0.0f);
        if (this.f2673f == null) {
            this.f2673f = new Path();
        }
        this.f2673f.reset();
        this.f2673f.addRoundRect(this.f2674g, this.f2675h, Path.Direction.CCW);
        this.f2673f.close();
        canvas.drawPath(this.f2673f, this.f2671d);
        canvas.translate(((float) this.f2668a) / 2.0f, (((float) this.f2669b) / 2.0f) + (this.f2677j / 2.0f));
        if (this.f2672e == null) {
            this.f2672e = new Path();
        }
        this.f2672e.reset();
        this.f2672e.moveTo(0.0f, 0.0f);
        this.f2672e.lineTo((-this.f2676i) / 2.0f, (-this.f2677j) / 2.0f);
        this.f2672e.close();
        canvas.drawPath(this.f2672e, this.f2670c);
        this.f2672e.reset();
        this.f2672e.moveTo(0.0f, 0.0f);
        this.f2672e.lineTo(this.f2676i / 2.0f, (-this.f2677j) / 2.0f);
        this.f2672e.close();
        canvas.drawPath(this.f2672e, this.f2670c);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m2830a(i), m2830a(i2));
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f2668a = i;
        this.f2669b = i2;
        RectF rectF = this.f2674g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = (float) this.f2668a;
        rectF.bottom = (float) this.f2669b;
    }
}
