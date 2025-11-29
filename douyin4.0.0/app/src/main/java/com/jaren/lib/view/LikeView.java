package com.jaren.lib.view;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.Checkable;
import androidx.annotation.Nullable;
import com.jaren.lib.C4710R;
import java.util.Random;

/* loaded from: classes2.dex */
public class LikeView extends View implements Checkable {

    /* renamed from: A */
    private static final float f26715A = 5.2f;

    /* renamed from: a */
    public static final int f26716a = -1754558;

    /* renamed from: b */
    public static final int f26717b = -10128249;

    /* renamed from: c */
    public static final int f26718c = -2196532;

    /* renamed from: d */
    public static final int f26719d = 2000;

    /* renamed from: e */
    public static final int f26720e = 200;

    /* renamed from: f */
    public static final int[] f26721f = {-2446854, -868533, -1852250, -13460755, -5117031, -9975379, -2200660};

    /* renamed from: g */
    public static final int f26722g = 6;

    /* renamed from: h */
    public static final int f26723h = 7;

    /* renamed from: z */
    private static final float f26724z = 2.0f;

    /* renamed from: B */
    private float f26725B;

    /* renamed from: C */
    private float f26726C;

    /* renamed from: D */
    private Paint f26727D;

    /* renamed from: E */
    private ValueAnimator f26728E;

    /* renamed from: F */
    private ValueAnimator f26729F;

    /* renamed from: G */
    private ValueAnimator.AnimatorUpdateListener f26730G;

    /* renamed from: H */
    private int f26731H;

    /* renamed from: I */
    private int f26732I;

    /* renamed from: J */
    private int f26733J;

    /* renamed from: K */
    private float f26734K;

    /* renamed from: L */
    private float f26735L;

    /* renamed from: M */
    private float f26736M;

    /* renamed from: N */
    private float f26737N;

    /* renamed from: O */
    private float f26738O;

    /* renamed from: P */
    private boolean f26739P;

    /* renamed from: Q */
    private float f26740Q;

    /* renamed from: R */
    private ObjectAnimator f26741R;

    /* renamed from: S */
    private HeartShapePathController f26742S;

    /* renamed from: T */
    private final Random f26743T;

    /* renamed from: i */
    private float f26744i;

    /* renamed from: j */
    private int f26745j;

    /* renamed from: k */
    private int f26746k;

    /* renamed from: l */
    private int f26747l;

    /* renamed from: m */
    private int f26748m;

    /* renamed from: n */
    private float f26749n;

    /* renamed from: o */
    private float f26750o;

    /* renamed from: p */
    private float f26751p;

    /* renamed from: q */
    private float f26752q;

    /* renamed from: r */
    private int f26753r;

    /* renamed from: s */
    private int f26754s;

    /* renamed from: t */
    private Drawable f26755t;

    /* renamed from: u */
    private Drawable f26756u;

    /* renamed from: v */
    private int[] f26757v;

    /* renamed from: w */
    private int f26758w;

    /* renamed from: x */
    private boolean f26759x;

    /* renamed from: y */
    private boolean f26760y;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public float m14620a(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    public LikeView(Context context) {
        this(context, null);
    }

    public LikeView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LikeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26743T = new Random();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4710R.styleable.LikeView, i, 0);
        this.f26744i = obtainStyledAttributes.getDimension(C4710R.styleable.LikeView_cirRadius, m14619a(10));
        this.f26745j = obtainStyledAttributes.getInt(C4710R.styleable.LikeView_cycleTime, 2000);
        this.f26746k = obtainStyledAttributes.getInt(C4710R.styleable.LikeView_unSelectCycleTime, 200);
        this.f26747l = obtainStyledAttributes.getColor(C4710R.styleable.LikeView_defaultColor, f26717b);
        this.f26748m = obtainStyledAttributes.getColor(C4710R.styleable.LikeView_checkedColor, f26716a);
        this.f26758w = obtainStyledAttributes.getColor(C4710R.styleable.LikeView_ringColor, f26718c);
        this.f26749n = obtainStyledAttributes.getFloat(C4710R.styleable.LikeView_lrGroupCRatio, 0.92f);
        this.f26750o = obtainStyledAttributes.getFloat(C4710R.styleable.LikeView_lrGroupBRatio, 1.0f);
        this.f26751p = obtainStyledAttributes.getFloat(C4710R.styleable.LikeView_bGroupACRatio, 0.7f);
        this.f26752q = obtainStyledAttributes.getFloat(C4710R.styleable.LikeView_tGroupBRatio, 0.5f);
        this.f26753r = obtainStyledAttributes.getInteger(C4710R.styleable.LikeView_innerShapeScale, 6);
        this.f26754s = obtainStyledAttributes.getInteger(C4710R.styleable.LikeView_dotSizeScale, 7);
        this.f26759x = obtainStyledAttributes.getBoolean(C4710R.styleable.LikeView_allowRandomDotColor, true);
        if (obtainStyledAttributes.hasValue(C4710R.styleable.LikeView_defaultLikeIconRes)) {
            this.f26755t = obtainStyledAttributes.getDrawable(C4710R.styleable.LikeView_defaultLikeIconRes);
        }
        if (obtainStyledAttributes.hasValue(C4710R.styleable.LikeView_checkedLikeIconRes)) {
            this.f26756u = obtainStyledAttributes.getDrawable(C4710R.styleable.LikeView_checkedLikeIconRes);
        }
        obtainStyledAttributes.recycle();
        float f = this.f26744i;
        this.f26725B = f;
        this.f26726C = f;
        this.f26727D = new Paint();
        float f2 = this.f26744i;
        this.f26731H = (int) f2;
        this.f26732I = this.f26747l;
        this.f26740Q = f2 / this.f26754s;
        this.f26757v = f26721f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(this.f26725B, this.f26726C);
        switch (this.f26733J) {
            case 0:
                m14615a(canvas, this.f26731H, this.f26760y);
                return;
            case 1:
                m14617a(canvas, this.f26731H, this.f26732I);
                return;
            case 2:
                m14616a(canvas, this.f26731H, this.f26732I, this.f26734K);
                return;
            case 3:
                m14605b(canvas, this.f26731H, this.f26732I);
                return;
            case 4:
                m14600c(canvas, this.f26731H, this.f26732I);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private void m14615a(Canvas canvas, int i, boolean z) {
        if (m14606b()) {
            Drawable drawable = z ? this.f26756u : this.f26755t;
            int i2 = -i;
            drawable.setBounds(i2, i2, i, i);
            drawable.draw(canvas);
            return;
        }
        this.f26727D.setColor(z ? this.f26748m : this.f26732I);
        this.f26727D.setAntiAlias(true);
        this.f26727D.setDither(true);
        this.f26727D.setStyle(Paint.Style.FILL);
        this.f26742S = new HeartShapePathController(this.f26749n, this.f26750o, this.f26751p, this.f26752q);
        canvas.drawPath(this.f26742S.m14585a(i), this.f26727D);
    }

    /* renamed from: b */
    private boolean m14606b() {
        return (this.f26756u == null || this.f26755t == null) ? false : true;
    }

    /* renamed from: a */
    private void m14617a(Canvas canvas, int i, int i2) {
        this.f26727D.setColor(i2);
        this.f26727D.setAntiAlias(true);
        this.f26727D.setStyle(Paint.Style.FILL);
        canvas.drawCircle(0.0f, 0.0f, i, this.f26727D);
    }

    /* renamed from: a */
    private void m14616a(Canvas canvas, int i, int i2, float f) {
        this.f26727D.setColor(this.f26758w);
        this.f26727D.setAntiAlias(true);
        this.f26727D.setStyle(Paint.Style.STROKE);
        this.f26727D.setStrokeWidth(this.f26744i * f26724z * f);
        float f2 = -i;
        float f3 = i;
        canvas.drawArc(new RectF(f2, f2, f3, f3), 0.0f, 360.0f, false, this.f26727D);
    }

    /* renamed from: b */
    private void m14605b(Canvas canvas, int i, int i2) {
        this.f26740Q = this.f26744i / this.f26754s;
        this.f26727D.setColor(this.f26758w);
        this.f26727D.setAntiAlias(true);
        float f = this.f26734K;
        float f2 = this.f26744i * f26724z * (1.0f - f > 1.0f ? 1.0f : 1.0f - f) * 0.2f;
        this.f26727D.setStrokeWidth(f2);
        this.f26727D.setStyle(Paint.Style.STROKE);
        if (this.f26734K <= 1.0f) {
            float f3 = -i;
            float f4 = i;
            canvas.drawArc(new RectF(f3, f3, f4, f4), 0.0f, 360.0f, false, this.f26727D);
        }
        float f5 = i;
        float f6 = this.f26740Q;
        float f7 = (f5 - (f2 / f26724z)) + f6;
        double d = 0.0d;
        double d2 = -0.15707963267948966d;
        float f8 = this.f26735L;
        float f9 = this.f26744i;
        if (f8 <= (f26715A * f9) / f26724z) {
            this.f26737N += f6 / 17.0f;
            this.f26738O += f6 / 14.0f;
            this.f26736M = (f5 - ((f9 / 12.0f) / f26724z)) + this.f26737N;
            this.f26735L = f7 + this.f26738O;
        }
        this.f26727D.setStyle(Paint.Style.FILL);
        for (int i3 = 0; i3 < 7; i3++) {
            canvas.drawCircle((float) (this.f26736M * Math.sin(d)), (float) (this.f26736M * Math.cos(d)), this.f26740Q, this.f26727D);
            d += 0.8975979010256552d;
            canvas.drawCircle((float) (this.f26735L * Math.sin(d2)), (float) (this.f26735L * Math.cos(d2)), this.f26740Q, this.f26727D);
            d2 += 0.8975979010256552d;
        }
        float f10 = this.f26744i;
        int i4 = this.f26753r;
        this.f26731H = (int) ((f10 / i4) + (((((i4 * 2) - 2) * f10) * this.f26734K) / i4));
        m14615a(canvas, this.f26731H, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e A[LOOP:0: B:20:0x0099->B:22:0x009e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e1 A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m14600c(android.graphics.Canvas r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jaren.lib.view.LikeView.m14600c(android.graphics.Canvas, int, int):void");
    }

    /* renamed from: c */
    private void m14601c() {
        int length = this.f26757v.length;
        for (int i = 0; i < length; i++) {
            int nextInt = this.f26743T.nextInt(length);
            int[] iArr = this.f26757v;
            int i2 = iArr[i];
            iArr[i] = iArr[nextInt];
            iArr[nextInt] = i2;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f26725B = i / 2;
        this.f26726C = i2 / 2;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        float f = this.f26744i;
        float f2 = f * f26715A;
        float f3 = this.f26740Q;
        setMeasuredDimension((int) (f2 + (f3 * f26724z)), (int) ((f * f26715A) + (f3 * f26724z)));
    }

    /* renamed from: d */
    private void m14597d() {
        m14593f();
        if (this.f26759x) {
            m14601c();
        }
        if (this.f26728E == null) {
            this.f26728E = ValueAnimator.ofInt(0, 1200);
            this.f26728E.setDuration(this.f26745j);
            this.f26728E.setInterpolator(new LinearInterpolator());
        }
        if (this.f26730G == null) {
            this.f26730G = new C4716a();
            this.f26728E.addUpdateListener(this.f26730G);
        }
        this.f26728E.start();
    }

    /* renamed from: e */
    private void m14595e() {
        if (this.f26741R == null) {
            this.f26741R = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.8f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.8f, 1.0f)).setDuration(this.f26746k);
            this.f26741R.setInterpolator(new OvershootInterpolator());
        }
        this.f26741R.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.jaren.lib.view.LikeView$a */
    /* loaded from: classes2.dex */
    public class C4716a implements ValueAnimator.AnimatorUpdateListener {
        private C4716a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (intValue == 0) {
                if (LikeView.this.f26729F == null || !LikeView.this.f26729F.isRunning()) {
                    LikeView likeView = LikeView.this;
                    likeView.f26729F = likeView.m14607a(likeView.f26747l, -571543, LikeView.this.f26748m);
                    LikeView.this.f26729F.setDuration((LikeView.this.f26745j * 28) / 120);
                    LikeView.this.f26729F.setInterpolator(new LinearInterpolator());
                    LikeView.this.f26729F.start();
                }
            } else if (intValue <= 100) {
                float a = LikeView.this.m14620a(0.0f, 100.0f, intValue);
                LikeView likeView2 = LikeView.this;
                likeView2.f26731H = (int) (likeView2.f26744i - (LikeView.this.f26744i * a));
                if (LikeView.this.f26729F != null && LikeView.this.f26729F.isRunning()) {
                    LikeView likeView3 = LikeView.this;
                    likeView3.f26732I = ((Integer) likeView3.f26729F.getAnimatedValue()).intValue();
                }
                LikeView.this.f26733J = 0;
                LikeView.this.invalidate();
            } else if (intValue <= 280) {
                float a2 = LikeView.this.m14620a(100.0f, 340.0f, intValue);
                LikeView likeView4 = LikeView.this;
                likeView4.f26731H = (int) (likeView4.f26744i * LikeView.f26724z * a2);
                if (LikeView.this.f26729F != null && LikeView.this.f26729F.isRunning()) {
                    LikeView likeView5 = LikeView.this;
                    likeView5.f26732I = ((Integer) likeView5.f26729F.getAnimatedValue()).intValue();
                }
                LikeView.this.f26733J = 1;
                LikeView.this.invalidate();
            } else if (intValue <= 340) {
                float a3 = LikeView.this.m14620a(100.0f, 340.0f, intValue);
                LikeView likeView6 = LikeView.this;
                float f = 1.0f;
                float f2 = (1.0f - a3) + 0.2f;
                if (f2 <= 1.0f) {
                    f = f2;
                }
                likeView6.f26734K = f;
                LikeView likeView7 = LikeView.this;
                likeView7.f26731H = (int) (likeView7.f26744i * LikeView.f26724z * a3);
                if (LikeView.this.f26729F != null && LikeView.this.f26729F.isRunning()) {
                    LikeView likeView8 = LikeView.this;
                    likeView8.f26732I = ((Integer) likeView8.f26729F.getAnimatedValue()).intValue();
                }
                LikeView.this.f26733J = 2;
                LikeView.this.invalidate();
            } else if (intValue <= 480) {
                LikeView.this.f26734K = LikeView.this.m14620a(340.0f, 480.0f, intValue);
                LikeView likeView9 = LikeView.this;
                likeView9.f26731H = (int) (likeView9.f26744i * LikeView.f26724z);
                LikeView.this.f26733J = 3;
                LikeView.this.invalidate();
            } else if (intValue <= 1200) {
                LikeView.this.f26734K = LikeView.this.m14620a(480.0f, 1200.0f, intValue);
                LikeView.this.f26733J = 4;
                LikeView.this.invalidate();
                if (intValue == 1200) {
                    LikeView.this.f26728E.cancel();
                    if (!LikeView.this.f26760y) {
                        LikeView.this.m14591g();
                    }
                }
            }
        }
    }

    /* renamed from: f */
    private void m14593f() {
        this.f26734K = 0.0f;
        this.f26731H = 0;
        this.f26739P = false;
        this.f26736M = 0.0f;
        this.f26735L = 0.0f;
        this.f26737N = 0.0f;
        this.f26738O = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ValueAnimator m14607a(int... iArr) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iArr);
        valueAnimator.setEvaluator(C4717a.m14586a());
        return valueAnimator;
    }

    /* renamed from: a */
    private float m14619a(int i) {
        return TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    private void m14608a(boolean z) {
        this.f26760y = z;
        if (z) {
            m14589h();
            m14597d();
        } else if (!m14587i()) {
            m14591g();
            m14595e();
        }
    }

    /* renamed from: b */
    private void m14602b(boolean z) {
        this.f26760y = z;
        m14589h();
        if (z) {
            this.f26732I = this.f26748m;
            this.f26731H = (int) this.f26744i;
            this.f26733J = 0;
            invalidate();
            return;
        }
        m14591g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m14591g() {
        this.f26732I = this.f26747l;
        this.f26731H = (int) this.f26744i;
        this.f26733J = 0;
        invalidate();
    }

    /* renamed from: h */
    private void m14589h() {
        if (m14587i()) {
            this.f26728E.cancel();
        }
    }

    /* renamed from: i */
    private boolean m14587i() {
        ValueAnimator valueAnimator = this.f26728E;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m14618a(this.f26728E);
        m14618a(this.f26729F);
        m14618a(this.f26741R);
    }

    /* renamed from: a */
    private void m14618a(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.end();
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        m14608a(z);
    }

    public void setCheckedWithoutAnimator(boolean z) {
        m14602b(z);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        m14608a(!this.f26760y);
    }

    /* renamed from: a */
    public void m14621a() {
        m14602b(!this.f26760y);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f26760y;
    }

    public void setDefaultColor(int i) {
        this.f26747l = i;
    }

    public void setCheckedColor(int i) {
        this.f26748m = i;
    }

    public void setUnSelectCycleTime(int i) {
        this.f26746k = i;
    }

    public void setLrGroupCRatio(float f) {
        this.f26749n = f;
    }

    public void setLrGroupBRatio(float f) {
        this.f26750o = f;
    }

    public void setBGroupACRatio(float f) {
        this.f26751p = f;
    }

    public void setTGroupBRatio(float f) {
        this.f26752q = f;
    }

    public void setDefaultIcon(Drawable drawable) {
        this.f26755t = drawable;
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f26756u = drawable;
    }

    public void setRadius(float f) {
        this.f26744i = f;
    }

    public void setCycleTime(int i) {
        this.f26745j = i;
    }

    public void setInnerShapeScale(int i) {
        this.f26753r = i;
    }

    public void setDotSizeScale(int i) {
        this.f26754s = i;
    }

    public void setDotColors(int[] iArr) {
        if (iArr.length == f26721f.length) {
            this.f26757v = iArr;
            return;
        }
        throw new IllegalArgumentException("length of dotColors should be " + f26721f.length);
    }

    public void setRingColor(int i) {
        this.f26758w = i;
    }

    public void setAllowRandomDotColor(boolean z) {
        this.f26759x = z;
    }
}
