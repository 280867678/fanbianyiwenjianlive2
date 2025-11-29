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
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.scwang.smartrefresh.layout.C11503R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p316a.AbstractC11533g;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;

/* loaded from: classes4.dex */
public class BezierRadarHeader extends InternalAbstract implements AbstractC11533g {

    /* renamed from: A */
    protected static final byte f39553A = 4;

    /* renamed from: w */
    protected static final byte f39554w = 0;

    /* renamed from: x */
    protected static final byte f39555x = 1;

    /* renamed from: y */
    protected static final byte f39556y = 2;

    /* renamed from: z */
    protected static final byte f39557z = 3;

    /* renamed from: a */
    protected int f39558a;

    /* renamed from: b */
    protected int f39559b;

    /* renamed from: c */
    protected boolean f39560c;

    /* renamed from: d */
    protected boolean f39561d;

    /* renamed from: e */
    protected boolean f39562e;

    /* renamed from: f */
    protected boolean f39563f;

    /* renamed from: g */
    protected Path f39564g;

    /* renamed from: h */
    protected Paint f39565h;

    /* renamed from: i */
    protected int f39566i;

    /* renamed from: j */
    protected int f39567j;

    /* renamed from: k */
    protected int f39568k;

    /* renamed from: l */
    protected int f39569l;

    /* renamed from: m */
    protected float f39570m;

    /* renamed from: n */
    protected float f39571n;

    /* renamed from: o */
    protected float f39572o;

    /* renamed from: p */
    protected float f39573p;

    /* renamed from: q */
    protected int f39574q;

    /* renamed from: r */
    protected float f39575r;

    /* renamed from: s */
    protected float f39576s;

    /* renamed from: t */
    protected float f39577t;

    /* renamed from: u */
    protected Animator f39578u;

    /* renamed from: v */
    protected RectF f39579v;

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f39563f = false;
        this.f39568k = -1;
        this.f39569l = 0;
        this.f39574q = 0;
        this.f39575r = 0.0f;
        this.f39576s = 0.0f;
        this.f39577t = 0.0f;
        this.f39579v = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f39635C = C11549b.f39520c;
        this.f39564g = new Path();
        this.f39565h = new Paint();
        this.f39565h.setAntiAlias(true);
        this.f39572o = animationInterpolatorC11547b.m33316a(7.0f);
        this.f39575r = animationInterpolatorC11547b.m33316a(20.0f);
        this.f39576s = animationInterpolatorC11547b.m33316a(7.0f);
        this.f39565h.setStrokeWidth(animationInterpolatorC11547b.m33316a(3.0f));
        setMinimumHeight(animationInterpolatorC11547b.m33316a(100.0f));
        if (isInEditMode()) {
            this.f39566i = 1000;
            this.f39577t = 1.0f;
            this.f39574q = 270;
        } else {
            this.f39577t = 0.0f;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11503R.styleable.BezierRadarHeader);
        this.f39563f = obtainStyledAttributes.getBoolean(C11503R.styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.f39563f);
        m33295b(obtainStyledAttributes.getColor(C11503R.styleable.BezierRadarHeader_srlAccentColor, -1));
        m33298a(obtainStyledAttributes.getColor(C11503R.styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.f39561d = obtainStyledAttributes.hasValue(C11503R.styleable.BezierRadarHeader_srlAccentColor);
        this.f39560c = obtainStyledAttributes.hasValue(C11503R.styleable.BezierRadarHeader_srlPrimaryColor);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f39578u;
        if (animator != null) {
            animator.removeAllListeners();
            this.f39578u.end();
            this.f39578u = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = isInEditMode() ? getHeight() : this.f39569l;
        m33297a(canvas, width);
        m33296a(canvas, width, height);
        m33294b(canvas, width, height);
        m33291c(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    /* renamed from: a */
    protected void m33297a(Canvas canvas, int i) {
        int i2;
        this.f39564g.reset();
        this.f39564g.lineTo(0.0f, this.f39566i);
        Path path = this.f39564g;
        int i3 = this.f39568k;
        float f = i3 >= 0 ? i3 : i / 2.0f;
        float f2 = i;
        path.quadTo(f, this.f39567j + i2, f2, this.f39566i);
        this.f39564g.lineTo(f2, 0.0f);
        this.f39565h.setColor(this.f39559b);
        canvas.drawPath(this.f39564g, this.f39565h);
    }

    /* renamed from: a */
    protected void m33296a(Canvas canvas, int i, int i2) {
        float f = 0.0f;
        if (this.f39570m > 0.0f) {
            this.f39565h.setColor(this.f39558a);
            float a = animationInterpolatorC11547b.m33315a(i2);
            float f2 = i;
            float f3 = 7.0f;
            float f4 = (f2 * 1.0f) / 7.0f;
            float f5 = this.f39571n;
            float f6 = (f4 * f5) - (f5 > 1.0f ? ((f5 - 1.0f) * f4) / f5 : 0.0f);
            float f7 = i2;
            float f8 = this.f39571n;
            if (f8 > 1.0f) {
                f = (((f8 - 1.0f) * f7) / 2.0f) / f8;
            }
            float f9 = f7 - f;
            int i3 = 0;
            while (i3 < 7) {
                float f10 = (i3 + 1.0f) - 4.0f;
                Paint paint = this.f39565h;
                double abs = this.f39570m * (1.0f - ((Math.abs(f10) / f3) * 2.0f)) * 255.0f;
                double d = a;
                Double.isNaN(d);
                Double.isNaN(abs);
                paint.setAlpha((int) (abs * (1.0d - (1.0d / Math.pow((d / 800.0d) + 1.0d, 15.0d)))));
                float f11 = this.f39572o * (1.0f - (1.0f / ((a / 10.0f) + 1.0f)));
                canvas.drawCircle(((f2 / 2.0f) - (f11 / 2.0f)) + (f6 * f10), f9 / 2.0f, f11, this.f39565h);
                i3++;
                f3 = 7.0f;
            }
            this.f39565h.setAlpha(255);
        }
    }

    /* renamed from: b */
    protected void m33294b(Canvas canvas, int i, int i2) {
        if (this.f39578u != null || isInEditMode()) {
            float f = this.f39575r;
            float f2 = this.f39577t;
            float f3 = f * f2;
            float f4 = this.f39576s * f2;
            this.f39565h.setColor(this.f39558a);
            this.f39565h.setStyle(Paint.Style.FILL);
            float f5 = i / 2.0f;
            float f6 = i2 / 2.0f;
            canvas.drawCircle(f5, f6, f3, this.f39565h);
            this.f39565h.setStyle(Paint.Style.STROKE);
            float f7 = f4 + f3;
            canvas.drawCircle(f5, f6, f7, this.f39565h);
            this.f39565h.setColor((this.f39559b & 16777215) | 1426063360);
            this.f39565h.setStyle(Paint.Style.FILL);
            this.f39579v.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.f39579v, 270.0f, this.f39574q, true, this.f39565h);
            this.f39565h.setStyle(Paint.Style.STROKE);
            this.f39579v.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.f39579v, 270.0f, this.f39574q, false, this.f39565h);
            this.f39565h.setStyle(Paint.Style.FILL);
        }
    }

    /* renamed from: c */
    protected void m33291c(Canvas canvas, int i, int i2) {
        if (this.f39573p > 0.0f) {
            this.f39565h.setColor(this.f39558a);
            canvas.drawCircle(i / 2.0f, i2 / 2.0f, this.f39573p, this.f39565h);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33250a(boolean z, float f, int i, int i2, int i3) {
        this.f39569l = i;
        if (z || this.f39562e) {
            this.f39562e = true;
            this.f39566i = Math.min(i2, i);
            this.f39567j = (int) (Math.max(0, i - i2) * 1.9f);
            this.f39571n = f;
            invalidate();
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33247a(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
        this.f39566i = i - 1;
        this.f39562e = false;
        animationInterpolatorC11547b bVar = new animationInterpolatorC11547b(animationInterpolatorC11547b.f39496b);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(bVar);
        ofFloat.addUpdateListener(new C11552a((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(bVar);
        ofFloat2.addUpdateListener(new C11552a((byte) 0));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new C11552a((byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i3 = this.f39567j;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        ofInt2.addUpdateListener(new C11552a((byte) 1));
        ofInt2.setInterpolator(new animationInterpolatorC11547b(animationInterpolatorC11547b.f39496b));
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.f39578u = animatorSet;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public int mo33246a(@AbstractC0208af AbstractC11536j jVar, boolean z) {
        Animator animator = this.f39578u;
        if (animator != null) {
            animator.removeAllListeners();
            this.f39578u.end();
            this.f39578u = null;
        }
        int width = getWidth();
        int i = this.f39569l;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f39575r, (float) Math.sqrt((width * width) + (i * i)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new C11552a((byte) 3));
        ofFloat.start();
        return 400;
    }

    /* renamed from: com.scwang.smartrefresh.layout.header.BezierRadarHeader$1 */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C115511 {

        /* renamed from: a */
        static final /* synthetic */ int[] f39580a = new int[RefreshState.values().length];

        static {
            try {
                f39580a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39580a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317b.AbstractC11543f
    /* renamed from: a */
    public void mo33252a(@AbstractC0208af AbstractC11536j jVar, @AbstractC0208af RefreshState refreshState, @AbstractC0208af RefreshState refreshState2) {
        int i = C115511.f39580a[refreshState2.ordinal()];
        if (i == 1 || i == 2) {
            this.f39570m = 1.0f;
            this.f39577t = 0.0f;
            this.f39573p = 0.0f;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    @Deprecated
    public void setPrimaryColors(@AbstractC0237k int... iArr) {
        if (iArr.length > 0 && !this.f39560c) {
            m33298a(iArr[0]);
            this.f39560c = false;
        }
        if (iArr.length > 1 && !this.f39561d) {
            m33295b(iArr[1]);
            this.f39561d = false;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public boolean mo33254a() {
        return this.f39563f;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33253a(float f, int i, int i2) {
        this.f39568k = i;
        invalidate();
    }

    /* renamed from: a */
    public BezierRadarHeader m33298a(@AbstractC0237k int i) {
        this.f39559b = i;
        this.f39560c = true;
        return this;
    }

    /* renamed from: b */
    public BezierRadarHeader m33295b(@AbstractC0237k int i) {
        this.f39558a = i;
        this.f39561d = true;
        return this;
    }

    /* renamed from: c */
    public BezierRadarHeader m33292c(@AbstractC0239m int i) {
        m33298a(ContextCompat.getColor(getContext(), i));
        return this;
    }

    /* renamed from: d */
    public BezierRadarHeader m33290d(@AbstractC0239m int i) {
        m33295b(ContextCompat.getColor(getContext(), i));
        return this;
    }

    /* renamed from: b */
    public BezierRadarHeader m33293b(boolean z) {
        this.f39563f = z;
        if (!z) {
            this.f39568k = -1;
        }
        return this;
    }

    /* renamed from: com.scwang.smartrefresh.layout.header.BezierRadarHeader$a */
    /* loaded from: classes4.dex */
    protected class C11552a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        byte f39581a;

        C11552a(byte b) {
            this.f39581a = b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b = this.f39581a;
            if (b == 0) {
                BezierRadarHeader.this.f39577t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b) {
                if (BezierRadarHeader.this.f39562e) {
                    valueAnimator.cancel();
                    return;
                } else {
                    BezierRadarHeader.this.f39567j = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
                }
            } else if (2 == b) {
                BezierRadarHeader.this.f39570m = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b) {
                BezierRadarHeader.this.f39573p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b) {
                BezierRadarHeader.this.f39574q = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }
}
