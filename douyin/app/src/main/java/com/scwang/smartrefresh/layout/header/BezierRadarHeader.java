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
import android.os.Build;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.scwang.smartrefresh.layout.R;
import com.scwang.smartrefresh.layout.b.g;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.d.e;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;

/* loaded from: classes2.dex */
public class BezierRadarHeader extends InternalAbstract implements g {
    protected static final byte M0 = 0;
    protected static final byte N0 = 1;
    protected static final byte O0 = 2;
    protected static final byte P0 = 3;
    protected static final byte Q0 = 4;
    protected int A0;
    protected int B0;
    protected float C0;
    protected float D0;
    protected float E0;
    protected float F0;
    protected int G0;
    protected float H0;
    protected float I0;
    protected float J0;
    protected Animator K0;
    protected RectF L0;
    protected int r0;
    protected int s0;
    protected boolean t0;
    protected boolean u0;
    protected boolean v0;
    protected boolean w0;
    protected Path x0;
    protected Paint y0;
    protected int z0;

    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9432a = new int[RefreshState.values().length];

        static {
            try {
                f9432a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9432a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    protected class b implements ValueAnimator.AnimatorUpdateListener {
        byte o0;

        b(byte b2) {
            this.o0 = b2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b2 = this.o0;
            if (b2 == 0) {
                BezierRadarHeader.this.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b2) {
                BezierRadarHeader bezierRadarHeader = BezierRadarHeader.this;
                if (bezierRadarHeader.v0) {
                    valueAnimator.cancel();
                    return;
                }
                bezierRadarHeader.A0 = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
            } else if (2 == b2) {
                BezierRadarHeader.this.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b2) {
                BezierRadarHeader.this.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b2) {
                BezierRadarHeader.this.G0 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    protected void a(Canvas canvas, int i) {
        int i2;
        this.x0.reset();
        this.x0.lineTo(0.0f, this.z0);
        Path path = this.x0;
        int i3 = this.B0;
        if (i3 < 0) {
            i3 = i / 2;
        }
        float f = i;
        path.quadTo(i3, this.A0 + i2, f, this.z0);
        this.x0.lineTo(f, 0.0f);
        this.y0.setColor(this.s0);
        canvas.drawPath(this.x0, this.y0);
    }

    protected void b(Canvas canvas, int i, int i2) {
        if (this.K0 != null || isInEditMode()) {
            float f = this.H0;
            float f2 = this.J0;
            float f3 = f * f2;
            float f4 = this.I0 * f2;
            this.y0.setColor(this.r0);
            this.y0.setStyle(Paint.Style.FILL);
            float f5 = i / 2;
            float f6 = i2 / 2;
            canvas.drawCircle(f5, f6, f3, this.y0);
            this.y0.setStyle(Paint.Style.STROKE);
            float f7 = f4 + f3;
            canvas.drawCircle(f5, f6, f7, this.y0);
            this.y0.setColor((this.s0 & ViewCompat.s) | 1426063360);
            this.y0.setStyle(Paint.Style.FILL);
            this.L0.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.L0, 270.0f, this.G0, true, this.y0);
            this.y0.setStyle(Paint.Style.STROKE);
            this.L0.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.L0, 270.0f, this.G0, false, this.y0);
            this.y0.setStyle(Paint.Style.FILL);
        }
    }

    protected void c(Canvas canvas, int i, int i2) {
        if (this.F0 > 0.0f) {
            this.y0.setColor(this.r0);
            canvas.drawCircle(i / 2, i2 / 2, this.F0, this.y0);
        }
    }

    public BezierRadarHeader d(@ColorRes int i) {
        c(e.a(getContext(), i));
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        a(canvas, width);
        a(canvas, width, height);
        b(canvas, width, height);
        c(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.K0;
        if (animator != null) {
            animator.removeAllListeners();
            this.K0.end();
            this.K0 = null;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0 && !this.t0) {
            c(iArr[0]);
            this.t0 = false;
        }
        if (iArr.length > 1 && !this.u0) {
            a(iArr[1]);
            this.u0 = false;
        }
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w0 = false;
        this.B0 = -1;
        this.G0 = 0;
        this.H0 = 0.0f;
        this.I0 = 0.0f;
        this.J0 = 0.0f;
        this.L0 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.p0 = SpinnerStyle.Scale;
        com.scwang.smartrefresh.layout.d.b bVar = new com.scwang.smartrefresh.layout.d.b();
        this.x0 = new Path();
        this.y0 = new Paint();
        this.y0.setAntiAlias(true);
        this.E0 = bVar.a(7.0f);
        this.H0 = bVar.a(20.0f);
        this.I0 = bVar.a(7.0f);
        this.y0.setStrokeWidth(bVar.a(3.0f));
        setMinimumHeight(bVar.a(100.0f));
        if (isInEditMode()) {
            this.z0 = 1000;
            this.J0 = 1.0f;
            this.G0 = 270;
        } else {
            this.J0 = 0.0f;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BezierRadarHeader);
        this.w0 = obtainStyledAttributes.getBoolean(R.styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.w0);
        a(obtainStyledAttributes.getColor(R.styleable.BezierRadarHeader_srlAccentColor, -1));
        c(obtainStyledAttributes.getColor(R.styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.u0 = obtainStyledAttributes.hasValue(R.styleable.BezierRadarHeader_srlAccentColor);
        this.t0 = obtainStyledAttributes.hasValue(R.styleable.BezierRadarHeader_srlPrimaryColor);
        obtainStyledAttributes.recycle();
    }

    public BezierRadarHeader c(@ColorInt int i) {
        this.s0 = i;
        this.t0 = true;
        return this;
    }

    protected void a(Canvas canvas, int i, int i2) {
        float f = 0.0f;
        if (this.C0 > 0.0f) {
            this.y0.setColor(this.r0);
            float b2 = com.scwang.smartrefresh.layout.d.b.b(i2);
            float f2 = i / 7;
            float f3 = this.D0;
            float f4 = 1.0f;
            float f5 = (f2 * f3) - (f3 > 1.0f ? ((f3 - 1.0f) * f2) / f3 : 0.0f);
            float f6 = i2;
            float f7 = this.D0;
            float f8 = 2.0f;
            if (f7 > 1.0f) {
                f = (((f7 - 1.0f) * f6) / 2.0f) / f7;
            }
            float f9 = f6 - f;
            int i3 = 0;
            while (i3 < 7) {
                float f10 = (i3 + f4) - 4.0f;
                this.y0.setAlpha((int) (this.C0 * (f4 - ((Math.abs(f10) / 7.0f) * f8)) * 255.0f * (1.0d - (1.0d / Math.pow((b2 / 800.0d) + 1.0d, 15.0d)))));
                float f11 = this.E0 * (1.0f - (1.0f / ((b2 / 10.0f) + 1.0f)));
                canvas.drawCircle(((i / 2) - (f11 / 2.0f)) + (f10 * f5), f9 / 2.0f, f11, this.y0);
                i3++;
                f4 = 1.0f;
                f8 = 2.0f;
            }
            this.y0.setAlpha(255);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void a(boolean z, float f, int i, int i2, int i3) {
        if (z || this.v0) {
            this.v0 = true;
            this.z0 = Math.min(i2, i);
            this.A0 = (int) (Math.max(0, i - i2) * 1.9f);
            this.D0 = f;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void b(@NonNull j jVar, int i, int i2) {
        this.z0 = i;
        this.v0 = false;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new b((byte) 4));
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat.addUpdateListener(new b((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat2.addUpdateListener(new b((byte) 0));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i3 = this.A0;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        ofInt2.addUpdateListener(new b((byte) 1));
        ofInt2.setInterpolator(decelerateInterpolator);
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.K0 = animatorSet;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public int a(@NonNull j jVar, boolean z) {
        Animator animator = this.K0;
        if (animator != null) {
            animator.removeAllListeners();
            this.K0.end();
            this.K0 = null;
        }
        int width = getWidth();
        int height = getHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (float) Math.sqrt((width * width) + (height * height)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new b((byte) 3));
        ofFloat.start();
        return 400;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.c.f
    public void a(@NonNull j jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        int i = a.f9432a[refreshState2.ordinal()];
        if (i == 1 || i == 2) {
            this.C0 = 1.0f;
            this.J0 = 0.0f;
            this.F0 = 0.0f;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public boolean a() {
        return this.w0;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void a(float f, int i, int i2) {
        this.B0 = i;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    public BezierRadarHeader b(@ColorRes int i) {
        a(e.a(getContext(), i));
        return this;
    }

    public BezierRadarHeader b(boolean z) {
        this.w0 = z;
        if (!z) {
            this.B0 = -1;
        }
        return this;
    }

    public BezierRadarHeader a(@ColorInt int i) {
        this.r0 = i;
        this.u0 = true;
        return this;
    }
}
