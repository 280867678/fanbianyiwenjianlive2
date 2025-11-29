package com.niming.weipa.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.niming.weipa.R;

/* loaded from: classes2.dex */
public class DYLoadingView extends View {
    private static final float N0 = 0.7f;
    private static final float O0 = 1.3f;
    private static final int P0 = -49088;
    private static final int Q0 = -16716050;
    private static final int R0 = -16777216;
    private static final int S0 = 350;
    private static final int T0 = 80;
    private static final float U0 = 0.2f;
    private static final float V0 = 0.8f;
    private float A0;
    private float B0;
    private Paint C0;
    private Paint D0;
    private Paint E0;
    private Path F0;
    private Path G0;
    private Path H0;
    private float I0;
    private ValueAnimator J0;
    private float K0;
    boolean L0;
    boolean M0;
    private final float o0;
    private final float p0;
    private float q0;
    private float r0;
    private float s0;
    private float t0;
    private float u0;
    private int v0;
    private int w0;
    private int x0;
    private int y0;
    private int z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DYLoadingView.this.K0 = valueAnimator.getAnimatedFraction();
            DYLoadingView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            DYLoadingView.this.L0 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DYLoadingView dYLoadingView = DYLoadingView.this;
            if (!dYLoadingView.L0 && dYLoadingView.J0 != null) {
                DYLoadingView.this.J0.start();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            DYLoadingView dYLoadingView = DYLoadingView.this;
            dYLoadingView.M0 = !dYLoadingView.M0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            DYLoadingView dYLoadingView = DYLoadingView.this;
            dYLoadingView.M0 = !dYLoadingView.M0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DYLoadingView dYLoadingView = DYLoadingView.this;
            dYLoadingView.L0 = false;
            dYLoadingView.M0 = false;
            if (dYLoadingView.J0 != null) {
                DYLoadingView.this.J0.start();
            }
        }
    }

    public DYLoadingView(Context context) {
        this(context, null);
    }

    private void c() {
        float f = this.q0;
        if (f <= 0.0f) {
            f = this.o0;
        }
        this.q0 = f;
        float f2 = this.r0;
        if (f2 <= 0.0f) {
            f2 = this.o0;
        }
        this.r0 = f2;
        float f3 = this.s0;
        if (f3 < 0.0f) {
            f3 = this.p0;
        }
        this.s0 = f3;
        float f4 = this.t0;
        if (f4 < 0.0f) {
            f4 = N0;
        }
        this.t0 = f4;
        float f5 = this.u0;
        if (f5 < 0.0f) {
            f5 = O0;
        }
        this.u0 = f5;
        int i = this.y0;
        if (i <= 0) {
            i = S0;
        }
        this.y0 = i;
        int i2 = this.z0;
        if (i2 < 0) {
            i2 = 80;
        }
        this.z0 = i2;
        float f6 = this.A0;
        if (f6 < 0.0f || f6 > 0.5f) {
            this.A0 = U0;
        }
        float f7 = this.B0;
        if (f7 < 0.5d || f7 > 1.0f) {
            this.B0 = V0;
        }
    }

    private void d() {
        this.K0 = 0.0f;
        b();
        this.J0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.J0.setDuration(this.y0);
        int i = this.z0;
        if (i > 0) {
            this.J0.setStartDelay(i);
            this.J0.setInterpolator(new AccelerateDecelerateInterpolator());
        } else {
            this.J0.setRepeatCount(-1);
            this.J0.setRepeatMode(1);
            this.J0.setInterpolator(new LinearInterpolator());
        }
        this.J0.addUpdateListener(new a());
        this.J0.addListener(new b());
        a();
    }

    private void e() {
        this.C0 = new Paint(1);
        this.D0 = new Paint(1);
        this.E0 = new Paint(1);
        this.C0.setColor(this.v0);
        this.D0.setColor(this.w0);
        this.E0.setColor(this.x0);
        this.F0 = new Path();
        this.G0 = new Path();
        this.H0 = new Path();
    }

    public void b() {
        ValueAnimator valueAnimator = this.J0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J0 = null;
        }
    }

    public int getColor1() {
        return this.v0;
    }

    public int getColor2() {
        return this.w0;
    }

    public int getDuration() {
        return this.y0;
    }

    public float getGap() {
        return this.s0;
    }

    public float getLtrScale() {
        return this.u0;
    }

    public int getMixColor() {
        return this.x0;
    }

    public int getPauseDuration() {
        return this.z0;
    }

    public float getRadius1() {
        return this.q0;
    }

    public float getRadius2() {
        return this.r0;
    }

    public float getRtlScale() {
        return this.t0;
    }

    public float getScaleEndFraction() {
        return this.B0;
    }

    public float getScaleStartFraction() {
        return this.A0;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        b();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        Paint paint2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        super.onDraw(canvas);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (this.M0) {
            f2 = this.q0;
            f = this.r0;
            paint2 = this.C0;
            paint = this.D0;
        } else {
            f2 = this.r0;
            f = this.q0;
            paint2 = this.D0;
            paint = this.C0;
        }
        float f6 = this.I0;
        float measuredWidth = ((getMeasuredWidth() / 2.0f) - (f6 / 2.0f)) + (f6 * this.K0);
        float f7 = this.I0;
        float measuredWidth2 = (getMeasuredWidth() / 2.0f) + (f7 / 2.0f);
        float f8 = this.K0;
        float f9 = measuredWidth2 - (f7 * f8);
        float f10 = this.A0;
        if (f8 <= f10) {
            float f11 = (1.0f / f10) * f8;
            f4 = f2 * (((this.u0 - 1.0f) * f11) + 1.0f);
            f5 = ((this.t0 - 1.0f) * f11) + 1.0f;
        } else {
            float f12 = this.B0;
            if (f8 >= f12) {
                float f13 = (f8 - 1.0f) / (f12 - 1.0f);
                f4 = f2 * (((this.u0 - 1.0f) * f13) + 1.0f);
                f3 = f * (((this.t0 - 1.0f) * f13) + 1.0f);
                this.F0.reset();
                this.F0.addCircle(measuredWidth, measuredHeight, f4, Path.Direction.CW);
                this.G0.reset();
                this.G0.addCircle(f9, measuredHeight, f3, Path.Direction.CW);
                this.H0.op(this.F0, this.G0, Path.Op.INTERSECT);
                canvas.drawPath(this.F0, paint2);
                canvas.drawPath(this.G0, paint);
                canvas.drawPath(this.H0, this.E0);
            }
            f4 = f2 * this.u0;
            f5 = this.t0;
        }
        f3 = f * f5;
        this.F0.reset();
        this.F0.addCircle(measuredWidth, measuredHeight, f4, Path.Direction.CW);
        this.G0.reset();
        this.G0.addCircle(f9, measuredHeight, f3, Path.Direction.CW);
        this.H0.op(this.F0, this.G0, Path.Op.INTERSECT);
        canvas.drawPath(this.F0, paint2);
        canvas.drawPath(this.G0, paint);
        canvas.drawPath(this.H0, this.E0);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        float max = Math.max(Math.max(this.t0, this.u0), 1.0f);
        if (mode != 1073741824) {
            size = (int) (this.s0 + (((this.q0 * 2.0f) + (this.r0 * 2.0f)) * max) + a(1.0f));
        }
        if (mode2 != 1073741824) {
            size2 = (int) ((Math.max(this.q0, this.r0) * 2.0f * max) + a(1.0f));
        }
        setMeasuredDimension(size, size2);
    }

    public DYLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DYLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = a(6.0f);
        this.p0 = a(V0);
        this.L0 = false;
        this.M0 = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DYLoadingView);
        this.q0 = obtainStyledAttributes.getDimension(7, this.o0);
        this.r0 = obtainStyledAttributes.getDimension(8, this.o0);
        this.s0 = obtainStyledAttributes.getDimension(3, this.p0);
        this.t0 = obtainStyledAttributes.getFloat(9, N0);
        this.u0 = obtainStyledAttributes.getFloat(4, O0);
        this.v0 = obtainStyledAttributes.getColor(0, P0);
        this.w0 = obtainStyledAttributes.getColor(1, Q0);
        this.x0 = obtainStyledAttributes.getColor(5, -16777216);
        this.y0 = obtainStyledAttributes.getInt(2, S0);
        this.z0 = obtainStyledAttributes.getInt(6, 80);
        this.A0 = obtainStyledAttributes.getFloat(11, U0);
        this.B0 = obtainStyledAttributes.getFloat(10, V0);
        obtainStyledAttributes.recycle();
        c();
        this.I0 = this.s0 + this.q0 + this.r0;
        e();
        d();
    }

    private float a(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public void a() {
        if (this.J0 == null) {
            d();
        }
        ValueAnimator valueAnimator = this.J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.J0.cancel();
        }
        post(new c());
    }

    public void b(float f, float f2) {
        this.A0 = f;
        this.B0 = f2;
        c();
        invalidate();
    }

    public void a(float f, float f2, float f3) {
        b();
        this.q0 = f;
        this.r0 = f2;
        this.s0 = f3;
        c();
        this.I0 = f3 + f + f2;
        requestLayout();
    }

    public void a(int i, int i2, int i3) {
        this.v0 = i;
        this.w0 = i2;
        this.x0 = i2;
        c();
        this.C0.setColor(i);
        this.D0.setColor(i2);
        this.E0.setColor(i3);
        invalidate();
    }

    public void a(int i, int i2) {
        this.y0 = i;
        this.z0 = i2;
        c();
        d();
    }

    public void a(float f, float f2) {
        b();
        this.u0 = f;
        this.t0 = f2;
        c();
        requestLayout();
    }
}
