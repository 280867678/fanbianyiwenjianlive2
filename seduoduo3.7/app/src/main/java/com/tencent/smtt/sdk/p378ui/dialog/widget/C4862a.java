package com.tencent.smtt.sdk.p378ui.dialog.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.a */
/* loaded from: classes2.dex */
public class C4862a extends View {

    /* renamed from: a */
    public int f33691a;

    /* renamed from: b */
    public int f33692b;

    /* renamed from: c */
    public Paint f33693c;

    /* renamed from: d */
    public Paint f33694d;

    /* renamed from: e */
    public Path f33695e;

    /* renamed from: f */
    public Path f33696f;

    /* renamed from: g */
    public RectF f33697g;

    /* renamed from: h */
    public float[] f33698h;

    /* renamed from: i */
    public float f33699i;

    /* renamed from: j */
    public float f33700j;

    public C4862a(Context context, float f, float f2, float f3) {
        super(context, null, 0);
        m7740a(context, f, f2, f3);
    }

    /* renamed from: a */
    private int m7742a(int i) {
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
    public static int m7741a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    private void m7740a(Context context, float f, float f2, float f3) {
        this.f33699i = f2;
        this.f33700j = f3;
        int parseColor = Color.parseColor("#989DB4");
        this.f33693c = new Paint();
        this.f33694d = new Paint();
        this.f33694d.setColor(-1);
        this.f33694d.setStyle(Paint.Style.FILL);
        this.f33694d.setAntiAlias(true);
        this.f33693c.setColor(parseColor);
        this.f33693c.setStyle(Paint.Style.STROKE);
        this.f33693c.setAntiAlias(true);
        this.f33693c.setStrokeWidth(m7741a(context, 6.0f));
        this.f33693c.setStrokeJoin(Paint.Join.ROUND);
        this.f33697g = new RectF();
        this.f33698h = new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(0.0f);
        if (this.f33696f == null) {
            this.f33696f = new Path();
        }
        this.f33696f.reset();
        this.f33696f.addRoundRect(this.f33697g, this.f33698h, Path.Direction.CCW);
        this.f33696f.close();
        canvas.drawPath(this.f33696f, this.f33694d);
        canvas.translate(this.f33691a / 2.0f, (this.f33692b / 2.0f) + (this.f33700j / 2.0f));
        if (this.f33695e == null) {
            this.f33695e = new Path();
        }
        this.f33695e.reset();
        this.f33695e.moveTo(0.0f, 0.0f);
        this.f33695e.lineTo((-this.f33699i) / 2.0f, (-this.f33700j) / 2.0f);
        this.f33695e.close();
        canvas.drawPath(this.f33695e, this.f33693c);
        this.f33695e.reset();
        this.f33695e.moveTo(0.0f, 0.0f);
        this.f33695e.lineTo(this.f33699i / 2.0f, (-this.f33700j) / 2.0f);
        this.f33695e.close();
        canvas.drawPath(this.f33695e, this.f33693c);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m7742a(i), m7742a(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f33691a = i;
        this.f33692b = i2;
        RectF rectF = this.f33697g;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f33691a;
        rectF.bottom = this.f33692b;
    }
}
