package com.scwang.smartrefresh.layout.header;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import e.r.a.a.a.g;
import e.r.a.a.a.j;

/* loaded from: classes.dex */
public class BezierRadarHeader extends InternalAbstract implements g {

    /* renamed from: e  reason: collision with root package name */
    public int f3011e;

    /* renamed from: f  reason: collision with root package name */
    public int f3012f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3013g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3014h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3015i;
    public boolean j;
    public Path k;
    public Paint l;
    public int m;
    public int n;
    public int o;
    public int p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int u;
    public float v;
    public float w;
    public float x;
    public Animator y;
    public RectF z;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3016a = new int[RefreshState.values().length];

        static {
            try {
                f3016a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3016a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public byte f3017b;

        public b(byte b2) {
            this.f3017b = b2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b2 = this.f3017b;
            if (b2 == 0) {
                BezierRadarHeader.this.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b2) {
                BezierRadarHeader bezierRadarHeader = BezierRadarHeader.this;
                if (bezierRadarHeader.f3015i) {
                    valueAnimator.cancel();
                    return;
                }
                bezierRadarHeader.n = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
            } else if (2 == b2) {
                BezierRadarHeader.this.q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b2) {
                BezierRadarHeader.this.t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b2) {
                BezierRadarHeader.this.u = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    public void a(Canvas canvas, int i2) {
        int i3;
        this.k.reset();
        this.k.lineTo(0.0f, this.m);
        Path path = this.k;
        int i4 = this.o;
        float f2 = i4 >= 0 ? i4 : i2 / 2.0f;
        float f3 = i2;
        path.quadTo(f2, this.n + i3, f3, this.m);
        this.k.lineTo(f3, 0.0f);
        this.l.setColor(this.f3012f);
        canvas.drawPath(this.k, this.l);
    }

    public void b(Canvas canvas, int i2, int i3) {
        if (this.y != null || isInEditMode()) {
            float f2 = this.v;
            float f3 = this.x;
            float f4 = f2 * f3;
            float f5 = this.w * f3;
            this.l.setColor(this.f3011e);
            this.l.setStyle(Paint.Style.FILL);
            float f6 = i2 / 2.0f;
            float f7 = i3 / 2.0f;
            canvas.drawCircle(f6, f7, f4, this.l);
            this.l.setStyle(Paint.Style.STROKE);
            float f8 = f5 + f4;
            canvas.drawCircle(f6, f7, f8, this.l);
            this.l.setColor((this.f3012f & ViewCompat.MEASURED_SIZE_MASK) | 1426063360);
            this.l.setStyle(Paint.Style.FILL);
            this.z.set(f6 - f4, f7 - f4, f6 + f4, f4 + f7);
            canvas.drawArc(this.z, 270.0f, this.u, true, this.l);
            this.l.setStyle(Paint.Style.STROKE);
            this.z.set(f6 - f8, f7 - f8, f6 + f8, f7 + f8);
            canvas.drawArc(this.z, 270.0f, this.u, false, this.l);
            this.l.setStyle(Paint.Style.FILL);
        }
    }

    public void c(Canvas canvas, int i2, int i3) {
        if (this.t > 0.0f) {
            this.l.setColor(this.f3011e);
            canvas.drawCircle(i2 / 2.0f, i3 / 2.0f, this.t, this.l);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = isInEditMode() ? getHeight() : this.p;
        a(canvas, width);
        a(canvas, width, height);
        b(canvas, width, height);
        c(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public boolean isSupportHorizontalDrag() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.y;
        if (animator != null) {
            animator.removeAllListeners();
            this.y.end();
            this.y = null;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void onHorizontalDrag(float f2, int i2, int i3) {
        this.o = i2;
        invalidate();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        this.p = i2;
        if (z || this.f3015i) {
            this.f3015i = true;
            this.m = Math.min(i3, i2);
            this.n = (int) (Math.max(0, i2 - i3) * 1.9f);
            this.r = f2;
            invalidate();
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0 && !this.f3013g) {
            b(iArr[0]);
            this.f3013g = false;
        }
        if (iArr.length > 1 && !this.f3014h) {
            a(iArr[1]);
            this.f3014h = false;
        }
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.j = false;
        this.o = -1;
        this.p = 0;
        this.u = 0;
        this.v = 0.0f;
        this.w = 0.0f;
        this.x = 0.0f;
        this.z = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f3028c = e.r.a.a.b.b.f11623f;
        this.k = new Path();
        this.l = new Paint();
        this.l.setAntiAlias(true);
        this.s = e.r.a.a.f.b.a(7.0f);
        this.v = e.r.a.a.f.b.a(20.0f);
        this.w = e.r.a.a.f.b.a(7.0f);
        this.l.setStrokeWidth(e.r.a.a.f.b.a(3.0f));
        setMinimumHeight(e.r.a.a.f.b.a(100.0f));
        if (isInEditMode()) {
            this.m = 1000;
            this.x = 1.0f;
            this.u = 270;
        } else {
            this.x = 0.0f;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BezierRadarHeader);
        this.j = obtainStyledAttributes.getBoolean(R$styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.j);
        a(obtainStyledAttributes.getColor(R$styleable.BezierRadarHeader_srlAccentColor, -1));
        b(obtainStyledAttributes.getColor(R$styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.f3014h = obtainStyledAttributes.hasValue(R$styleable.BezierRadarHeader_srlAccentColor);
        this.f3013g = obtainStyledAttributes.hasValue(R$styleable.BezierRadarHeader_srlPrimaryColor);
        obtainStyledAttributes.recycle();
    }

    public void a(Canvas canvas, int i2, int i3) {
        float f2 = 0.0f;
        if (this.q > 0.0f) {
            this.l.setColor(this.f3011e);
            float a2 = e.r.a.a.f.b.a(i3);
            float f3 = i2;
            float f4 = 7.0f;
            float f5 = (f3 * 1.0f) / 7.0f;
            float f6 = this.r;
            float f7 = (f5 * f6) - (f6 > 1.0f ? ((f6 - 1.0f) * f5) / f6 : 0.0f);
            float f8 = i3;
            float f9 = this.r;
            if (f9 > 1.0f) {
                f2 = (((f9 - 1.0f) * f8) / 2.0f) / f9;
            }
            float f10 = f8 - f2;
            int i4 = 0;
            while (i4 < 7) {
                float f11 = (i4 + 1.0f) - 4.0f;
                Paint paint = this.l;
                double abs = this.q * (1.0f - ((Math.abs(f11) / f4) * 2.0f)) * 255.0f;
                double d2 = a2;
                Double.isNaN(d2);
                Double.isNaN(abs);
                paint.setAlpha((int) (abs * (1.0d - (1.0d / Math.pow((d2 / 800.0d) + 1.0d, 15.0d)))));
                float f12 = this.s * (1.0f - (1.0f / ((a2 / 10.0f) + 1.0f)));
                canvas.drawCircle(((f3 / 2.0f) - (f12 / 2.0f)) + (f7 * f11), f10 / 2.0f, f12, this.l);
                i4++;
                f4 = 7.0f;
            }
            this.l.setAlpha(255);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public int a(@NonNull j jVar, boolean z) {
        Animator animator = this.y;
        if (animator != null) {
            animator.removeAllListeners();
            this.y.end();
            this.y = null;
        }
        int width = getWidth();
        int i2 = this.p;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v, (float) Math.sqrt((width * width) + (i2 * i2)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new b((byte) 3));
        ofFloat.start();
        return 400;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void b(@NonNull j jVar, int i2, int i3) {
        this.m = i2 - 1;
        this.f3015i = false;
        e.r.a.a.f.b bVar = new e.r.a.a.f.b(e.r.a.a.f.b.f11652c);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(bVar);
        ofFloat.addUpdateListener(new b((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(bVar);
        ofFloat2.addUpdateListener(new b((byte) 0));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new b((byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i4 = this.n;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i4, 0, -((int) (i4 * 0.8f)), 0, -((int) (i4 * 0.4f)), 0);
        ofInt2.addUpdateListener(new b((byte) 1));
        ofInt2.setInterpolator(new e.r.a.a.f.b(e.r.a.a.f.b.f11652c));
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.y = animatorSet;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.e.f
    public void a(@NonNull j jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        int i2 = a.f3016a[refreshState2.ordinal()];
        if (i2 == 1 || i2 == 2) {
            this.q = 1.0f;
            this.x = 0.0f;
            this.t = 0.0f;
        }
    }

    public BezierRadarHeader a(@ColorInt int i2) {
        this.f3011e = i2;
        this.f3014h = true;
        return this;
    }

    public BezierRadarHeader b(@ColorInt int i2) {
        this.f3012f = i2;
        this.f3013g = true;
        return this;
    }
}
