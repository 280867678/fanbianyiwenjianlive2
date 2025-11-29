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
import p063c.p089d.p090a.C1451i;
import p063c.p089d.p090a.p093l.C1471d0;

/* loaded from: classes.dex */
public class ProgressCircle extends View {

    /* renamed from: a */
    private static final String f13755a = ProgressCircle.class.getSimpleName();

    /* renamed from: b */
    private static final int f13756b = Color.parseColor("#ffffff");

    /* renamed from: c */
    private static final int f13757c = Color.parseColor("#ffffff");

    /* renamed from: d */
    private Paint f13758d;

    /* renamed from: e */
    private Paint f13759e;

    /* renamed from: f */
    private Paint f13760f;

    /* renamed from: g */
    private float f13761g;

    /* renamed from: h */
    private RectF f13762h;

    /* renamed from: i */
    private float f13763i;

    /* renamed from: j */
    private int f13764j;

    /* renamed from: k */
    private float f13765k;

    /* renamed from: l */
    private float f13766l;

    /* renamed from: m */
    private float f13767m;

    /* renamed from: n */
    private int f13768n;

    /* renamed from: o */
    private int f13769o;

    /* renamed from: p */
    private int f13770p;

    /* renamed from: q */
    private float f13771q;

    /* renamed from: r */
    private int f13772r;

    public ProgressCircle(Context context) {
        this(context, null);
    }

    public ProgressCircle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m15500d(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m15503a(Canvas canvas) {
        int i = this.f13772r;
        canvas.drawCircle(i, i, this.f13763i, this.f13758d);
    }

    /* renamed from: b */
    private void m15502b(Canvas canvas) {
        if (this.f13762h == null) {
            float f = this.f13772r - this.f13767m;
            this.f13762h = new RectF(f, f, getWidth() - f, getHeight() - f);
        }
        canvas.drawArc(this.f13762h, this.f13771q, (this.f13770p * 360.0f) / this.f13769o, true, this.f13759e);
    }

    /* renamed from: c */
    private void m15501c(Canvas canvas) {
        int i;
        String str;
        if (this.f13769o == 100) {
            str = this.f13770p + "%";
        } else {
            str = ((int) (((this.f13770p * 1.0f) / i) * 100.0f)) + "%";
        }
        int width = canvas.getWidth() / 2;
        this.f13760f.measureText(str);
        int height = canvas.getHeight() / 2;
        this.f13760f.ascent();
        this.f13760f.descent();
    }

    /* renamed from: d */
    private void m15500d(Context context, AttributeSet attributeSet, int i) {
        m15495i(context);
        m15496h(context, attributeSet, i);
        m15499e();
        m15494j();
    }

    /* renamed from: e */
    private void m15499e() {
        this.f13763i = this.f13766l - (this.f13765k / 2.0f);
    }

    /* renamed from: f */
    private void m15498f() {
        Paint paint = new Paint(1);
        this.f13758d = paint;
        paint.setColor(this.f13764j);
        this.f13758d.setStyle(Paint.Style.STROKE);
        this.f13758d.setStrokeWidth(this.f13765k);
    }

    /* renamed from: g */
    private void m15497g() {
        Paint paint = new Paint(1);
        this.f13759e = paint;
        paint.setColor(this.f13768n);
        this.f13759e.setStyle(Paint.Style.FILL);
    }

    /* renamed from: h */
    private void m15496h(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1451i.f6803r1, i, 0);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == C1451i.f6807s1) {
                this.f13764j = obtainStyledAttributes.getColor(index, f13756b);
            }
            if (index == C1451i.f6810t1) {
                this.f13765k = obtainStyledAttributes.getDimension(index, this.f13765k);
            }
            if (index == C1451i.f6813u1) {
                this.f13766l = obtainStyledAttributes.getDimension(index, this.f13766l);
            }
            if (index == C1451i.f6816v1) {
                this.f13768n = obtainStyledAttributes.getColor(index, f13757c);
            }
            if (index == C1451i.f6819w1) {
                this.f13769o = obtainStyledAttributes.getInt(index, 100);
            }
            if (index == C1451i.f6822x1) {
                this.f13770p = obtainStyledAttributes.getInt(index, 0);
            }
            if (index == C1451i.f6825y1) {
                this.f13771q = obtainStyledAttributes.getFloat(index, -90.0f);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: i */
    private void m15495i(Context context) {
        this.f13761g = C1471d0.m21710a(context, 50);
        this.f13764j = f13756b;
        this.f13765k = C1471d0.m21710a(getContext(), 2);
        this.f13766l = this.f13761g / 2.0f;
        this.f13768n = f13757c;
        this.f13769o = 100;
        this.f13770p = 0;
        this.f13771q = -90.0f;
    }

    /* renamed from: j */
    private void m15494j() {
        m15498f();
        m15497g();
        m15493k();
    }

    /* renamed from: k */
    private void m15493k() {
        Paint paint = new Paint(1);
        this.f13760f = paint;
        paint.setColor(-7829368);
        this.f13760f.setTextSize(C1471d0.m21709b(getContext(), 12.0f));
    }

    /* renamed from: l */
    private boolean m15492l() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* renamed from: m */
    private void m15491m() {
        int width = getWidth() >> 1;
        this.f13772r = width;
        float min = Math.min(width, this.f13766l);
        this.f13766l = min;
        float min2 = Math.min(min, this.f13765k);
        this.f13765k = min2;
        float f = this.f13766l - (min2 / 2.0f);
        this.f13763i = f;
        this.f13767m = f - (min2 / 2.0f);
    }

    public int getMaxProgress() {
        return this.f13769o;
    }

    public int getProgress() {
        return this.f13770p;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m15491m();
        m15503a(canvas);
        m15502b(canvas);
        m15501c(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            size = (int) (this.f13761g + 0.5f);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = (int) (this.f13761g + 0.5f);
        }
        setMeasuredDimension(size, size2);
    }

    public void setProgress(int i) {
        if (i < 0 || i > this.f13769o) {
            Log.w(f13755a, "Max progress can't be less than zero");
            return;
        }
        this.f13770p = i;
        if (m15492l()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }
}
