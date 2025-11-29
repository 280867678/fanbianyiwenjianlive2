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
import com.scwang.smartrefresh.layout.C6668R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p317a.RefreshHeader;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p319c.C6692b;
import com.scwang.smartrefresh.layout.p319c.SmartUtil;

/* loaded from: classes2.dex */
public class BezierRadarHeader extends InternalAbstract implements RefreshHeader {

    /* renamed from: v */
    protected static final byte f33489v = 0;

    /* renamed from: w */
    protected static final byte f33490w = 1;

    /* renamed from: x */
    protected static final byte f33491x = 2;

    /* renamed from: y */
    protected static final byte f33492y = 3;

    /* renamed from: z */
    protected static final byte f33493z = 4;

    /* renamed from: a */
    protected int f33494a;

    /* renamed from: b */
    protected int f33495b;

    /* renamed from: c */
    protected boolean f33496c;

    /* renamed from: d */
    protected boolean f33497d;

    /* renamed from: e */
    protected boolean f33498e;

    /* renamed from: f */
    protected boolean f33499f;

    /* renamed from: g */
    protected Path f33500g;

    /* renamed from: h */
    protected Paint f33501h;

    /* renamed from: i */
    protected int f33502i;

    /* renamed from: j */
    protected int f33503j;

    /* renamed from: k */
    protected int f33504k;

    /* renamed from: l */
    protected float f33505l;

    /* renamed from: m */
    protected float f33506m;

    /* renamed from: n */
    protected float f33507n;

    /* renamed from: o */
    protected float f33508o;

    /* renamed from: p */
    protected int f33509p;

    /* renamed from: q */
    protected float f33510q;

    /* renamed from: r */
    protected float f33511r;

    /* renamed from: s */
    protected float f33512s;

    /* renamed from: t */
    protected Animator f33513t;

    /* renamed from: u */
    protected RectF f33514u;

    public BezierRadarHeader(Context context) {
        this(context, null);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BezierRadarHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f33499f = false;
        this.f33504k = -1;
        this.f33509p = 0;
        this.f33510q = 0.0f;
        this.f33511r = 0.0f;
        this.f33512s = 0.0f;
        this.f33514u = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f33570B = SpinnerStyle.Scale;
        C6692b bVar = new C6692b();
        this.f33500g = new Path();
        this.f33501h = new Paint();
        this.f33501h.setAntiAlias(true);
        this.f33507n = bVar.m5804b(7.0f);
        this.f33510q = bVar.m5804b(20.0f);
        this.f33511r = bVar.m5804b(7.0f);
        this.f33501h.setStrokeWidth(bVar.m5804b(3.0f));
        setMinimumHeight(bVar.m5804b(100.0f));
        if (isInEditMode()) {
            this.f33502i = 1000;
            this.f33512s = 1.0f;
            this.f33509p = 270;
        } else {
            this.f33512s = 0.0f;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6668R.styleable.BezierRadarHeader);
        this.f33499f = obtainStyledAttributes.getBoolean(C6668R.styleable.BezierRadarHeader_srlEnableHorizontalDrag, this.f33499f);
        m5780b(obtainStyledAttributes.getColor(C6668R.styleable.BezierRadarHeader_srlAccentColor, -1));
        m5784a(obtainStyledAttributes.getColor(C6668R.styleable.BezierRadarHeader_srlPrimaryColor, -14540254));
        this.f33497d = obtainStyledAttributes.hasValue(C6668R.styleable.BezierRadarHeader_srlAccentColor);
        this.f33496c = obtainStyledAttributes.hasValue(C6668R.styleable.BezierRadarHeader_srlPrimaryColor);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f33513t;
        if (animator != null) {
            animator.removeAllListeners();
            this.f33513t.end();
            this.f33513t = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        m5783a(canvas, width);
        m5782a(canvas, width, height);
        m5779b(canvas, width, height);
        m5777c(canvas, width, height);
        super.dispatchDraw(canvas);
    }

    /* renamed from: a */
    protected void m5783a(Canvas canvas, int i) {
        int i2;
        this.f33500g.reset();
        this.f33500g.lineTo(0.0f, this.f33502i);
        Path path = this.f33500g;
        int i3 = this.f33504k;
        if (i3 < 0) {
            i3 = i / 2;
        }
        float f = i;
        path.quadTo(i3, this.f33503j + i2, f, this.f33502i);
        this.f33500g.lineTo(f, 0.0f);
        this.f33501h.setColor(this.f33495b);
        canvas.drawPath(this.f33500g, this.f33501h);
    }

    /* renamed from: a */
    protected void m5782a(Canvas canvas, int i, int i2) {
        float f = 0.0f;
        if (this.f33505l > 0.0f) {
            this.f33501h.setColor(this.f33494a);
            float a = C6692b.m5805a(i2);
            float f2 = i / 7;
            float f3 = this.f33506m;
            float f4 = 1.0f;
            float f5 = (f2 * f3) - (f3 > 1.0f ? ((f3 - 1.0f) * f2) / f3 : 0.0f);
            float f6 = i2;
            float f7 = this.f33506m;
            float f8 = 2.0f;
            if (f7 > 1.0f) {
                f = (((f7 - 1.0f) * f6) / 2.0f) / f7;
            }
            float f9 = f6 - f;
            int i3 = 0;
            while (i3 < 7) {
                float f10 = (i3 + f4) - 4.0f;
                this.f33501h.setAlpha((int) (this.f33505l * (f4 - ((Math.abs(f10) / 7.0f) * f8)) * 255.0f * (1.0d - (1.0d / Math.pow((a / 800.0d) + 1.0d, 15.0d)))));
                float f11 = this.f33507n * (1.0f - (1.0f / ((a / 10.0f) + 1.0f)));
                canvas.drawCircle(((i / 2) - (f11 / 2.0f)) + (f10 * f5), f9 / 2.0f, f11, this.f33501h);
                i3++;
                f4 = 1.0f;
                f8 = 2.0f;
            }
            this.f33501h.setAlpha(255);
        }
    }

    /* renamed from: b */
    protected void m5779b(Canvas canvas, int i, int i2) {
        if (this.f33513t != null || isInEditMode()) {
            float f = this.f33510q;
            float f2 = this.f33512s;
            float f3 = f * f2;
            float f4 = this.f33511r * f2;
            this.f33501h.setColor(this.f33494a);
            this.f33501h.setStyle(Paint.Style.FILL);
            float f5 = i / 2;
            float f6 = i2 / 2;
            canvas.drawCircle(f5, f6, f3, this.f33501h);
            this.f33501h.setStyle(Paint.Style.STROKE);
            float f7 = f4 + f3;
            canvas.drawCircle(f5, f6, f7, this.f33501h);
            this.f33501h.setColor((this.f33495b & ViewCompat.f5178r) | 1426063360);
            this.f33501h.setStyle(Paint.Style.FILL);
            this.f33514u.set(f5 - f3, f6 - f3, f5 + f3, f3 + f6);
            canvas.drawArc(this.f33514u, 270.0f, this.f33509p, true, this.f33501h);
            this.f33501h.setStyle(Paint.Style.STROKE);
            this.f33514u.set(f5 - f7, f6 - f7, f5 + f7, f6 + f7);
            canvas.drawArc(this.f33514u, 270.0f, this.f33509p, false, this.f33501h);
            this.f33501h.setStyle(Paint.Style.FILL);
        }
    }

    /* renamed from: c */
    protected void m5777c(Canvas canvas, int i, int i2) {
        if (this.f33508o > 0.0f) {
            this.f33501h.setColor(this.f33494a);
            canvas.drawCircle(i / 2, i2 / 2, this.f33508o, this.f33501h);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5736a(boolean z, float f, int i, int i2, int i3) {
        if (z || this.f33498e) {
            this.f33498e = true;
            this.f33502i = Math.min(i2, i);
            this.f33503j = (int) (Math.max(0, i - i2) * 1.9f);
            this.f33506m = f;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5733a(@NonNull RefreshLayout jVar, int i, int i2) {
        this.f33502i = i;
        this.f33498e = false;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.setDuration(720L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new C6697a((byte) 4));
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat.addUpdateListener(new C6697a((byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat2.addUpdateListener(new C6697a((byte) 0));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2, ofInt);
        animatorSet.start();
        int i3 = this.f33503j;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(i3, 0, -((int) (i3 * 0.8f)), 0, -((int) (i3 * 0.4f)), 0);
        ofInt2.addUpdateListener(new C6697a((byte) 1));
        ofInt2.setInterpolator(decelerateInterpolator);
        ofInt2.setDuration(800L);
        ofInt2.start();
        this.f33513t = animatorSet;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public int mo5732a(@NonNull RefreshLayout jVar, boolean z) {
        Animator animator = this.f33513t;
        if (animator != null) {
            animator.removeAllListeners();
            this.f33513t.end();
            this.f33513t = null;
        }
        int width = getWidth();
        int height = getHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (float) Math.sqrt((width * width) + (height * height)));
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new C6697a((byte) 3));
        ofFloat.start();
        return 400;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p318b.OnStateChangedListener
    /* renamed from: a */
    public void mo5737a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        switch (refreshState2) {
            case None:
            case PullDownToRefresh:
                this.f33505l = 1.0f;
                this.f33512s = 0.0f;
                this.f33508o = 0.0f;
                return;
            default:
                return;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0 && !this.f33496c) {
            m5784a(iArr[0]);
            this.f33496c = false;
        }
        if (iArr.length > 1 && !this.f33497d) {
            m5780b(iArr[1]);
            this.f33497d = false;
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public boolean mo5739a() {
        return this.f33499f;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5738a(float f, int i, int i2) {
        this.f33504k = i;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    /* renamed from: a */
    public BezierRadarHeader m5784a(@ColorInt int i) {
        this.f33495b = i;
        this.f33496c = true;
        return this;
    }

    /* renamed from: b */
    public BezierRadarHeader m5780b(@ColorInt int i) {
        this.f33494a = i;
        this.f33497d = true;
        return this;
    }

    /* renamed from: c */
    public BezierRadarHeader m5778c(@ColorRes int i) {
        m5784a(SmartUtil.m5794a(getContext(), i));
        return this;
    }

    /* renamed from: d */
    public BezierRadarHeader m5776d(@ColorRes int i) {
        m5780b(SmartUtil.m5794a(getContext(), i));
        return this;
    }

    /* renamed from: a */
    public BezierRadarHeader m5781a(boolean z) {
        this.f33499f = z;
        if (!z) {
            this.f33504k = -1;
        }
        return this;
    }

    /* renamed from: com.scwang.smartrefresh.layout.header.BezierRadarHeader$a */
    /* loaded from: classes2.dex */
    protected class C6697a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        byte f33516a;

        C6697a(byte b) {
            this.f33516a = b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            byte b = this.f33516a;
            if (b == 0) {
                BezierRadarHeader.this.f33512s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (1 == b) {
                if (BezierRadarHeader.this.f33498e) {
                    valueAnimator.cancel();
                    return;
                } else {
                    BezierRadarHeader.this.f33503j = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
                }
            } else if (2 == b) {
                BezierRadarHeader.this.f33505l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (3 == b) {
                BezierRadarHeader.this.f33508o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (4 == b) {
                BezierRadarHeader.this.f33509p = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            }
            BezierRadarHeader.this.invalidate();
        }
    }
}
