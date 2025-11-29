package com.ibase.glide.progress;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ProgressBar;
import com.ibase.glide.R$styleable;
import e.n.a.j.b;

/* loaded from: classes.dex */
public class CircleProgressView extends ProgressBar {
    public Paint A;
    public int B;
    public int C;

    /* renamed from: b  reason: collision with root package name */
    public int f2765b;

    /* renamed from: c  reason: collision with root package name */
    public int f2766c;

    /* renamed from: d  reason: collision with root package name */
    public int f2767d;

    /* renamed from: e  reason: collision with root package name */
    public int f2768e;

    /* renamed from: f  reason: collision with root package name */
    public int f2769f;

    /* renamed from: g  reason: collision with root package name */
    public int f2770g;

    /* renamed from: h  reason: collision with root package name */
    public float f2771h;

    /* renamed from: i  reason: collision with root package name */
    public String f2772i;
    public String j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public RectF t;
    public RectF u;
    public int v;
    public Paint w;
    public Paint x;
    public Paint y;
    public Paint z;

    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircleProgressView.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public CircleProgressView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.w = new Paint();
        this.w.setColor(this.f2770g);
        this.w.setStyle(Paint.Style.FILL);
        this.w.setTextSize(this.f2769f);
        this.w.setTextSkewX(this.f2771h);
        this.w.setAntiAlias(true);
        this.x = new Paint();
        this.x.setColor(this.f2768e);
        this.x.setStyle(this.p == 2 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.x.setAntiAlias(true);
        this.x.setStrokeWidth(this.f2766c);
        this.y = new Paint();
        this.y.setColor(this.f2767d);
        this.y.setStyle(this.p == 2 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.y.setAntiAlias(true);
        this.y.setStrokeCap(this.l ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        this.y.setStrokeWidth(this.f2765b);
        if (this.s) {
            this.z = new Paint();
            this.z.setStyle(Paint.Style.FILL);
            this.z.setAntiAlias(true);
            this.z.setColor(this.o);
        }
        if (this.p == 2) {
            this.A = new Paint();
            this.A.setStyle(Paint.Style.STROKE);
            this.A.setColor(this.r);
            this.A.setStrokeWidth(this.v);
            this.A.setAntiAlias(true);
        }
    }

    public final void b(Canvas canvas) {
        canvas.save();
        canvas.translate(this.B / 2, this.C / 2);
        float progress = (getProgress() * 1.0f) / getMax();
        int i2 = this.m;
        float acos = (float) ((Math.acos((i2 - (progress * (i2 * 2))) / i2) * 180.0d) / 3.141592653589793d);
        float f2 = acos * 2.0f;
        int i3 = this.m;
        this.t = new RectF(-i3, -i3, i3, i3);
        this.x.setStyle(Paint.Style.FILL);
        canvas.drawArc(this.t, acos + 90.0f, 360.0f - f2, false, this.x);
        canvas.rotate(180.0f);
        this.y.setStyle(Paint.Style.FILL);
        canvas.drawArc(this.t, 270.0f - acos, f2, false, this.y);
        canvas.rotate(180.0f);
        if (this.k) {
            String str = this.j + getProgress() + this.f2772i;
            canvas.drawText(str, (-this.w.measureText(str)) / 2.0f, (-(this.w.descent() + this.w.ascent())) / 2.0f, this.w);
        }
    }

    public final void c(Canvas canvas) {
        canvas.save();
        canvas.translate(this.B / 2, this.C / 2);
        if (this.s) {
            canvas.drawCircle(0.0f, 0.0f, this.m - (Math.min(this.f2765b, this.f2766c) / 2), this.z);
        }
        if (this.k) {
            String str = this.j + getProgress() + this.f2772i;
            canvas.drawText(str, (-this.w.measureText(str)) / 2.0f, (-(this.w.descent() + this.w.ascent())) / 2.0f, this.w);
        }
        float progress = ((getProgress() * 1.0f) / getMax()) * 360.0f;
        if (progress != 360.0f) {
            canvas.drawArc(this.t, progress + this.n, 360.0f - progress, false, this.x);
        }
        canvas.drawArc(this.t, this.n, progress, false, this.y);
        canvas.restore();
    }

    public int getInnerBackgroundColor() {
        return this.o;
    }

    public int getInnerPadding() {
        return this.q;
    }

    public int getNormalBarColor() {
        return this.f2768e;
    }

    public int getNormalBarSize() {
        return this.f2766c;
    }

    public int getOuterColor() {
        return this.r;
    }

    public int getOuterSize() {
        return this.v;
    }

    public int getProgressStyle() {
        return this.p;
    }

    public int getRadius() {
        return this.m;
    }

    public int getReachBarColor() {
        return this.f2767d;
    }

    public int getReachBarSize() {
        return this.f2765b;
    }

    public int getStartArc() {
        return this.n;
    }

    public int getTextColor() {
        return this.f2770g;
    }

    public String getTextPrefix() {
        return this.j;
    }

    public int getTextSize() {
        return this.f2769f;
    }

    public float getTextSkewX() {
        return this.f2771h;
    }

    public String getTextSuffix() {
        return this.f2772i;
    }

    @Override // android.view.View
    public void invalidate() {
        a();
        super.invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        int i2 = this.p;
        if (i2 == 0) {
            c(canvas);
        } else if (i2 == 1) {
            b(canvas);
        } else if (i2 == 2) {
            a(canvas);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int max = Math.max(this.f2765b, this.f2766c);
        int max2 = Math.max(max, this.v);
        int i6 = this.p;
        int i7 = 0;
        if (i6 != 0) {
            if (i6 == 1) {
                i7 = getPaddingTop() + getPaddingBottom() + Math.abs(this.m * 2);
                i5 = getPaddingLeft() + getPaddingRight();
                max2 = Math.abs(this.m * 2);
            } else if (i6 != 2) {
                i4 = 0;
            } else {
                i7 = getPaddingTop() + getPaddingBottom() + Math.abs(this.m * 2) + max2;
                i5 = getPaddingLeft() + getPaddingRight() + Math.abs(this.m * 2);
            }
            i4 = i5 + max2;
        } else {
            i7 = getPaddingTop() + getPaddingBottom() + Math.abs(this.m * 2) + max;
            i4 = max + getPaddingLeft() + getPaddingRight() + Math.abs(this.m * 2);
        }
        this.B = ProgressBar.resolveSize(i4, i2);
        this.C = ProgressBar.resolveSize(i7, i3);
        setMeasuredDimension(this.B, this.C);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.p = bundle.getInt("progressStyle");
            this.m = bundle.getInt("radius");
            this.l = bundle.getBoolean("isReachCapRound");
            this.n = bundle.getInt("startArc");
            this.o = bundle.getInt("innerBgColor");
            this.q = bundle.getInt("innerPadding");
            this.r = bundle.getInt("outerColor");
            this.v = bundle.getInt("outerSize");
            this.f2770g = bundle.getInt("textColor");
            this.f2769f = bundle.getInt("textSize");
            this.f2771h = bundle.getFloat("textSkewX");
            this.k = bundle.getBoolean("textVisible");
            this.f2772i = bundle.getString("textSuffix");
            this.j = bundle.getString("textPrefix");
            this.f2767d = bundle.getInt("reachBarColor");
            this.f2765b = bundle.getInt("reachBarSize");
            this.f2768e = bundle.getInt("normalBarColor");
            this.f2766c = bundle.getInt("normalBarSize");
            a();
            super.onRestoreInstanceState(bundle.getParcelable("state"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state", super.onSaveInstanceState());
        bundle.putInt("progressStyle", getProgressStyle());
        bundle.putInt("radius", getRadius());
        bundle.putBoolean("isReachCapRound", b());
        bundle.putInt("startArc", getStartArc());
        bundle.putInt("innerBgColor", getInnerBackgroundColor());
        bundle.putInt("innerPadding", getInnerPadding());
        bundle.putInt("outerColor", getOuterColor());
        bundle.putInt("outerSize", getOuterSize());
        bundle.putInt("textColor", getTextColor());
        bundle.putInt("textSize", getTextSize());
        bundle.putFloat("textSkewX", getTextSkewX());
        bundle.putBoolean("textVisible", c());
        bundle.putString("textSuffix", getTextSuffix());
        bundle.putString("textPrefix", getTextPrefix());
        bundle.putInt("reachBarColor", getReachBarColor());
        bundle.putInt("reachBarSize", getReachBarSize());
        bundle.putInt("normalBarColor", getNormalBarColor());
        bundle.putInt("normalBarSize", getNormalBarSize());
        return bundle;
    }

    public void setInnerBackgroundColor(int i2) {
        this.o = i2;
        invalidate();
    }

    public void setInnerPadding(int i2) {
        this.q = b.a(getContext(), i2);
        int i3 = (this.m - (this.v / 2)) - this.q;
        float f2 = -i3;
        float f3 = i3;
        this.u = new RectF(f2, f2, f3, f3);
        invalidate();
    }

    public void setNormalBarColor(int i2) {
        this.f2768e = i2;
        invalidate();
    }

    public void setNormalBarSize(int i2) {
        this.f2766c = b.a(getContext(), i2);
        invalidate();
    }

    public void setOuterColor(int i2) {
        this.r = i2;
        invalidate();
    }

    public void setOuterSize(int i2) {
        this.v = b.a(getContext(), i2);
        invalidate();
    }

    public void setProgressInTime(int i2, long j) {
        setProgressInTime(i2, getProgress(), j);
    }

    public void setProgressStyle(int i2) {
        this.p = i2;
        invalidate();
    }

    public void setRadius(int i2) {
        this.m = b.a(getContext(), i2);
        invalidate();
    }

    public void setReachBarColor(int i2) {
        this.f2767d = i2;
        invalidate();
    }

    public void setReachBarSize(int i2) {
        this.f2765b = b.a(getContext(), i2);
        invalidate();
    }

    public void setReachCapRound(boolean z) {
        this.l = z;
        invalidate();
    }

    public void setStartArc(int i2) {
        this.n = i2;
        invalidate();
    }

    public void setTextColor(int i2) {
        this.f2770g = i2;
        invalidate();
    }

    public void setTextPrefix(String str) {
        this.j = str;
        invalidate();
    }

    public void setTextSize(int i2) {
        this.f2769f = b.b(getContext(), i2);
        invalidate();
    }

    public void setTextSkewX(float f2) {
        this.f2771h = f2;
        invalidate();
    }

    public void setTextSuffix(String str) {
        this.f2772i = str;
        invalidate();
    }

    public void setTextVisible(boolean z) {
        this.k = z;
        invalidate();
    }

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setProgressInTime(int i2, int i3, long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, i3);
        ofInt.addUpdateListener(new a());
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.setDuration(j);
        ofInt.start();
    }

    public CircleProgressView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2765b = b.a(getContext(), 2.0f);
        this.f2766c = b.a(getContext(), 2.0f);
        this.f2767d = Color.parseColor("#108ee9");
        this.f2768e = Color.parseColor("#FFD3D6DA");
        this.f2769f = b.b(getContext(), 14.0f);
        this.f2770g = Color.parseColor("#108ee9");
        this.f2772i = "%";
        this.j = "";
        this.k = true;
        this.m = b.a(getContext(), 20.0f);
        this.p = 0;
        this.q = b.a(getContext(), 1.0f);
        this.v = b.a(getContext(), 1.0f);
        a(attributeSet);
        a();
    }

    public boolean c() {
        return this.k;
    }

    public boolean b() {
        return this.l;
    }

    public final void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.CircleProgressView);
        this.p = obtainStyledAttributes.getInt(R$styleable.CircleProgressView_cpv_progressStyle, 0);
        this.f2766c = (int) obtainStyledAttributes.getDimension(R$styleable.CircleProgressView_cpv_progressNormalSize, this.f2766c);
        this.f2768e = obtainStyledAttributes.getColor(R$styleable.CircleProgressView_cpv_progressNormalColor, this.f2768e);
        this.f2765b = (int) obtainStyledAttributes.getDimension(R$styleable.CircleProgressView_cpv_progressReachSize, this.f2765b);
        this.f2767d = obtainStyledAttributes.getColor(R$styleable.CircleProgressView_cpv_progressReachColor, this.f2767d);
        this.f2769f = (int) obtainStyledAttributes.getDimension(R$styleable.CircleProgressView_cpv_progressTextSize, this.f2769f);
        this.f2770g = obtainStyledAttributes.getColor(R$styleable.CircleProgressView_cpv_progressTextColor, this.f2770g);
        this.f2771h = obtainStyledAttributes.getDimension(R$styleable.CircleProgressView_cpv_progressTextSkewX, 0.0f);
        if (obtainStyledAttributes.hasValue(R$styleable.CircleProgressView_cpv_progressTextSuffix)) {
            this.f2772i = obtainStyledAttributes.getString(R$styleable.CircleProgressView_cpv_progressTextSuffix);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.CircleProgressView_cpv_progressTextPrefix)) {
            this.j = obtainStyledAttributes.getString(R$styleable.CircleProgressView_cpv_progressTextPrefix);
        }
        this.k = obtainStyledAttributes.getBoolean(R$styleable.CircleProgressView_cpv_progressTextVisible, this.k);
        this.m = (int) obtainStyledAttributes.getDimension(R$styleable.CircleProgressView_cpv_radius, this.m);
        int i2 = this.m;
        this.t = new RectF(-i2, -i2, i2, i2);
        int i3 = this.p;
        if (i3 == 0) {
            this.l = obtainStyledAttributes.getBoolean(R$styleable.CircleProgressView_cpv_reachCapRound, true);
            this.n = obtainStyledAttributes.getInt(R$styleable.CircleProgressView_cpv_progressStartArc, 0) + 270;
            if (obtainStyledAttributes.hasValue(R$styleable.CircleProgressView_cpv_innerBackgroundColor)) {
                this.o = obtainStyledAttributes.getColor(R$styleable.CircleProgressView_cpv_innerBackgroundColor, Color.argb(0, 0, 0, 0));
                this.s = true;
            }
        } else if (i3 == 1) {
            this.f2765b = 0;
            this.f2766c = 0;
            this.v = 0;
        } else if (i3 == 2) {
            this.n = obtainStyledAttributes.getInt(R$styleable.CircleProgressView_cpv_progressStartArc, 0) + 270;
            this.q = (int) obtainStyledAttributes.getDimension(R$styleable.CircleProgressView_cpv_innerPadding, this.q);
            this.r = obtainStyledAttributes.getColor(R$styleable.CircleProgressView_cpv_outerColor, this.f2767d);
            this.v = (int) obtainStyledAttributes.getDimension(R$styleable.CircleProgressView_cpv_outerSize, this.v);
            this.f2765b = 0;
            this.f2766c = 0;
            if (!obtainStyledAttributes.hasValue(R$styleable.CircleProgressView_cpv_progressNormalColor)) {
                this.f2768e = 0;
            }
            int i4 = (this.m - (this.v / 2)) - this.q;
            float f2 = -i4;
            float f3 = i4;
            this.u = new RectF(f2, f2, f3, f3);
        }
        obtainStyledAttributes.recycle();
    }

    public final void a(Canvas canvas) {
        canvas.save();
        canvas.translate(this.B / 2, this.C / 2);
        canvas.drawArc(this.t, 0.0f, 360.0f, false, this.A);
        float progress = ((getProgress() * 1.0f) / getMax()) * 360.0f;
        canvas.drawArc(this.u, this.n, progress, true, this.y);
        if (progress != 360.0f) {
            canvas.drawArc(this.u, progress + this.n, 360.0f - progress, true, this.x);
        }
        canvas.restore();
    }
}
