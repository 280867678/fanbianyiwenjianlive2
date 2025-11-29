package com.cxw.comment.ext.view;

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
import com.cxw.comment.R$styleable;

/* loaded from: classes3.dex */
public class DYLoadingView extends View {
    public float OooO;
    public final float OooO0Oo;
    public float OooO0o;
    public final float OooO0o0;
    public float OooO0oO;
    public float OooO0oo;
    public float OooOO0;
    public int OooOO0O;
    public int OooOO0o;
    public int OooOOO;
    public int OooOOO0;
    public int OooOOOO;
    public float OooOOOo;
    public Paint OooOOo;
    public float OooOOo0;
    public Paint OooOOoo;
    public float OooOo;
    public Path OooOo0;
    public Paint OooOo00;
    public Path OooOo0O;
    public Path OooOo0o;
    public float OooOoO;
    public ValueAnimator OooOoO0;
    public boolean OooOoOO;
    public boolean OooOoo0;

    /* loaded from: classes3.dex */
    public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
        public OooO00o() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DYLoadingView.this.OooOoO = valueAnimator.getAnimatedFraction();
            DYLoadingView.this.invalidate();
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            DYLoadingView.this.OooOoOO = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DYLoadingView dYLoadingView = DYLoadingView.this;
            if (!dYLoadingView.OooOoOO) {
                dYLoadingView.OooOoO0.start();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            DYLoadingView dYLoadingView = DYLoadingView.this;
            dYLoadingView.OooOoo0 = !dYLoadingView.OooOoo0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            DYLoadingView dYLoadingView = DYLoadingView.this;
            dYLoadingView.OooOoo0 = !dYLoadingView.OooOoo0;
        }
    }

    /* loaded from: classes3.dex */
    public class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DYLoadingView dYLoadingView = DYLoadingView.this;
            dYLoadingView.OooOoOO = false;
            dYLoadingView.OooOoo0 = false;
            dYLoadingView.OooOoO0.start();
        }
    }

    public DYLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void OooO0OO() {
        float f = this.OooO0o;
        if (f <= 0.0f) {
            f = this.OooO0Oo;
        }
        this.OooO0o = f;
        float f2 = this.OooO0oO;
        if (f2 <= 0.0f) {
            f2 = this.OooO0Oo;
        }
        this.OooO0oO = f2;
        float f3 = this.OooO0oo;
        if (f3 < 0.0f) {
            f3 = this.OooO0o0;
        }
        this.OooO0oo = f3;
        float f4 = this.OooO;
        if (f4 < 0.0f) {
            f4 = 0.7f;
        }
        this.OooO = f4;
        float f5 = this.OooOO0;
        if (f5 < 0.0f) {
            f5 = 1.3f;
        }
        this.OooOO0 = f5;
        int i = this.OooOOO;
        if (i <= 0) {
            i = 350;
        }
        this.OooOOO = i;
        int i2 = this.OooOOOO;
        if (i2 < 0) {
            i2 = 80;
        }
        this.OooOOOO = i2;
        float f6 = this.OooOOOo;
        if (f6 < 0.0f || f6 > 0.5f) {
            this.OooOOOo = 0.2f;
        }
        float f7 = this.OooOOo0;
        if (f7 < 0.5d || f7 > 1.0f) {
            this.OooOOo0 = 0.8f;
        }
    }

    public final float OooO0Oo(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public final void OooO0o() {
        this.OooOOo = new Paint(1);
        this.OooOOoo = new Paint(1);
        this.OooOo00 = new Paint(1);
        this.OooOOo.setColor(this.OooOO0O);
        this.OooOOoo.setColor(this.OooOO0o);
        this.OooOo00.setColor(this.OooOOO0);
        this.OooOo0 = new Path();
        this.OooOo0O = new Path();
        this.OooOo0o = new Path();
    }

    public final void OooO0o0() {
        this.OooOoO = 0.0f;
        OooO0oo();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.OooOoO0 = ofFloat;
        ofFloat.setDuration(this.OooOOO);
        int i = this.OooOOOO;
        if (i > 0) {
            this.OooOoO0.setStartDelay(i);
            this.OooOoO0.setInterpolator(new AccelerateDecelerateInterpolator());
        } else {
            this.OooOoO0.setRepeatCount(-1);
            this.OooOoO0.setRepeatMode(1);
            this.OooOoO0.setInterpolator(new LinearInterpolator());
        }
        this.OooOoO0.addUpdateListener(new OooO00o());
        this.OooOoO0.addListener(new OooO0O0());
    }

    public void OooO0oO() {
        if (this.OooOoO0 == null) {
            OooO0o0();
        }
        if (this.OooOoO0.isRunning()) {
            this.OooOoO0.cancel();
        }
        post(new OooO0OO());
    }

    public void OooO0oo() {
        ValueAnimator valueAnimator = this.OooOoO0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.OooOoO0 = null;
        }
    }

    public int getColor1() {
        return this.OooOO0O;
    }

    public int getColor2() {
        return this.OooOO0o;
    }

    public int getDuration() {
        return this.OooOOO;
    }

    public float getGap() {
        return this.OooO0oo;
    }

    public float getLtrScale() {
        return this.OooOO0;
    }

    public int getMixColor() {
        return this.OooOOO0;
    }

    public int getPauseDuration() {
        return this.OooOOOO;
    }

    public float getRadius1() {
        return this.OooO0o;
    }

    public float getRadius2() {
        return this.OooO0oO;
    }

    public float getRtlScale() {
        return this.OooO;
    }

    public float getScaleEndFraction() {
        return this.OooOOo0;
    }

    public float getScaleStartFraction() {
        return this.OooOOOo;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        OooO0oo();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint;
        Paint paint2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        super.onDraw(canvas);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (this.OooOoo0) {
            f2 = this.OooO0o;
            f = this.OooO0oO;
            paint2 = this.OooOOo;
            paint = this.OooOOoo;
        } else {
            f2 = this.OooO0oO;
            f = this.OooO0o;
            paint2 = this.OooOOoo;
            paint = this.OooOOo;
        }
        float f6 = this.OooOo;
        float measuredWidth = ((getMeasuredWidth() / 2.0f) - (f6 / 2.0f)) + (f6 * this.OooOoO);
        float f7 = this.OooOo;
        float measuredWidth2 = (getMeasuredWidth() / 2.0f) + (f7 / 2.0f);
        float f8 = this.OooOoO;
        float f9 = measuredWidth2 - (f7 * f8);
        float f10 = this.OooOOOo;
        if (f8 <= f10) {
            float f11 = (1.0f / f10) * f8;
            f4 = f2 * (((this.OooOO0 - 1.0f) * f11) + 1.0f);
            f5 = ((this.OooO - 1.0f) * f11) + 1.0f;
        } else {
            float f12 = this.OooOOo0;
            if (f8 >= f12) {
                float f13 = (f8 - 1.0f) / (f12 - 1.0f);
                f4 = f2 * (((this.OooOO0 - 1.0f) * f13) + 1.0f);
                f3 = f * (((this.OooO - 1.0f) * f13) + 1.0f);
                this.OooOo0.reset();
                this.OooOo0.addCircle(measuredWidth, measuredHeight, f4, Path.Direction.CW);
                this.OooOo0O.reset();
                this.OooOo0O.addCircle(f9, measuredHeight, f3, Path.Direction.CW);
                this.OooOo0o.op(this.OooOo0, this.OooOo0O, Path.Op.INTERSECT);
                canvas.drawPath(this.OooOo0, paint2);
                canvas.drawPath(this.OooOo0O, paint);
                canvas.drawPath(this.OooOo0o, this.OooOo00);
            }
            f4 = f2 * this.OooOO0;
            f5 = this.OooO;
        }
        f3 = f * f5;
        this.OooOo0.reset();
        this.OooOo0.addCircle(measuredWidth, measuredHeight, f4, Path.Direction.CW);
        this.OooOo0O.reset();
        this.OooOo0O.addCircle(f9, measuredHeight, f3, Path.Direction.CW);
        this.OooOo0o.op(this.OooOo0, this.OooOo0O, Path.Op.INTERSECT);
        canvas.drawPath(this.OooOo0, paint2);
        canvas.drawPath(this.OooOo0O, paint);
        canvas.drawPath(this.OooOo0o, this.OooOo00);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        float max = Math.max(Math.max(this.OooO, this.OooOO0), 1.0f);
        if (mode != 1073741824) {
            size = (int) (this.OooO0oo + (((this.OooO0o * 2.0f) + (this.OooO0oO * 2.0f)) * max) + OooO0Oo(1.0f));
        }
        if (mode2 != 1073741824) {
            size2 = (int) ((Math.max(this.OooO0o, this.OooO0oO) * 2.0f * max) + OooO0Oo(1.0f));
        }
        setMeasuredDimension(size, size2);
    }

    public DYLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooO0Oo = OooO0Oo(6.0f);
        this.OooO0o0 = OooO0Oo(0.8f);
        this.OooOoOO = false;
        this.OooOoo0 = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DYLoadingView);
        this.OooO0o = obtainStyledAttributes.getDimension(R$styleable.DYLoadingView_radius1, this.OooO0Oo);
        this.OooO0oO = obtainStyledAttributes.getDimension(R$styleable.DYLoadingView_radius2, this.OooO0Oo);
        this.OooO0oo = obtainStyledAttributes.getDimension(R$styleable.DYLoadingView_gap, this.OooO0o0);
        this.OooO = obtainStyledAttributes.getFloat(R$styleable.DYLoadingView_rtlScale, 0.7f);
        this.OooOO0 = obtainStyledAttributes.getFloat(R$styleable.DYLoadingView_ltrScale, 1.3f);
        this.OooOO0O = obtainStyledAttributes.getColor(R$styleable.DYLoadingView_color1, -49088);
        this.OooOO0o = obtainStyledAttributes.getColor(R$styleable.DYLoadingView_color2, -16716050);
        this.OooOOO0 = obtainStyledAttributes.getColor(R$styleable.DYLoadingView_mixColor, -16777216);
        this.OooOOO = obtainStyledAttributes.getInt(R$styleable.DYLoadingView_duration, 350);
        this.OooOOOO = obtainStyledAttributes.getInt(R$styleable.DYLoadingView_pauseDuration, 80);
        this.OooOOOo = obtainStyledAttributes.getFloat(R$styleable.DYLoadingView_scaleStartFraction, 0.2f);
        this.OooOOo0 = obtainStyledAttributes.getFloat(R$styleable.DYLoadingView_scaleEndFraction, 0.8f);
        obtainStyledAttributes.recycle();
        OooO0OO();
        this.OooOo = this.OooO0oo + this.OooO0o + this.OooO0oO;
        OooO0o();
        OooO0o0();
    }
}
