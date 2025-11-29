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
import com.niming.weipa.C5205R;

/* loaded from: classes2.dex */
public class DYLoadingView extends View {

    /* renamed from: e */
    private static final float f32792e = 0.7f;

    /* renamed from: f */
    private static final float f32793f = 1.3f;

    /* renamed from: g */
    private static final int f32794g = -49088;

    /* renamed from: h */
    private static final int f32795h = -16716050;

    /* renamed from: i */
    private static final int f32796i = -16777216;

    /* renamed from: j */
    private static final int f32797j = 350;

    /* renamed from: k */
    private static final int f32798k = 80;

    /* renamed from: l */
    private static final float f32799l = 0.2f;

    /* renamed from: m */
    private static final float f32800m = 0.8f;

    /* renamed from: A */
    private Paint f32801A;

    /* renamed from: B */
    private Paint f32802B;

    /* renamed from: C */
    private Path f32803C;

    /* renamed from: D */
    private Path f32804D;

    /* renamed from: E */
    private Path f32805E;

    /* renamed from: F */
    private float f32806F;

    /* renamed from: G */
    private ValueAnimator f32807G;

    /* renamed from: H */
    private float f32808H;

    /* renamed from: a */
    boolean f32809a;

    /* renamed from: b */
    boolean f32810b;

    /* renamed from: c */
    private final float f32811c;

    /* renamed from: d */
    private final float f32812d;

    /* renamed from: n */
    private float f32813n;

    /* renamed from: o */
    private float f32814o;

    /* renamed from: p */
    private float f32815p;

    /* renamed from: q */
    private float f32816q;

    /* renamed from: r */
    private float f32817r;

    /* renamed from: s */
    private int f32818s;

    /* renamed from: t */
    private int f32819t;

    /* renamed from: u */
    private int f32820u;

    /* renamed from: v */
    private int f32821v;

    /* renamed from: w */
    private int f32822w;

    /* renamed from: x */
    private float f32823x;

    /* renamed from: y */
    private float f32824y;

    /* renamed from: z */
    private Paint f32825z;

    public DYLoadingView(Context context) {
        this(context, null);
    }

    public DYLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DYLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32811c = m6335a(6.0f);
        this.f32812d = m6335a(f32800m);
        this.f32809a = false;
        this.f32810b = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.DYLoadingView);
        this.f32813n = obtainStyledAttributes.getDimension(7, this.f32811c);
        this.f32814o = obtainStyledAttributes.getDimension(8, this.f32811c);
        this.f32815p = obtainStyledAttributes.getDimension(3, this.f32812d);
        this.f32816q = obtainStyledAttributes.getFloat(9, 0.7f);
        this.f32817r = obtainStyledAttributes.getFloat(4, f32793f);
        this.f32818s = obtainStyledAttributes.getColor(0, f32794g);
        this.f32819t = obtainStyledAttributes.getColor(1, f32795h);
        this.f32820u = obtainStyledAttributes.getColor(5, -16777216);
        this.f32821v = obtainStyledAttributes.getInt(2, f32797j);
        this.f32822w = obtainStyledAttributes.getInt(6, 80);
        this.f32823x = obtainStyledAttributes.getFloat(11, f32799l);
        this.f32824y = obtainStyledAttributes.getFloat(10, f32800m);
        obtainStyledAttributes.recycle();
        m6326c();
        this.f32806F = this.f32815p + this.f32813n + this.f32814o;
        m6325d();
        m6324e();
    }

    /* renamed from: c */
    private void m6326c() {
        float f = this.f32813n;
        if (f <= 0.0f) {
            f = this.f32811c;
        }
        this.f32813n = f;
        float f2 = this.f32814o;
        if (f2 <= 0.0f) {
            f2 = this.f32811c;
        }
        this.f32814o = f2;
        float f3 = this.f32815p;
        if (f3 < 0.0f) {
            f3 = this.f32812d;
        }
        this.f32815p = f3;
        float f4 = this.f32816q;
        if (f4 < 0.0f) {
            f4 = 0.7f;
        }
        this.f32816q = f4;
        float f5 = this.f32817r;
        if (f5 < 0.0f) {
            f5 = f32793f;
        }
        this.f32817r = f5;
        int i = this.f32821v;
        if (i <= 0) {
            i = f32797j;
        }
        this.f32821v = i;
        int i2 = this.f32822w;
        if (i2 < 0) {
            i2 = 80;
        }
        this.f32822w = i2;
        float f6 = this.f32823x;
        if (f6 < 0.0f || f6 > 0.5f) {
            this.f32823x = f32799l;
        }
        float f7 = this.f32824y;
        if (f7 < 0.5d || f7 > 1.0f) {
            this.f32824y = f32800m;
        }
    }

    /* renamed from: d */
    private void m6325d() {
        this.f32825z = new Paint(1);
        this.f32801A = new Paint(1);
        this.f32802B = new Paint(1);
        this.f32825z.setColor(this.f32818s);
        this.f32801A.setColor(this.f32819t);
        this.f32802B.setColor(this.f32820u);
        this.f32803C = new Path();
        this.f32804D = new Path();
        this.f32805E = new Path();
    }

    /* renamed from: e */
    private void m6324e() {
        this.f32808H = 0.0f;
        m6336a();
        this.f32807G = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f32807G.setDuration(this.f32821v);
        int i = this.f32822w;
        if (i > 0) {
            this.f32807G.setStartDelay(i);
            this.f32807G.setInterpolator(new AccelerateDecelerateInterpolator());
        } else {
            this.f32807G.setRepeatCount(-1);
            this.f32807G.setRepeatMode(1);
            this.f32807G.setInterpolator(new LinearInterpolator());
        }
        this.f32807G.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.niming.weipa.widget.DYLoadingView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DYLoadingView.this.f32808H = valueAnimator.getAnimatedFraction();
                DYLoadingView.this.invalidate();
            }
        });
        this.f32807G.addListener(new AnimatorListenerAdapter() { // from class: com.niming.weipa.widget.DYLoadingView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DYLoadingView dYLoadingView = DYLoadingView.this;
                dYLoadingView.f32810b = !dYLoadingView.f32810b;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                DYLoadingView dYLoadingView = DYLoadingView.this;
                dYLoadingView.f32810b = !dYLoadingView.f32810b;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                DYLoadingView.this.f32809a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!DYLoadingView.this.f32809a && DYLoadingView.this.f32807G != null) {
                    DYLoadingView.this.f32807G.start();
                }
            }
        });
        m6328b();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        float max = Math.max(Math.max(this.f32816q, this.f32817r), 1.0f);
        if (mode != 1073741824) {
            size = (int) (this.f32815p + (((this.f32813n * 2.0f) + (this.f32814o * 2.0f)) * max) + m6335a(1.0f));
        }
        if (mode2 != 1073741824) {
            size2 = (int) ((Math.max(this.f32813n, this.f32814o) * 2.0f * max) + m6335a(1.0f));
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        Paint paint2;
        float f;
        float f2;
        float f3;
        float f4;
        super.onDraw(canvas);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        if (this.f32810b) {
            f2 = this.f32813n;
            f = this.f32814o;
            paint2 = this.f32825z;
            paint = this.f32801A;
        } else {
            f2 = this.f32814o;
            f = this.f32813n;
            paint2 = this.f32801A;
            paint = this.f32825z;
        }
        float f5 = this.f32806F;
        float measuredWidth = ((getMeasuredWidth() / 2.0f) - (f5 / 2.0f)) + (f5 * this.f32808H);
        float f6 = this.f32806F;
        float measuredWidth2 = (getMeasuredWidth() / 2.0f) + (f6 / 2.0f);
        float f7 = this.f32808H;
        float f8 = measuredWidth2 - (f6 * f7);
        float f9 = this.f32823x;
        if (f7 <= f9) {
            float f10 = (1.0f / f9) * f7;
            f4 = f2 * (((this.f32817r - 1.0f) * f10) + 1.0f);
            f3 = f * (((this.f32816q - 1.0f) * f10) + 1.0f);
        } else {
            float f11 = this.f32824y;
            if (f7 >= f11) {
                float f12 = (f7 - 1.0f) / (f11 - 1.0f);
                f4 = f2 * (((this.f32817r - 1.0f) * f12) + 1.0f);
                f3 = f * (((this.f32816q - 1.0f) * f12) + 1.0f);
            } else {
                f4 = f2 * this.f32817r;
                f3 = f * this.f32816q;
            }
        }
        this.f32803C.reset();
        this.f32803C.addCircle(measuredWidth, measuredHeight, f4, Path.Direction.CW);
        this.f32804D.reset();
        this.f32804D.addCircle(f8, measuredHeight, f3, Path.Direction.CW);
        this.f32805E.op(this.f32803C, this.f32804D, Path.Op.INTERSECT);
        canvas.drawPath(this.f32803C, paint2);
        canvas.drawPath(this.f32804D, paint);
        canvas.drawPath(this.f32805E, this.f32802B);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        m6336a();
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    private float m6335a(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public void m6336a() {
        ValueAnimator valueAnimator = this.f32807G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f32807G = null;
        }
    }

    /* renamed from: b */
    public void m6328b() {
        if (this.f32807G == null) {
            m6324e();
        }
        ValueAnimator valueAnimator = this.f32807G;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f32807G.cancel();
        }
        post(new Runnable() { // from class: com.niming.weipa.widget.DYLoadingView.3
            @Override // java.lang.Runnable
            public void run() {
                DYLoadingView dYLoadingView = DYLoadingView.this;
                dYLoadingView.f32809a = false;
                dYLoadingView.f32810b = false;
                if (dYLoadingView.f32807G != null) {
                    DYLoadingView.this.f32807G.start();
                }
            }
        });
    }

    /* renamed from: a */
    public void m6333a(float f, float f2, float f3) {
        m6336a();
        this.f32813n = f;
        this.f32814o = f2;
        this.f32815p = f3;
        m6326c();
        this.f32806F = f3 + f + f2;
        requestLayout();
    }

    /* renamed from: a */
    public void m6331a(int i, int i2, int i3) {
        this.f32818s = i;
        this.f32819t = i2;
        this.f32820u = i2;
        m6326c();
        this.f32825z.setColor(i);
        this.f32801A.setColor(i2);
        this.f32802B.setColor(i3);
        invalidate();
    }

    /* renamed from: a */
    public void m6332a(int i, int i2) {
        this.f32821v = i;
        this.f32822w = i2;
        m6326c();
        m6324e();
    }

    /* renamed from: a */
    public void m6334a(float f, float f2) {
        m6336a();
        this.f32817r = f;
        this.f32816q = f2;
        m6326c();
        requestLayout();
    }

    /* renamed from: b */
    public void m6327b(float f, float f2) {
        this.f32823x = f;
        this.f32824y = f2;
        m6326c();
        invalidate();
    }

    public float getRadius1() {
        return this.f32813n;
    }

    public float getRadius2() {
        return this.f32814o;
    }

    public float getGap() {
        return this.f32815p;
    }

    public float getRtlScale() {
        return this.f32816q;
    }

    public float getLtrScale() {
        return this.f32817r;
    }

    public int getColor1() {
        return this.f32818s;
    }

    public int getColor2() {
        return this.f32819t;
    }

    public int getMixColor() {
        return this.f32820u;
    }

    public int getDuration() {
        return this.f32821v;
    }

    public int getPauseDuration() {
        return this.f32822w;
    }

    public float getScaleStartFraction() {
        return this.f32823x;
    }

    public float getScaleEndFraction() {
        return this.f32824y;
    }
}
