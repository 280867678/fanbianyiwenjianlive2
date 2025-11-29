package com.basics.frame.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import p063c.p089d.p090a.C1424i;
import p063c.p089d.p090a.p093l.C1436b0;

/* loaded from: classes.dex */
public class ProgressCircle extends View {

    /* renamed from: a */
    private static final String f13587a = ProgressCircle.class.getSimpleName();

    /* renamed from: b */
    private static final int f13588b = Color.parseColor("#ffffff");

    /* renamed from: c */
    private static final int f13589c = Color.parseColor("#ffffff");

    /* renamed from: d */
    private Paint f13590d;

    /* renamed from: e */
    private Paint f13591e;

    /* renamed from: f */
    private Paint f13592f;

    /* renamed from: g */
    private float f13593g;

    /* renamed from: h */
    private RectF f13594h;

    /* renamed from: i */
    private float f13595i;

    /* renamed from: j */
    private int f13596j;

    /* renamed from: k */
    private float f13597k;

    /* renamed from: l */
    private float f13598l;

    /* renamed from: m */
    private float f13599m;

    /* renamed from: n */
    private int f13600n;

    /* renamed from: o */
    private int f13601o;

    /* renamed from: p */
    private int f13602p;

    /* renamed from: q */
    private float f13603q;

    /* renamed from: r */
    private int f13604r;

    public ProgressCircle(Context context) {
        this(context, null);
    }

    public ProgressCircle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m15224d(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m15221a(Canvas canvas) {
        int i = this.f13604r;
        canvas.drawCircle(i, i, this.f13595i, this.f13590d);
    }

    /* renamed from: b */
    private void m15222b(Canvas canvas) {
        if (this.f13594h == null) {
            float f = this.f13604r - this.f13599m;
            this.f13594h = new RectF(f, f, getWidth() - f, getHeight() - f);
        }
        canvas.drawArc(this.f13594h, this.f13603q, (this.f13602p * 360.0f) / this.f13601o, true, this.f13591e);
    }

    /* renamed from: c */
    private void m15223c(Canvas canvas) {
        int i;
        String str;
        if (this.f13601o == 100) {
            str = this.f13602p + "%";
        } else {
            str = ((int) (((this.f13602p * 1.0f) / i) * 100.0f)) + "%";
        }
        int width = canvas.getWidth() / 2;
        this.f13592f.measureText(str);
        int height = canvas.getHeight() / 2;
        this.f13592f.ascent();
        this.f13592f.descent();
    }

    /* renamed from: d */
    private void m15224d(Context context, AttributeSet attributeSet, int i) {
        m15229i(context);
        m15228h(context, attributeSet, i);
        m15225e();
        m15230j();
    }

    /* renamed from: e */
    private void m15225e() {
        this.f13595i = this.f13598l - (this.f13597k / 2.0f);
    }

    /* renamed from: f */
    private void m15226f() {
        Paint paint = new Paint(1);
        this.f13590d = paint;
        paint.setColor(this.f13596j);
        this.f13590d.setStyle(Paint.Style.STROKE);
        this.f13590d.setStrokeWidth(this.f13597k);
    }

    /* renamed from: g */
    private void m15227g() {
        Paint paint = new Paint(1);
        this.f13591e = paint;
        paint.setColor(this.f13600n);
        this.f13591e.setStyle(Paint.Style.FILL);
    }

    /* renamed from: h */
    private void m15228h(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1424i.f6801q1, i, 0);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == C1424i.f6805r1) {
                this.f13596j = obtainStyledAttributes.getColor(index, f13588b);
            }
            if (index == C1424i.f6808s1) {
                this.f13597k = obtainStyledAttributes.getDimension(index, this.f13597k);
            }
            if (index == C1424i.f6811t1) {
                this.f13598l = obtainStyledAttributes.getDimension(index, this.f13598l);
            }
            if (index == C1424i.f6814u1) {
                this.f13600n = obtainStyledAttributes.getColor(index, f13589c);
            }
            if (index == C1424i.f6817v1) {
                this.f13601o = obtainStyledAttributes.getInt(index, 100);
            }
            if (index == C1424i.f6820w1) {
                this.f13602p = obtainStyledAttributes.getInt(index, 0);
            }
            if (index == C1424i.f6823x1) {
                this.f13603q = obtainStyledAttributes.getFloat(index, -90.0f);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: i */
    private void m15229i(Context context) {
        this.f13593g = C1436b0.m7349a(context, 50);
        this.f13596j = f13588b;
        this.f13597k = C1436b0.m7349a(getContext(), 2);
        this.f13598l = this.f13593g / 2.0f;
        this.f13600n = f13589c;
        this.f13601o = 100;
        this.f13602p = 0;
        this.f13603q = -90.0f;
    }

    /* renamed from: j */
    private void m15230j() {
        m15226f();
        m15227g();
        m15231k();
    }

    /* renamed from: k */
    private void m15231k() {
        Paint paint = new Paint(1);
        this.f13592f = paint;
        paint.setColor(-7829368);
        this.f13592f.setTextSize(C1436b0.m7350b(getContext(), 12.0f));
    }

    /* renamed from: l */
    private boolean m15232l() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* renamed from: m */
    private void m15233m() {
        int width = getWidth() >> 1;
        this.f13604r = width;
        float min = Math.min(width, this.f13598l);
        this.f13598l = min;
        float min2 = Math.min(min, this.f13597k);
        this.f13597k = min2;
        float f = this.f13598l - (min2 / 2.0f);
        this.f13595i = f;
        this.f13599m = f - (min2 / 2.0f);
    }

    public int getMaxProgress() {
        return this.f13601o;
    }

    public int getProgress() {
        return this.f13602p;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m15233m();
        m15221a(canvas);
        m15222b(canvas);
        m15223c(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            size = (int) (this.f13593g + 0.5f);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = (int) (this.f13593g + 0.5f);
        }
        setMeasuredDimension(size, size2);
    }

    public void setProgress(int i) {
        if (i < 0 || i > this.f13601o) {
            Log.w(f13587a, "Max progress can't be less than zero");
            return;
        }
        this.f13602p = i;
        if (m15232l()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }
}
