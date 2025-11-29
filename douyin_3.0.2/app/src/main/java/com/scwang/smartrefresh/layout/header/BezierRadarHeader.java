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
import com.scwang.smartrefresh.layout.C5598R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p288a.RefreshHeader;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p290c.DensityUtil;
import com.scwang.smartrefresh.layout.p290c.SmartUtil;

/* loaded from: classes2.dex */
public class BezierRadarHeader extends InternalAbstract implements RefreshHeader {

    /* renamed from: v */
    protected static final byte f29856v = 0;

    /* renamed from: w */
    protected static final byte f29857w = 1;

    /* renamed from: x */
    protected static final byte f29858x = 2;

    /* renamed from: y */
    protected static final byte f29859y = 3;

    /* renamed from: z */
    protected static final byte f29860z = 4;

    /* renamed from: a */
    protected int f29861a;

    /* renamed from: b */
    protected int f29862b;

    /* renamed from: c */
    protected boolean f29863c;

    /* renamed from: d */
    protected boolean f29864d;

    /* renamed from: e */
    protected boolean f29865e;

    /* renamed from: f */
    protected boolean f29866f;

    /* renamed from: g */
    protected Path f29867g;

    /* renamed from: h */
    protected Paint f29868h;

    /* renamed from: i */
    protected int f29869i;

    /* renamed from: j */
    protected int f29870j;

    /* renamed from: k */
    protected int f29871k;

    /* renamed from: l */
    protected float f29872l;

    /* renamed from: m */
    protected float f29873m;

    /* renamed from: n */
    protected float f29874n;

    /* renamed from: o */
    protected float f29875o;

    /* renamed from: p */
    protected int f29876p;

    /* renamed from: q */
    protected float f29877q;

    /* renamed from: r */
    protected float f29878r;

    /* renamed from: s */
    protected float f29879s;

    /* renamed from: t */
    protected Animator f29880t;

    /* renamed from: u */
    protected RectF f29881u;

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29866f = false;
        this.f29871k = -1;
        this.f29876p = 0;
        this.f29877q = 0.0f;
        this.f29878r = 0.0f;
        this.f29879s = 0.0f;
        this.f29881u = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f29937B = SpinnerStyle.Scale;
        DensityUtil bVar = new DensityUtil();
        this.f29867g = new Path();
        this.f29868h = new Paint();
        this.f29868h.setAntiAlias(true);
        this.f29874n = bVar.m5883b(7.0f);
        this.f29877q = bVar.m5883b(20.0f);
        this.f29878r = bVar.m5883b(7.0f);
        this.f29868h.setStrokeWidth(bVar.m5883b(3.0f));
        setMinimumHeight(bVar.m5883b(100.0f));
        if (isInEditMode()) {
            this.f29869i = 1000;
            this.f29879s = 1.0f;
            this.f29876p = 270;
        } else {
            this.f29879s = 0.0f;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5598R.styleable.BezierRadarHeader);
        this.f29866f = obtainStyledAttributes.getBoolean(C5598R.styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.f29866f);
        m5859b(obtainStyledAttributes.getColor(C5598R.styleable.BezierRadarHeader_srlAccentColor, -1));
        m5863a(obtainStyledAttributes.getColor(C5598R.styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.f29864d = obtainStyledAttributes.hasValue(C5598R.styleable.BezierRadarHeader_srlAccentColor);
        this.f29863c = obtainStyledAttributes.hasValue(C5598R.styleable.BezierRadarHeader_srlPrimaryColor);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f29880t;
        if (animator != null) {
            animator.removeAllListeners();
            this.f29880t.end();
            this.f29880t = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        m5862a(canvas, width);
        m5861a(canvas, width, height);
        m5858b(canvas, width, height);
        m5856c(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    /* renamed from: a */
    protected void m5862a(Canvas canvas, int i) {
        int i2;
        this.f29867g.reset();
        this.f29867g.lineTo(0.0f, this.f29869i);
        Path path = this.f29867g;
        int i3 = this.f29871k;
        if (i3 < 0) {
            i3 = i / 2;
        }
        float f = i;
        path.quadTo(i3, this.f29870j + i2, f, this.f29869i);
        this.f29867g.lineTo(f, 0.0f);
        this.f29868h.setColor(this.f29862b);
        canvas.drawPath(this.f29867g, this.f29868h);
    }

    /* renamed from: a */
    protected void m5861a(Canvas canvas, int i, int i2) {
        float f = 0.0f;
        if (this.f29872l > 0.0f) {
            this.f29868h.setColor(this.f29861a);
            float a = DensityUtil.m5884a(i2);
            float f2 = i / 7;
            float f3 = this.f29873m;
            float f4 = 1.0f;
            float f5 = (f2 * f3) - (f3 > 1.0f ? ((f3 - 1.0f) * f2) / f3 : 0.0f);
            float f6 = i2;
            float f7 = this.f29873m;
            float f8 = 2.0f;
            if (f7 > 1.0f) {
                f = (((f7 - 1.0f) * f6) / 2.0f) / f7;
            }
            float f9 = f6 - f;
            int i3 = 0;
            while (i3 < 7) {
                float f10 = (i3 + f4) - 4.0f;
                this.f29868h.setAlpha((int) (this.f29872l * (f4 - ((Math.abs(f10) / 7.0f) * f8)) * 255.0f * (1.0d - (1.0d / Math.pow((a / 800.0d) + 1.0d, 15.0d)))));
                float f11 = this.f29874n * (1.0f - (1.0f / ((a / 10.0f) + 1.0f)));
                canvas.drawCircle(((i / 2) - (f11 / 2.0f)) + (f10 * f5), f9 / 2.0f, f11, this.f29868h);
                i3++;
                f4 = 1.0f;
                f8 = 2.0f;
            }
            this.f29868h.setAlpha(255);
        }
    }

    /* renamed from: b */
    protected void m5858b(Canvas canvas, int i, int i2) {
        if (this.f29880t != null || isInEditMode()) {
            float f = this.f29877q;
            float f2 = this.f29879s;
            float f3 = f * f2;
            float f4 = this.f29878r * f2;
            this.f29868h.setColor(this.f29861a);
            this.f29868h.setStyle(Paint.Style.FILL);
            float f5 = i / 2;
            float f6 = i2 / 2;
            canvas.drawCircle(f5, f6, f3, this.f29868h);
            this.f29868h.setStyle(Paint.Style.STROKE);
            float f7 = f4 + f3;
            canvas.drawCircle(f5, f6, f7, this.f29868h);
            this.f29868h.setColor((this.f29862b & ViewCompat.f3798r) | 1426063360);
            this.f29868h.setStyle(Paint.Style.FILL);
            this.f29881u.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.f29881u, 270.0f, this.f29876p, true, this.f29868h);
            this.f29868h.setStyle(Paint.Style.STROKE);
            this.f29881u.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.f29881u, 270.0f, this.f29876p, false, this.f29868h);
            this.f29868h.setStyle(Paint.Style.FILL);
        }
    }

    /* renamed from: c */
    protected void m5856c(Canvas canvas, int i, int i2) {
        if (this.f29875o > 0.0f) {
            this.f29868h.setColor(this.f29861a);
            canvas.drawCircle(i / 2, i2 / 2, this.f29875o, this.f29868h);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5815a(boolean z, float f, int i, int i2, int i3) {
        if (z || this.f29865e) {
            this.f29865e = true;
            this.f29869i = Math.min(i2, i);
            this.f29870j = (int) (Math.max(0, i - i2) * 1.9f);
            this.f29873m = f;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5812a(@NonNull RefreshLayout jVar, int i, int i2) {
        this.f29869i = i;
        this.f29865e = false;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new C5625a((byte) 4));
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat.addUpdateListener(new C5625a((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat2.addUpdateListener(new C5625a((byte) 0));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i3 = this.f29870j;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        ofInt2.addUpdateListener(new C5625a((byte) 1));
        ofInt2.setInterpolator(decelerateInterpolator);
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.f29880t = animatorSet;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public int mo5811a(@NonNull RefreshLayout jVar, boolean z) {
        Animator animator = this.f29880t;
        if (animator != null) {
            animator.removeAllListeners();
            this.f29880t.end();
            this.f29880t = null;
        }
        int width = getWidth();
        int height = getHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (float) Math.sqrt((width * width) + (height * height)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new C5625a((byte) 3));
        ofFloat.start();
        return 400;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p289b.OnStateChangedListener
    /* renamed from: a */
    public void mo5816a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        switch (refreshState2) {
            case None:
            case PullDownToRefresh:
                this.f29872l = 1.0f;
                this.f29879s = 0.0f;
                this.f29875o = 0.0f;
                return;
            default:
                return;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0 && !this.f29863c) {
            m5863a(iArr[0]);
            this.f29863c = false;
        }
        if (iArr.length > 1 && !this.f29864d) {
            m5859b(iArr[1]);
            this.f29864d = false;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public boolean mo5818a() {
        return this.f29866f;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5817a(float f, int i, int i2) {
        this.f29871k = i;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    /* renamed from: a */
    public BezierRadarHeader m5863a(@ColorInt int i) {
        this.f29862b = i;
        this.f29863c = true;
        return this;
    }

    /* renamed from: b */
    public BezierRadarHeader m5859b(@ColorInt int i) {
        this.f29861a = i;
        this.f29864d = true;
        return this;
    }

    /* renamed from: c */
    public BezierRadarHeader m5857c(@ColorRes int i) {
        m5863a(SmartUtil.m5873a(getContext(), i));
        return this;
    }

    /* renamed from: d */
    public BezierRadarHeader m5855d(@ColorRes int i) {
        m5859b(SmartUtil.m5873a(getContext(), i));
        return this;
    }

    /* renamed from: a */
    public BezierRadarHeader m5860a(boolean z) {
        this.f29866f = z;
        if (!z) {
            this.f29871k = -1;
        }
        return this;
    }

    /* renamed from: com.scwang.smartrefresh.layout.header.BezierRadarHeader$a */
    /* loaded from: classes2.dex */
    protected class C5625a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        byte f29883a;

        C5625a(byte b) {
            this.f29883a = b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b = this.f29883a;
            if (b == 0) {
                BezierRadarHeader.this.f29879s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b) {
                if (BezierRadarHeader.this.f29865e) {
                    valueAnimator.cancel();
                    return;
                } else {
                    BezierRadarHeader.this.f29870j = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
                }
            } else if (2 == b) {
                BezierRadarHeader.this.f29872l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b) {
                BezierRadarHeader.this.f29875o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b) {
                BezierRadarHeader.this.f29876p = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }
}
