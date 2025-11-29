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
import p063c.p089d.p090a.C1442i;
import p063c.p089d.p090a.p093l.C1454b0;

/* loaded from: classes.dex */
public class ProgressCircle extends View {

    /* renamed from: a */
    private static final String f13593a = ProgressCircle.class.getSimpleName();

    /* renamed from: b */
    private static final int f13594b = Color.parseColor("#ffffff");

    /* renamed from: c */
    private static final int f13595c = Color.parseColor("#ffffff");

    /* renamed from: d */
    private Paint f13596d;

    /* renamed from: e */
    private Paint f13597e;

    /* renamed from: f */
    private Paint f13598f;

    /* renamed from: g */
    private float f13599g;

    /* renamed from: h */
    private RectF f13600h;

    /* renamed from: i */
    private float f13601i;

    /* renamed from: j */
    private int f13602j;

    /* renamed from: k */
    private float f13603k;

    /* renamed from: l */
    private float f13604l;

    /* renamed from: m */
    private float f13605m;

    /* renamed from: n */
    private int f13606n;

    /* renamed from: o */
    private int f13607o;

    /* renamed from: p */
    private int f13608p;

    /* renamed from: q */
    private float f13609q;

    /* renamed from: r */
    private int f13610r;

    public ProgressCircle(Context context) {
        this(context, null);
    }

    public ProgressCircle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14576d(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m14579a(Canvas canvas) {
        int i = this.f13610r;
        canvas.drawCircle(i, i, this.f13601i, this.f13596d);
    }

    /* renamed from: b */
    private void m14578b(Canvas canvas) {
        if (this.f13600h == null) {
            float f = this.f13610r - this.f13605m;
            this.f13600h = new RectF(f, f, getWidth() - f, getHeight() - f);
        }
        canvas.drawArc(this.f13600h, this.f13609q, (this.f13608p * 360.0f) / this.f13607o, true, this.f13597e);
    }

    /* renamed from: c */
    private void m14577c(Canvas canvas) {
        int i;
        String str;
        if (this.f13607o == 100) {
            str = this.f13608p + "%";
        } else {
            str = ((int) (((this.f13608p * 1.0f) / i) * 100.0f)) + "%";
        }
        int width = canvas.getWidth() / 2;
        this.f13598f.measureText(str);
        int height = canvas.getHeight() / 2;
        this.f13598f.ascent();
        this.f13598f.descent();
    }

    /* renamed from: d */
    private void m14576d(Context context, AttributeSet attributeSet, int i) {
        m14571i(context);
        m14572h(context, attributeSet, i);
        m14575e();
        m14570j();
    }

    /* renamed from: e */
    private void m14575e() {
        this.f13601i = this.f13604l - (this.f13603k / 2.0f);
    }

    /* renamed from: f */
    private void m14574f() {
        Paint paint = new Paint(1);
        this.f13596d = paint;
        paint.setColor(this.f13602j);
        this.f13596d.setStyle(Paint.Style.STROKE);
        this.f13596d.setStrokeWidth(this.f13603k);
    }

    /* renamed from: g */
    private void m14573g() {
        Paint paint = new Paint(1);
        this.f13597e = paint;
        paint.setColor(this.f13606n);
        this.f13597e.setStyle(Paint.Style.FILL);
    }

    /* renamed from: h */
    private void m14572h(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1442i.f6807q1, i, 0);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == C1442i.f6811r1) {
                this.f13602j = obtainStyledAttributes.getColor(index, f13594b);
            }
            if (index == C1442i.f6814s1) {
                this.f13603k = obtainStyledAttributes.getDimension(index, this.f13603k);
            }
            if (index == C1442i.f6817t1) {
                this.f13604l = obtainStyledAttributes.getDimension(index, this.f13604l);
            }
            if (index == C1442i.f6820u1) {
                this.f13606n = obtainStyledAttributes.getColor(index, f13595c);
            }
            if (index == C1442i.f6823v1) {
                this.f13607o = obtainStyledAttributes.getInt(index, 100);
            }
            if (index == C1442i.f6826w1) {
                this.f13608p = obtainStyledAttributes.getInt(index, 0);
            }
            if (index == C1442i.f6829x1) {
                this.f13609q = obtainStyledAttributes.getFloat(index, -90.0f);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: i */
    private void m14571i(Context context) {
        this.f13599g = C1454b0.m20689a(context, 50);
        this.f13602j = f13594b;
        this.f13603k = C1454b0.m20689a(getContext(), 2);
        this.f13604l = this.f13599g / 2.0f;
        this.f13606n = f13595c;
        this.f13607o = 100;
        this.f13608p = 0;
        this.f13609q = -90.0f;
    }

    /* renamed from: j */
    private void m14570j() {
        m14574f();
        m14573g();
        m14569k();
    }

    /* renamed from: k */
    private void m14569k() {
        Paint paint = new Paint(1);
        this.f13598f = paint;
        paint.setColor(-7829368);
        this.f13598f.setTextSize(C1454b0.m20688b(getContext(), 12.0f));
    }

    /* renamed from: l */
    private boolean m14568l() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* renamed from: m */
    private void m14567m() {
        int width = getWidth() >> 1;
        this.f13610r = width;
        float min = Math.min(width, this.f13604l);
        this.f13604l = min;
        float min2 = Math.min(min, this.f13603k);
        this.f13603k = min2;
        float f = this.f13604l - (min2 / 2.0f);
        this.f13601i = f;
        this.f13605m = f - (min2 / 2.0f);
    }

    public int getMaxProgress() {
        return this.f13607o;
    }

    public int getProgress() {
        return this.f13608p;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m14567m();
        m14579a(canvas);
        m14578b(canvas);
        m14577c(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            size = (int) (this.f13599g + 0.5f);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = (int) (this.f13599g + 0.5f);
        }
        setMeasuredDimension(size, size2);
    }

    public void setProgress(int i) {
        if (i < 0 || i > this.f13607o) {
            Log.w(f13593a, "Max progress can't be less than zero");
            return;
        }
        this.f13608p = i;
        if (m14568l()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }
}
