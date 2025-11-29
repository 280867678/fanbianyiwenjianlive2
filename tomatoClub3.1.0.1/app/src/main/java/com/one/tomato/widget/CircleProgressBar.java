package com.one.tomato.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.one.fq.ad.R;
import com.one.tomato.R$styleable;
import java.text.DecimalFormat;

/* loaded from: classes2.dex */
public class CircleProgressBar extends View {
    private Paint a;
    private Paint b;
    private Paint c;
    private Paint d;
    private int e;
    private int f;
    private float g;
    private RectF h;
    private float i;
    private float j;
    private boolean k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;

    /* renamed from: q  reason: collision with root package name */
    private int f188q;
    private DecimalFormat r;

    public CircleProgressBar(Context context) {
        this(context, null);
    }

    private void a(Context context) {
        this.i = -90.0f;
        this.g = 0.0f;
        this.j = 0.0f;
        this.b = new Paint();
        this.b.setAntiAlias(true);
        this.b.setColor(this.m);
        this.b.setStyle(Paint.Style.FILL);
        this.c = new Paint();
        this.c.setColor(this.f188q);
        this.c.setAntiAlias(true);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setStrokeWidth((float) (this.l * 0.025d));
        this.c.setTextSize(this.l / 2);
        this.c.setTextAlign(Paint.Align.CENTER);
        this.d = new Paint();
        this.a = new Paint();
        this.a.setColor(this.o);
        this.d.setAntiAlias(true);
        this.d.setColor(this.n);
        this.d.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth((float) (this.l * 0.075d));
        this.p = (int) this.c.getTextSize();
        int i = this.e;
        int i2 = this.l;
        int i3 = this.f;
        this.h = new RectF(i - i2, i3 - i2, i + i2, i3 + i2);
    }

    public String getCurrentPercent() {
        return this.r.format(this.j) + "%";
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.e, this.f, this.l, this.b);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth((float) (this.l * 0.075d));
        canvas.drawCircle(this.e, this.f, this.l, this.a);
        canvas.drawArc(this.h, this.i, this.g, false, this.d);
        if (this.k) {
            canvas.drawText(this.r.format(this.j) + "%", this.e, this.f + (this.p / 4), this.c);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(a(i), a(i));
        this.e = getMeasuredWidth() / 2;
        this.f = getMeasuredHeight() / 2;
        int i3 = this.l;
        int i4 = this.e;
        if (i3 > i4) {
            this.l = i4;
            this.l = (int) (i4 - (this.l * 0.075d));
            this.c.setStrokeWidth((float) (this.l * 0.025d));
            this.c.setTextSize(this.l / 2);
            this.d.setStrokeWidth((float) (this.l * 0.075d));
            this.p = (int) this.c.getTextSize();
        }
        int i5 = this.e;
        int i6 = this.l;
        int i7 = this.f;
        this.h = new RectF(i5 - i6, i7 - i6, i5 + i6, i7 + i6);
    }

    public void setCurrentPercent(long j, long j2) {
        if (j2 > j || j <= 0) {
            this.j = 0.0f;
            this.g = 0.0f;
            invalidate();
            return;
        }
        this.j = (((float) j2) * 100.0f) / ((float) j);
        this.g = (this.j * 360.0f) / 100.0f;
        invalidate();
    }

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CircleProgressBar);
        this.k = obtainStyledAttributes.getBoolean(4, false);
        this.m = obtainStyledAttributes.getColor(0, context.getResources().getColor(R.color.transparent));
        this.o = obtainStyledAttributes.getColor(1, context.getResources().getColor(R.color.color_666666));
        this.n = obtainStyledAttributes.getColor(3, context.getResources().getColor(R.color.white));
        this.l = obtainStyledAttributes.getInt(2, 50);
        this.f188q = obtainStyledAttributes.getColor(5, context.getResources().getColor(R.color.white));
        obtainStyledAttributes.recycle();
        a(context);
        this.r = new DecimalFormat("#");
    }

    private int a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int i2 = (int) (this.l * 1.075d * 2.0d);
        return mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }
}
