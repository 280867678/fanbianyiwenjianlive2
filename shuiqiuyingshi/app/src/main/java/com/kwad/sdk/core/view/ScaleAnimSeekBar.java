package com.kwad.sdk.core.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class ScaleAnimSeekBar extends View {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private WeakReference<a> E;
    private boolean F;
    private boolean G;
    private ValueAnimator H;
    private ValueAnimator I;
    private ValueAnimator J;
    private float K;
    private float L;
    private float M;
    private float N;
    private int O;
    private boolean P;

    /* renamed from: a  reason: collision with root package name */
    private Paint f3509a;

    /* renamed from: b  reason: collision with root package name */
    private int f3510b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private GradientDrawable r;
    private GradientDrawable s;
    private GradientDrawable t;
    private Rect u;
    private Rect v;
    private Rect w;
    private Rect x;
    private Drawable y;
    private boolean z;

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void a(ScaleAnimSeekBar scaleAnimSeekBar);

        void a(ScaleAnimSeekBar scaleAnimSeekBar, boolean z);
    }

    public ScaleAnimSeekBar(Context context) {
        this(context, null);
    }

    public ScaleAnimSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScaleAnimSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = 100;
        this.j = false;
        this.y = null;
        this.z = false;
        this.A = false;
        this.B = false;
        this.C = true;
        this.F = true;
        this.G = false;
        this.K = 1.0f;
        this.L = 1.34f;
        this.M = 1.0f;
        this.N = 2.0f;
        a(context, attributeSet);
    }

    private float a(int i) {
        int i2 = this.k;
        int i3 = this.f;
        return ((i2 * (i - i3)) / (this.g - i3)) - (i2 / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f) {
        this.x.left = (int) (f - this.e);
        this.x.right = (int) (this.e + f);
        this.v.right = (int) f;
        invalidate();
    }

    private void a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.k = this.F ? (int) (i - ((this.O * 2) * (this.L - this.K))) : i - (this.O * 2);
        this.u.top = -this.i;
        Rect rect = this.u;
        rect.bottom = -rect.top;
        this.u.left = (this.j ? -i : -this.k) / 2;
        this.u.right = this.j ? i / 2 : this.k / 2;
        this.v.top = -this.i;
        Rect rect2 = this.v;
        rect2.bottom = -rect2.top;
        this.v.left = (this.j ? -i : -this.k) / 2;
        this.v.right = (-this.k) / 2;
        this.w.top = -this.i;
        this.w.bottom = -this.v.top;
        Rect rect3 = this.w;
        if (!this.j) {
            i = this.k;
        }
        rect3.left = (-i) / 2;
        this.w.right = (-this.k) / 2;
        this.x.top = -this.e;
        this.x.bottom = this.e;
        this.x.left = ((-this.k) / 2) - this.e;
        this.x.right = ((-this.k) / 2) + this.e;
        setThumbDrawable(this.y);
        setProgress(this.m);
        setSecondaryProgress(this.o);
    }

    private void a(int i, boolean z, boolean z2) {
        int i2 = this.f;
        if (i <= i2 || i >= (i2 = this.g)) {
            i = i2;
        }
        a(z, i);
        a onSeekBarChangedListener = getOnSeekBarChangedListener();
        if (onSeekBarChangedListener != null && this.n != this.m) {
            this.B = z2;
            onSeekBarChangedListener.a(this, z2);
            this.B = false;
        }
        this.n = this.m;
    }

    private void a(Context context) {
        this.F = true;
        this.O = com.kwad.sdk.b.kwai.a.a(context, 10.0f);
        this.e = com.kwad.sdk.b.kwai.a.a(context, 3.0f);
        this.l = com.kwad.sdk.b.kwai.a.a(context, 20.0f);
        this.y = null;
        this.G = false;
        this.i = com.kwad.sdk.b.kwai.a.a(context, 0.3f);
        this.h = com.kwad.sdk.b.kwai.a.a(context, 1.0f);
        this.f3510b = 654311423;
        this.c = -1;
        this.d = 1090519039;
        this.f = 0;
        this.g = 100;
        this.j = false;
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            a(context);
        }
        Paint paint = new Paint();
        this.f3509a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f3509a.setAntiAlias(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.r = gradientDrawable;
        gradientDrawable.setShape(0);
        this.r.setColor(this.f3510b);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.s = gradientDrawable2;
        gradientDrawable2.setShape(0);
        this.s.setColor(this.c);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.t = gradientDrawable3;
        gradientDrawable3.setShape(0);
        this.t.setColor(this.d);
        this.u = new Rect();
        this.v = new Rect();
        this.x = new Rect();
        this.w = new Rect();
        this.m = this.f;
    }

    private void a(Canvas canvas) {
        canvas.save();
        Drawable drawable = this.y;
        if (drawable != null) {
            drawable.setBounds(this.x);
            this.y.draw(canvas);
        } else {
            this.f3509a.setColor(this.c);
            canvas.drawCircle(this.x.centerX(), this.x.centerY(), (this.x.width() * this.K) / 2.0f, this.f3509a);
        }
        canvas.restore();
    }

    private void a(Canvas canvas, Rect rect, GradientDrawable gradientDrawable) {
        canvas.save();
        Rect rect2 = new Rect();
        rect2.top = (int) (rect.top * this.M);
        rect2.bottom = (int) (rect.bottom * this.M);
        rect2.left = rect.left;
        rect2.right = rect.right;
        gradientDrawable.setBounds(rect2);
        gradientDrawable.setCornerRadius(this.h * this.M);
        gradientDrawable.draw(canvas);
        canvas.restore();
    }

    private void a(boolean z, int i) {
        if (!z) {
            this.m = i;
            a(b(a(i)));
            return;
        }
        float b2 = b(a(this.m));
        float b3 = b(a(i));
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.J = valueAnimator2;
            valueAnimator2.setDuration(300L);
            this.J.setInterpolator(new Interpolator() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.1
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f - 1.0f;
                    return (f2 * f2 * f2) + 1.0f;
                }
            });
            this.J.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                    ScaleAnimSeekBar scaleAnimSeekBar = ScaleAnimSeekBar.this;
                    scaleAnimSeekBar.m = scaleAnimSeekBar.b((int) floatValue);
                    ScaleAnimSeekBar.this.a(floatValue);
                }
            });
        } else {
            valueAnimator.cancel();
        }
        this.J.setFloatValues(b2, b3);
        this.J.start();
    }

    private boolean a(float f, float f2) {
        return this.x.left < this.x.right && this.x.top < this.x.bottom && f >= (((float) this.x.left) * this.K) - ((float) this.l) && f <= (((float) this.x.right) * this.K) + ((float) this.l) && f2 >= (((float) this.x.top) * this.K) - ((float) this.l) && f2 <= (((float) this.x.bottom) * this.K) + ((float) this.l);
    }

    private float b(float f) {
        float f2 = this.k / 2;
        if (f > f2) {
            return f2;
        }
        float f3 = -f2;
        return f < f3 ? f3 : f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(int i) {
        int i2 = this.k;
        return i > i2 / 2 ? this.g : i < (-i2) / 2 ? this.f : Math.round(((i + (i2 / 2.0f)) * (this.g - this.f)) / i2) + this.f;
    }

    private void b(boolean z) {
        if (!this.F) {
            return;
        }
        boolean z2 = z;
        c(z2);
        d(z2);
    }

    private boolean b(float f, float f2) {
        return this.u.left < this.u.right && this.u.top < this.u.bottom && f >= (((float) this.u.left) * this.M) - ((float) this.l) && f <= (((float) this.u.right) * this.M) + ((float) this.l) && f2 >= (((float) this.u.top) * this.M) - ((float) this.l) && f2 <= (((float) this.u.bottom) * this.M) + ((float) this.l);
    }

    private void c(boolean z) {
        float f = this.K;
        float f2 = z ? this.L : 1.0f;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.H = valueAnimator2;
            valueAnimator2.setDuration(250L);
            this.H.setInterpolator(new LinearInterpolator());
            this.H.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    ScaleAnimSeekBar.this.K = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                    ScaleAnimSeekBar.this.requestLayout();
                }
            });
        } else {
            valueAnimator.cancel();
        }
        this.H.setFloatValues(f, f2);
        this.H.start();
    }

    private void d(boolean z) {
        float f = this.M;
        float f2 = z ? this.N : 1.0f;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.I = valueAnimator2;
            valueAnimator2.setDuration(250L);
            this.I.setInterpolator(new LinearInterpolator());
            this.I.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    ScaleAnimSeekBar.this.M = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                    ScaleAnimSeekBar.this.requestLayout();
                }
            });
        } else {
            valueAnimator.cancel();
        }
        this.I.setFloatValues(f, f2);
        this.I.start();
    }

    private a getOnSeekBarChangedListener() {
        WeakReference<a> weakReference = this.E;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void a(boolean z) {
        this.P = z;
        b(z);
    }

    public int getMaxProgress() {
        return this.g;
    }

    public int getProgress() {
        return this.m;
    }

    public int getProgressLength() {
        return this.k;
    }

    public int getProgressX() {
        return (int) (getX() + (this.e * this.L));
    }

    public int getSecondaryProgress() {
        return this.o;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(this.q / 2, this.p / 2);
        a(canvas, this.u, this.r);
        a(canvas, this.w, this.t);
        a(canvas, this.v, this.s);
        if (this.P) {
            a(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            size = getWidth();
        }
        this.q = size;
        if (mode2 == 1073741824) {
            this.p = size2;
        } else {
            this.p = getHeight();
        }
        a(this.q, this.p);
        setMeasuredDimension(this.q, this.p);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
        if (r3 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
        r3.requestDisallowInterceptTouchEvent(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
        if (r3 != null) goto L32;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX() - (this.q / 2);
        float y = motionEvent.getY() - (this.p / 2);
        ViewParent parent = getParent();
        a onSeekBarChangedListener = getOnSeekBarChangedListener();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.D = false;
                if (this.A || this.z) {
                    this.A = false;
                    this.z = false;
                    a(b((int) x), this.G, true);
                    if (onSeekBarChangedListener != null) {
                        onSeekBarChangedListener.a(this);
                    }
                }
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            } else if (action == 2 && (this.z || this.A)) {
                a(b((int) x), false, true);
            }
        } else if (!this.C) {
            return super.onTouchEvent(motionEvent);
        } else {
            if (a(x, y)) {
                b(true);
                this.z = true;
                this.D = true;
                if (onSeekBarChangedListener != null) {
                    onSeekBarChangedListener.a();
                }
            } else if (b(x, y)) {
                b(true);
                this.A = true;
                if (onSeekBarChangedListener != null) {
                    onSeekBarChangedListener.a();
                }
            }
        }
        return true;
    }

    public void setMaxProgress(int i) {
        this.g = i;
    }

    public void setMinProgress(int i) {
        this.f = i;
        if (this.m < i) {
            this.m = i;
        }
    }

    public void setOnSeekBarChangeListener(a aVar) {
        this.E = new WeakReference<>(aVar);
    }

    public void setProgress(int i) {
        a(i, false, false);
    }

    public void setProgressBackgroundColor(int i) {
        this.f3510b = i;
        this.r.setColor(i);
    }

    public void setProgressColor(int i) {
        this.c = i;
        this.s.setColor(i);
    }

    public void setSecondaryProgress(int i) {
        int i2 = this.f;
        if (i <= i2 || i >= (i2 = this.g)) {
            i = i2;
        }
        this.o = i;
        this.w.right = (int) b(a(i));
        invalidate();
    }

    public void setSecondaryProgressColor(int i) {
        this.d = i;
        this.t.setColor(i);
    }

    public void setThumbDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.y = drawable;
    }

    public void setThumbEnable(boolean z) {
        this.C = z;
    }

    public void setThumbScale(float f) {
        this.K = f;
    }

    public void setThumbTouchOffset(int i) {
        this.l = i;
        invalidate();
    }
}
