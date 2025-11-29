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
import android.support.p001v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import p067e.p282r.p283a.p284a.p285a.RefreshHeader;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

/* loaded from: classes.dex */
public class BezierRadarHeader extends InternalAbstract implements RefreshHeader {

    /* renamed from: e */
    public int f4430e;

    /* renamed from: f */
    public int f4431f;

    /* renamed from: g */
    public boolean f4432g;

    /* renamed from: h */
    public boolean f4433h;

    /* renamed from: i */
    public boolean f4434i;

    /* renamed from: j */
    public boolean f4435j;

    /* renamed from: k */
    public Path f4436k;

    /* renamed from: l */
    public Paint f4437l;

    /* renamed from: m */
    public int f4438m;

    /* renamed from: n */
    public int f4439n;

    /* renamed from: o */
    public int f4440o;

    /* renamed from: p */
    public int f4441p;

    /* renamed from: q */
    public float f4442q;

    /* renamed from: r */
    public float f4443r;

    /* renamed from: s */
    public float f4444s;

    /* renamed from: t */
    public float f4445t;

    /* renamed from: u */
    public int f4446u;

    /* renamed from: v */
    public float f4447v;

    /* renamed from: w */
    public float f4448w;

    /* renamed from: x */
    public float f4449x;

    /* renamed from: y */
    public Animator f4450y;

    /* renamed from: z */
    public RectF f4451z;

    /* renamed from: com.scwang.smartrefresh.layout.header.BezierRadarHeader$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1831a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4452a = new int[RefreshState.values().length];

        static {
            try {
                f4452a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4452a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.header.BezierRadarHeader$b */
    /* loaded from: classes.dex */
    public class C1832b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public byte f4453b;

        public C1832b(byte b) {
            this.f4453b = b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b = this.f4453b;
            if (b == 0) {
                BezierRadarHeader.this.f4449x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b) {
                BezierRadarHeader bezierRadarHeader = BezierRadarHeader.this;
                if (bezierRadarHeader.f4434i) {
                    valueAnimator.cancel();
                    return;
                }
                bezierRadarHeader.f4439n = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
            } else if (2 == b) {
                BezierRadarHeader.this.f4442q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b) {
                BezierRadarHeader.this.f4445t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b) {
                BezierRadarHeader.this.f4446u = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m18509a(Canvas canvas, int i) {
        int i2;
        this.f4436k.reset();
        this.f4436k.lineTo(0.0f, this.f4438m);
        Path path = this.f4436k;
        int i3 = this.f4440o;
        float f = i3 >= 0 ? i3 : i / 2.0f;
        float f2 = i;
        path.quadTo(f, this.f4439n + i2, f2, this.f4438m);
        this.f4436k.lineTo(f2, 0.0f);
        this.f4437l.setColor(this.f4431f);
        canvas.drawPath(this.f4436k, this.f4437l);
    }

    /* renamed from: b */
    public void m18506b(Canvas canvas, int i, int i2) {
        if (this.f4450y != null || isInEditMode()) {
            float f = this.f4447v;
            float f2 = this.f4449x;
            float f3 = f * f2;
            float f4 = this.f4448w * f2;
            this.f4437l.setColor(this.f4430e);
            this.f4437l.setStyle(Paint.Style.FILL);
            float f5 = i / 2.0f;
            float f6 = i2 / 2.0f;
            canvas.drawCircle(f5, f6, f3, this.f4437l);
            this.f4437l.setStyle(Paint.Style.STROKE);
            float f7 = f4 + f3;
            canvas.drawCircle(f5, f6, f7, this.f4437l);
            this.f4437l.setColor((this.f4431f & ViewCompat.MEASURED_SIZE_MASK) | 1426063360);
            this.f4437l.setStyle(Paint.Style.FILL);
            this.f4451z.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.f4451z, 270.0f, this.f4446u, true, this.f4437l);
            this.f4437l.setStyle(Paint.Style.STROKE);
            this.f4451z.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.f4451z, 270.0f, this.f4446u, false, this.f4437l);
            this.f4437l.setStyle(Paint.Style.FILL);
        }
    }

    /* renamed from: c */
    public void m18505c(Canvas canvas, int i, int i2) {
        if (this.f4445t > 0.0f) {
            this.f4437l.setColor(this.f4430e);
            canvas.drawCircle(i / 2.0f, i2 / 2.0f, this.f4445t, this.f4437l);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = isInEditMode() ? getHeight() : this.f4441p;
        m18509a(canvas, width);
        m18508a(canvas, width, height);
        m18506b(canvas, width, height);
        m18505c(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    public boolean isSupportHorizontalDrag() {
        return this.f4435j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f4450y;
        if (animator != null) {
            animator.removeAllListeners();
            this.f4450y.end();
            this.f4450y = null;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    public void onHorizontalDrag(float f, int i, int i2) {
        this.f4440o = i;
        invalidate();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.f4441p = i;
        if (z || this.f4434i) {
            this.f4434i = true;
            this.f4438m = Math.min(i2, i);
            this.f4439n = (int) (Math.max(0, i - i2) * 1.9f);
            this.f4443r = f;
            invalidate();
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0 && !this.f4432g) {
            m18507b(iArr[0]);
            this.f4432g = false;
        }
        if (iArr.length > 1 && !this.f4433h) {
            m18510a(iArr[1]);
            this.f4433h = false;
        }
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4435j = false;
        this.f4440o = -1;
        this.f4441p = 0;
        this.f4446u = 0;
        this.f4447v = 0.0f;
        this.f4448w = 0.0f;
        this.f4449x = 0.0f;
        this.f4451z = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f4494c = SpinnerStyle.f17377f;
        this.f4436k = new Path();
        this.f4437l = new Paint();
        this.f4437l.setAntiAlias(true);
        this.f4444s = SmartUtil.m4718a(7.0f);
        this.f4447v = SmartUtil.m4718a(20.0f);
        this.f4448w = SmartUtil.m4718a(7.0f);
        this.f4437l.setStrokeWidth(SmartUtil.m4718a(3.0f));
        setMinimumHeight(SmartUtil.m4718a(100.0f));
        if (isInEditMode()) {
            this.f4438m = 1000;
            this.f4449x = 1.0f;
            this.f4446u = 270;
        } else {
            this.f4449x = 0.0f;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BezierRadarHeader);
        this.f4435j = obtainStyledAttributes.getBoolean(R$styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.f4435j);
        m18510a(obtainStyledAttributes.getColor(R$styleable.BezierRadarHeader_srlAccentColor, -1));
        m18507b(obtainStyledAttributes.getColor(R$styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.f4433h = obtainStyledAttributes.hasValue(R$styleable.BezierRadarHeader_srlAccentColor);
        this.f4432g = obtainStyledAttributes.hasValue(R$styleable.BezierRadarHeader_srlPrimaryColor);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m18508a(Canvas canvas, int i, int i2) {
        float f = 0.0f;
        if (this.f4442q > 0.0f) {
            this.f4437l.setColor(this.f4430e);
            float a = SmartUtil.m4717a(i2);
            float f2 = i;
            float f3 = 7.0f;
            float f4 = (f2 * 1.0f) / 7.0f;
            float f5 = this.f4443r;
            float f6 = (f4 * f5) - (f5 > 1.0f ? ((f5 - 1.0f) * f4) / f5 : 0.0f);
            float f7 = i2;
            float f8 = this.f4443r;
            if (f8 > 1.0f) {
                f = (((f8 - 1.0f) * f7) / 2.0f) / f8;
            }
            float f9 = f7 - f;
            int i3 = 0;
            while (i3 < 7) {
                float f10 = (i3 + 1.0f) - 4.0f;
                Paint paint = this.f4437l;
                double abs = this.f4442q * (1.0f - ((Math.abs(f10) / f3) * 2.0f)) * 255.0f;
                double d = a;
                Double.isNaN(d);
                Double.isNaN(abs);
                paint.setAlpha((int) (abs * (1.0d - (1.0d / Math.pow((d / 800.0d) + 1.0d, 15.0d)))));
                float f11 = this.f4444s * (1.0f - (1.0f / ((a / 10.0f) + 1.0f)));
                canvas.drawCircle(((f2 / 2.0f) - (f11 / 2.0f)) + (f6 * f10), f9 / 2.0f, f11, this.f4437l);
                i3++;
                f3 = 7.0f;
            }
            this.f4437l.setAlpha(255);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public int mo4746a(@NonNull RefreshLayout jVar, boolean z) {
        Animator animator = this.f4450y;
        if (animator != null) {
            animator.removeAllListeners();
            this.f4450y.end();
            this.f4450y = null;
        }
        int width = getWidth();
        int i = this.f4441p;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f4447v, (float) Math.sqrt((width * width) + (i * i)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new C1832b((byte) 3));
        ofFloat.start();
        return 400;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: b */
    public void mo4745b(@NonNull RefreshLayout jVar, int i, int i2) {
        this.f4438m = i - 1;
        this.f4434i = false;
        SmartUtil bVar = new SmartUtil(SmartUtil.f17407c);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(bVar);
        ofFloat.addUpdateListener(new C1832b((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(bVar);
        ofFloat2.addUpdateListener(new C1832b((byte) 0));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new C1832b((byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i3 = this.f4439n;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        ofInt2.addUpdateListener(new C1832b((byte) 1));
        ofInt2.setInterpolator(new SmartUtil(SmartUtil.f17407c));
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.f4450y = animatorSet;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p289e.OnStateChangedListener
    /* renamed from: a */
    public void mo4720a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        int i = C1831a.f4452a[refreshState2.ordinal()];
        if (i == 1 || i == 2) {
            this.f4442q = 1.0f;
            this.f4449x = 0.0f;
            this.f4445t = 0.0f;
        }
    }

    /* renamed from: a */
    public BezierRadarHeader m18510a(@ColorInt int i) {
        this.f4430e = i;
        this.f4433h = true;
        return this;
    }

    /* renamed from: b */
    public BezierRadarHeader m18507b(@ColorInt int i) {
        this.f4431f = i;
        this.f4432g = true;
        return this;
    }
}
