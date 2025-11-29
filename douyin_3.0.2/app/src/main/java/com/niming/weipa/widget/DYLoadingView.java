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
import com.niming.weipa.C4800R;

/* loaded from: classes2.dex */
public class DYLoadingView extends View {

    /* renamed from: e */
    private static final float f29275e = 0.7f;

    /* renamed from: f */
    private static final float f29276f = 1.3f;

    /* renamed from: g */
    private static final int f29277g = -49088;

    /* renamed from: h */
    private static final int f29278h = -16716050;

    /* renamed from: i */
    private static final int f29279i = -16777216;

    /* renamed from: j */
    private static final int f29280j = 350;

    /* renamed from: k */
    private static final int f29281k = 80;

    /* renamed from: l */
    private static final float f29282l = 0.2f;

    /* renamed from: m */
    private static final float f29283m = 0.8f;

    /* renamed from: A */
    private Paint f29284A;

    /* renamed from: B */
    private Paint f29285B;

    /* renamed from: C */
    private Path f29286C;

    /* renamed from: D */
    private Path f29287D;

    /* renamed from: E */
    private Path f29288E;

    /* renamed from: F */
    private float f29289F;

    /* renamed from: G */
    private ValueAnimator f29290G;

    /* renamed from: H */
    private float f29291H;

    /* renamed from: a */
    boolean f29292a;

    /* renamed from: b */
    boolean f29293b;

    /* renamed from: c */
    private final float f29294c;

    /* renamed from: d */
    private final float f29295d;

    /* renamed from: n */
    private float f29296n;

    /* renamed from: o */
    private float f29297o;

    /* renamed from: p */
    private float f29298p;

    /* renamed from: q */
    private float f29299q;

    /* renamed from: r */
    private float f29300r;

    /* renamed from: s */
    private int f29301s;

    /* renamed from: t */
    private int f29302t;

    /* renamed from: u */
    private int f29303u;

    /* renamed from: v */
    private int f29304v;

    /* renamed from: w */
    private int f29305w;

    /* renamed from: x */
    private float f29306x;

    /* renamed from: y */
    private float f29307y;

    /* renamed from: z */
    private Paint f29308z;

    public DYLoadingView(Context context) {
        this(context, null);
    }

    public DYLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DYLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29294c = m6286a(6.0f);
        this.f29295d = m6286a(f29283m);
        this.f29292a = false;
        this.f29293b = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.DYLoadingView);
        this.f29296n = obtainStyledAttributes.getDimension(7, this.f29294c);
        this.f29297o = obtainStyledAttributes.getDimension(8, this.f29294c);
        this.f29298p = obtainStyledAttributes.getDimension(3, this.f29295d);
        this.f29299q = obtainStyledAttributes.getFloat(9, 0.7f);
        this.f29300r = obtainStyledAttributes.getFloat(4, f29276f);
        this.f29301s = obtainStyledAttributes.getColor(0, f29277g);
        this.f29302t = obtainStyledAttributes.getColor(1, f29278h);
        this.f29303u = obtainStyledAttributes.getColor(5, -16777216);
        this.f29304v = obtainStyledAttributes.getInt(2, f29280j);
        this.f29305w = obtainStyledAttributes.getInt(6, 80);
        this.f29306x = obtainStyledAttributes.getFloat(11, f29282l);
        this.f29307y = obtainStyledAttributes.getFloat(10, f29283m);
        obtainStyledAttributes.recycle();
        m6277c();
        this.f29289F = this.f29298p + this.f29296n + this.f29297o;
        m6276d();
        m6275e();
    }

    /* renamed from: c */
    private void m6277c() {
        float f = this.f29296n;
        if (f <= 0.0f) {
            f = this.f29294c;
        }
        this.f29296n = f;
        float f2 = this.f29297o;
        if (f2 <= 0.0f) {
            f2 = this.f29294c;
        }
        this.f29297o = f2;
        float f3 = this.f29298p;
        if (f3 < 0.0f) {
            f3 = this.f29295d;
        }
        this.f29298p = f3;
        float f4 = this.f29299q;
        if (f4 < 0.0f) {
            f4 = 0.7f;
        }
        this.f29299q = f4;
        float f5 = this.f29300r;
        if (f5 < 0.0f) {
            f5 = f29276f;
        }
        this.f29300r = f5;
        int i = this.f29304v;
        if (i <= 0) {
            i = f29280j;
        }
        this.f29304v = i;
        int i2 = this.f29305w;
        if (i2 < 0) {
            i2 = 80;
        }
        this.f29305w = i2;
        float f6 = this.f29306x;
        if (f6 < 0.0f || f6 > 0.5f) {
            this.f29306x = f29282l;
        }
        float f7 = this.f29307y;
        if (f7 < 0.5d || f7 > 1.0f) {
            this.f29307y = f29283m;
        }
    }

    /* renamed from: d */
    private void m6276d() {
        this.f29308z = new Paint(1);
        this.f29284A = new Paint(1);
        this.f29285B = new Paint(1);
        this.f29308z.setColor(this.f29301s);
        this.f29284A.setColor(this.f29302t);
        this.f29285B.setColor(this.f29303u);
        this.f29286C = new Path();
        this.f29287D = new Path();
        this.f29288E = new Path();
    }

    /* renamed from: e */
    private void m6275e() {
        this.f29291H = 0.0f;
        m6287a();
        this.f29290G = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f29290G.setDuration(this.f29304v);
        int i = this.f29305w;
        if (i > 0) {
            this.f29290G.setStartDelay(i);
            this.f29290G.setInterpolator(new AccelerateDecelerateInterpolator());
        } else {
            this.f29290G.setRepeatCount(-1);
            this.f29290G.setRepeatMode(1);
            this.f29290G.setInterpolator(new LinearInterpolator());
        }
        this.f29290G.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.niming.weipa.widget.DYLoadingView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DYLoadingView.this.f29291H = valueAnimator.getAnimatedFraction();
                DYLoadingView.this.invalidate();
            }
        });
        this.f29290G.addListener(new AnimatorListenerAdapter() { // from class: com.niming.weipa.widget.DYLoadingView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DYLoadingView dYLoadingView = DYLoadingView.this;
                dYLoadingView.f29293b = !dYLoadingView.f29293b;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                DYLoadingView dYLoadingView = DYLoadingView.this;
                dYLoadingView.f29293b = !dYLoadingView.f29293b;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                DYLoadingView.this.f29292a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!DYLoadingView.this.f29292a && DYLoadingView.this.f29290G != null) {
                    DYLoadingView.this.f29290G.start();
                }
            }
        });
        m6279b();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        float max = Math.max(Math.max(this.f29299q, this.f29300r), 1.0f);
        if (mode != 1073741824) {
            size = (int) (this.f29298p + (((this.f29296n * 2.0f) + (this.f29297o * 2.0f)) * max) + m6286a(1.0f));
        }
        if (mode2 != 1073741824) {
            size2 = (int) ((Math.max(this.f29296n, this.f29297o) * 2.0f * max) + m6286a(1.0f));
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
        if (this.f29293b) {
            f2 = this.f29296n;
            f = this.f29297o;
            paint2 = this.f29308z;
            paint = this.f29284A;
        } else {
            f2 = this.f29297o;
            f = this.f29296n;
            paint2 = this.f29284A;
            paint = this.f29308z;
        }
        float f5 = this.f29289F;
        float measuredWidth = ((getMeasuredWidth() / 2.0f) - (f5 / 2.0f)) + (f5 * this.f29291H);
        float f6 = this.f29289F;
        float measuredWidth2 = (getMeasuredWidth() / 2.0f) + (f6 / 2.0f);
        float f7 = this.f29291H;
        float f8 = measuredWidth2 - (f6 * f7);
        float f9 = this.f29306x;
        if (f7 <= f9) {
            float f10 = (1.0f / f9) * f7;
            f4 = f2 * (((this.f29300r - 1.0f) * f10) + 1.0f);
            f3 = f * (((this.f29299q - 1.0f) * f10) + 1.0f);
        } else {
            float f11 = this.f29307y;
            if (f7 >= f11) {
                float f12 = (f7 - 1.0f) / (f11 - 1.0f);
                f4 = f2 * (((this.f29300r - 1.0f) * f12) + 1.0f);
                f3 = f * (((this.f29299q - 1.0f) * f12) + 1.0f);
            } else {
                f4 = f2 * this.f29300r;
                f3 = f * this.f29299q;
            }
        }
        this.f29286C.reset();
        this.f29286C.addCircle(measuredWidth, measuredHeight, f4, Path.Direction.CW);
        this.f29287D.reset();
        this.f29287D.addCircle(f8, measuredHeight, f3, Path.Direction.CW);
        this.f29288E.op(this.f29286C, this.f29287D, Path.Op.INTERSECT);
        canvas.drawPath(this.f29286C, paint2);
        canvas.drawPath(this.f29287D, paint);
        canvas.drawPath(this.f29288E, this.f29285B);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        m6287a();
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    private float m6286a(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public void m6287a() {
        ValueAnimator valueAnimator = this.f29290G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f29290G = null;
        }
    }

    /* renamed from: b */
    public void m6279b() {
        if (this.f29290G == null) {
            m6275e();
        }
        ValueAnimator valueAnimator = this.f29290G;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f29290G.cancel();
        }
        post(new Runnable() { // from class: com.niming.weipa.widget.DYLoadingView.3
            @Override // java.lang.Runnable
            public void run() {
                DYLoadingView dYLoadingView = DYLoadingView.this;
                dYLoadingView.f29292a = false;
                dYLoadingView.f29293b = false;
                if (dYLoadingView.f29290G != null) {
                    DYLoadingView.this.f29290G.start();
                }
            }
        });
    }

    /* renamed from: a */
    public void m6284a(float f, float f2, float f3) {
        m6287a();
        this.f29296n = f;
        this.f29297o = f2;
        this.f29298p = f3;
        m6277c();
        this.f29289F = f3 + f + f2;
        requestLayout();
    }

    /* renamed from: a */
    public void m6282a(int i, int i2, int i3) {
        this.f29301s = i;
        this.f29302t = i2;
        this.f29303u = i2;
        m6277c();
        this.f29308z.setColor(i);
        this.f29284A.setColor(i2);
        this.f29285B.setColor(i3);
        invalidate();
    }

    /* renamed from: a */
    public void m6283a(int i, int i2) {
        this.f29304v = i;
        this.f29305w = i2;
        m6277c();
        m6275e();
    }

    /* renamed from: a */
    public void m6285a(float f, float f2) {
        m6287a();
        this.f29300r = f;
        this.f29299q = f2;
        m6277c();
        requestLayout();
    }

    /* renamed from: b */
    public void m6278b(float f, float f2) {
        this.f29306x = f;
        this.f29307y = f2;
        m6277c();
        invalidate();
    }

    public float getRadius1() {
        return this.f29296n;
    }

    public float getRadius2() {
        return this.f29297o;
    }

    public float getGap() {
        return this.f29298p;
    }

    public float getRtlScale() {
        return this.f29299q;
    }

    public float getLtrScale() {
        return this.f29300r;
    }

    public int getColor1() {
        return this.f29301s;
    }

    public int getColor2() {
        return this.f29302t;
    }

    public int getMixColor() {
        return this.f29303u;
    }

    public int getDuration() {
        return this.f29304v;
    }

    public int getPauseDuration() {
        return this.f29305w;
    }

    public float getScaleStartFraction() {
        return this.f29306x;
    }

    public float getScaleEndFraction() {
        return this.f29307y;
    }
}
