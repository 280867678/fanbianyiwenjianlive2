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
import com.jaren.lib.C4321R;
import java.util.Random;

/* loaded from: classes.dex */
public class LikeView extends View implements Checkable {

    /* renamed from: A */
    private static final float f24531A = 5.2f;

    /* renamed from: a */
    public static final int f24532a = -1754558;

    /* renamed from: b */
    public static final int f24533b = -10128249;

    /* renamed from: c */
    public static final int f24534c = -2196532;

    /* renamed from: d */
    public static final int f24535d = 2000;

    /* renamed from: e */
    public static final int f24536e = 200;

    /* renamed from: f */
    public static final int[] f24537f = {-2446854, -868533, -1852250, -13460755, -5117031, -9975379, -2200660};

    /* renamed from: g */
    public static final int f24538g = 6;

    /* renamed from: h */
    public static final int f24539h = 7;

    /* renamed from: z */
    private static final float f24540z = 2.0f;

    /* renamed from: B */
    private float f24541B;

    /* renamed from: C */
    private float f24542C;

    /* renamed from: D */
    private Paint f24543D;

    /* renamed from: E */
    private ValueAnimator f24544E;

    /* renamed from: F */
    private ValueAnimator f24545F;

    /* renamed from: G */
    private ValueAnimator.AnimatorUpdateListener f24546G;

    /* renamed from: H */
    private int f24547H;

    /* renamed from: I */
    private int f24548I;

    /* renamed from: J */
    private int f24549J;

    /* renamed from: K */
    private float f24550K;

    /* renamed from: L */
    private float f24551L;

    /* renamed from: M */
    private float f24552M;

    /* renamed from: N */
    private float f24553N;

    /* renamed from: O */
    private float f24554O;

    /* renamed from: P */
    private boolean f24555P;

    /* renamed from: Q */
    private float f24556Q;

    /* renamed from: R */
    private ObjectAnimator f24557R;

    /* renamed from: S */
    private HeartShapePathController f24558S;

    /* renamed from: T */
    private final Random f24559T;

    /* renamed from: i */
    private float f24560i;

    /* renamed from: j */
    private int f24561j;

    /* renamed from: k */
    private int f24562k;

    /* renamed from: l */
    private int f24563l;

    /* renamed from: m */
    private int f24564m;

    /* renamed from: n */
    private float f24565n;

    /* renamed from: o */
    private float f24566o;

    /* renamed from: p */
    private float f24567p;

    /* renamed from: q */
    private float f24568q;

    /* renamed from: r */
    private int f24569r;

    /* renamed from: s */
    private int f24570s;

    /* renamed from: t */
    private Drawable f24571t;

    /* renamed from: u */
    private Drawable f24572u;

    /* renamed from: v */
    private int[] f24573v;

    /* renamed from: w */
    private int f24574w;

    /* renamed from: x */
    private boolean f24575x;

    /* renamed from: y */
    private boolean f24576y;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public float m12244a(float f, float f2, float f3) {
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
        this.f24559T = new Random();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4321R.styleable.LikeView, i, 0);
        this.f24560i = obtainStyledAttributes.getDimension(C4321R.styleable.LikeView_cirRadius, m12243a(10));
        this.f24561j = obtainStyledAttributes.getInt(C4321R.styleable.LikeView_cycleTime, 2000);
        this.f24562k = obtainStyledAttributes.getInt(C4321R.styleable.LikeView_unSelectCycleTime, 200);
        this.f24563l = obtainStyledAttributes.getColor(C4321R.styleable.LikeView_defaultColor, f24533b);
        this.f24564m = obtainStyledAttributes.getColor(C4321R.styleable.LikeView_checkedColor, f24532a);
        this.f24574w = obtainStyledAttributes.getColor(C4321R.styleable.LikeView_ringColor, f24534c);
        this.f24565n = obtainStyledAttributes.getFloat(C4321R.styleable.LikeView_lrGroupCRatio, 0.92f);
        this.f24566o = obtainStyledAttributes.getFloat(C4321R.styleable.LikeView_lrGroupBRatio, 1.0f);
        this.f24567p = obtainStyledAttributes.getFloat(C4321R.styleable.LikeView_bGroupACRatio, 0.7f);
        this.f24568q = obtainStyledAttributes.getFloat(C4321R.styleable.LikeView_tGroupBRatio, 0.5f);
        this.f24569r = obtainStyledAttributes.getInteger(C4321R.styleable.LikeView_innerShapeScale, 6);
        this.f24570s = obtainStyledAttributes.getInteger(C4321R.styleable.LikeView_dotSizeScale, 7);
        this.f24575x = obtainStyledAttributes.getBoolean(C4321R.styleable.LikeView_allowRandomDotColor, true);
        if (obtainStyledAttributes.hasValue(C4321R.styleable.LikeView_defaultLikeIconRes)) {
            this.f24571t = obtainStyledAttributes.getDrawable(C4321R.styleable.LikeView_defaultLikeIconRes);
        }
        if (obtainStyledAttributes.hasValue(C4321R.styleable.LikeView_checkedLikeIconRes)) {
            this.f24572u = obtainStyledAttributes.getDrawable(C4321R.styleable.LikeView_checkedLikeIconRes);
        }
        obtainStyledAttributes.recycle();
        float f = this.f24560i;
        this.f24541B = f;
        this.f24542C = f;
        this.f24543D = new Paint();
        float f2 = this.f24560i;
        this.f24547H = (int) f2;
        this.f24548I = this.f24563l;
        this.f24556Q = f2 / this.f24570s;
        this.f24573v = f24537f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(this.f24541B, this.f24542C);
        switch (this.f24549J) {
            case 0:
                m12239a(canvas, this.f24547H, this.f24576y);
                return;
            case 1:
                m12241a(canvas, this.f24547H, this.f24548I);
                return;
            case 2:
                m12240a(canvas, this.f24547H, this.f24548I, this.f24550K);
                return;
            case 3:
                m12229b(canvas, this.f24547H, this.f24548I);
                return;
            case 4:
                m12224c(canvas, this.f24547H, this.f24548I);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    private void m12239a(Canvas canvas, int i, boolean z) {
        if (m12230b()) {
            Drawable drawable = z ? this.f24572u : this.f24571t;
            int i2 = -i;
            drawable.setBounds(i2, i2, i, i);
            drawable.draw(canvas);
            return;
        }
        this.f24543D.setColor(z ? this.f24564m : this.f24548I);
        this.f24543D.setAntiAlias(true);
        this.f24543D.setDither(true);
        this.f24543D.setStyle(Paint.Style.FILL);
        this.f24558S = new HeartShapePathController(this.f24565n, this.f24566o, this.f24567p, this.f24568q);
        canvas.drawPath(this.f24558S.m12209a(i), this.f24543D);
    }

    /* renamed from: b */
    private boolean m12230b() {
        return (this.f24572u == null || this.f24571t == null) ? false : true;
    }

    /* renamed from: a */
    private void m12241a(Canvas canvas, int i, int i2) {
        this.f24543D.setColor(i2);
        this.f24543D.setAntiAlias(true);
        this.f24543D.setStyle(Paint.Style.FILL);
        canvas.drawCircle(0.0f, 0.0f, i, this.f24543D);
    }

    /* renamed from: a */
    private void m12240a(Canvas canvas, int i, int i2, float f) {
        this.f24543D.setColor(this.f24574w);
        this.f24543D.setAntiAlias(true);
        this.f24543D.setStyle(Paint.Style.STROKE);
        this.f24543D.setStrokeWidth(this.f24560i * f24540z * f);
        float f2 = -i;
        float f3 = i;
        canvas.drawArc(new RectF(f2, f2, f3, f3), 0.0f, 360.0f, false, this.f24543D);
    }

    /* renamed from: b */
    private void m12229b(Canvas canvas, int i, int i2) {
        this.f24556Q = this.f24560i / this.f24570s;
        this.f24543D.setColor(this.f24574w);
        this.f24543D.setAntiAlias(true);
        float f = this.f24550K;
        float f2 = this.f24560i * f24540z * (1.0f - f > 1.0f ? 1.0f : 1.0f - f) * 0.2f;
        this.f24543D.setStrokeWidth(f2);
        this.f24543D.setStyle(Paint.Style.STROKE);
        if (this.f24550K <= 1.0f) {
            float f3 = -i;
            float f4 = i;
            canvas.drawArc(new RectF(f3, f3, f4, f4), 0.0f, 360.0f, false, this.f24543D);
        }
        float f5 = i;
        float f6 = this.f24556Q;
        float f7 = (f5 - (f2 / f24540z)) + f6;
        double d = 0.0d;
        double d2 = -0.15707963267948966d;
        float f8 = this.f24551L;
        float f9 = this.f24560i;
        if (f8 <= (f24531A * f9) / f24540z) {
            this.f24553N += f6 / 17.0f;
            this.f24554O += f6 / 14.0f;
            this.f24552M = (f5 - ((f9 / 12.0f) / f24540z)) + this.f24553N;
            this.f24551L = f7 + this.f24554O;
        }
        this.f24543D.setStyle(Paint.Style.FILL);
        for (int i3 = 0; i3 < 7; i3++) {
            canvas.drawCircle((float) (this.f24552M * Math.sin(d)), (float) (this.f24552M * Math.cos(d)), this.f24556Q, this.f24543D);
            d += 0.8975979010256552d;
            canvas.drawCircle((float) (this.f24551L * Math.sin(d2)), (float) (this.f24551L * Math.cos(d2)), this.f24556Q, this.f24543D);
            d2 += 0.8975979010256552d;
        }
        float f10 = this.f24560i;
        int i4 = this.f24569r;
        this.f24547H = (int) ((f10 / i4) + (((((i4 * 2) - 2) * f10) * this.f24550K) / i4));
        m12239a(canvas, this.f24547H, true);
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
    private void m12224c(android.graphics.Canvas r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jaren.lib.view.LikeView.m12224c(android.graphics.Canvas, int, int):void");
    }

    /* renamed from: c */
    private void m12225c() {
        int length = this.f24573v.length;
        for (int i = 0; i < length; i++) {
            int nextInt = this.f24559T.nextInt(length);
            int[] iArr = this.f24573v;
            int i2 = iArr[i];
            iArr[i] = iArr[nextInt];
            iArr[nextInt] = i2;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f24541B = i / 2;
        this.f24542C = i2 / 2;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        float f = this.f24560i;
        float f2 = f * f24531A;
        float f3 = this.f24556Q;
        setMeasuredDimension((int) (f2 + (f3 * f24540z)), (int) ((f * f24531A) + (f3 * f24540z)));
    }

    /* renamed from: d */
    private void m12221d() {
        m12217f();
        if (this.f24575x) {
            m12225c();
        }
        if (this.f24544E == null) {
            this.f24544E = ValueAnimator.ofInt(0, 1200);
            this.f24544E.setDuration(this.f24561j);
            this.f24544E.setInterpolator(new LinearInterpolator());
        }
        if (this.f24546G == null) {
            this.f24546G = new C4327a();
            this.f24544E.addUpdateListener(this.f24546G);
        }
        this.f24544E.start();
    }

    /* renamed from: e */
    private void m12219e() {
        if (this.f24557R == null) {
            this.f24557R = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.8f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.8f, 1.0f)).setDuration(this.f24562k);
            this.f24557R.setInterpolator(new OvershootInterpolator());
        }
        this.f24557R.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.jaren.lib.view.LikeView$a */
    /* loaded from: classes.dex */
    public class C4327a implements ValueAnimator.AnimatorUpdateListener {
        private C4327a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (intValue == 0) {
                if (LikeView.this.f24545F == null || !LikeView.this.f24545F.isRunning()) {
                    LikeView likeView = LikeView.this;
                    likeView.f24545F = likeView.m12231a(likeView.f24563l, -571543, LikeView.this.f24564m);
                    LikeView.this.f24545F.setDuration((LikeView.this.f24561j * 28) / 120);
                    LikeView.this.f24545F.setInterpolator(new LinearInterpolator());
                    LikeView.this.f24545F.start();
                }
            } else if (intValue <= 100) {
                float a = LikeView.this.m12244a(0.0f, 100.0f, intValue);
                LikeView likeView2 = LikeView.this;
                likeView2.f24547H = (int) (likeView2.f24560i - (LikeView.this.f24560i * a));
                if (LikeView.this.f24545F != null && LikeView.this.f24545F.isRunning()) {
                    LikeView likeView3 = LikeView.this;
                    likeView3.f24548I = ((Integer) likeView3.f24545F.getAnimatedValue()).intValue();
                }
                LikeView.this.f24549J = 0;
                LikeView.this.invalidate();
            } else if (intValue <= 280) {
                float a2 = LikeView.this.m12244a(100.0f, 340.0f, intValue);
                LikeView likeView4 = LikeView.this;
                likeView4.f24547H = (int) (likeView4.f24560i * LikeView.f24540z * a2);
                if (LikeView.this.f24545F != null && LikeView.this.f24545F.isRunning()) {
                    LikeView likeView5 = LikeView.this;
                    likeView5.f24548I = ((Integer) likeView5.f24545F.getAnimatedValue()).intValue();
                }
                LikeView.this.f24549J = 1;
                LikeView.this.invalidate();
            } else if (intValue <= 340) {
                float a3 = LikeView.this.m12244a(100.0f, 340.0f, intValue);
                LikeView likeView6 = LikeView.this;
                float f = 1.0f;
                float f2 = (1.0f - a3) + 0.2f;
                if (f2 <= 1.0f) {
                    f = f2;
                }
                likeView6.f24550K = f;
                LikeView likeView7 = LikeView.this;
                likeView7.f24547H = (int) (likeView7.f24560i * LikeView.f24540z * a3);
                if (LikeView.this.f24545F != null && LikeView.this.f24545F.isRunning()) {
                    LikeView likeView8 = LikeView.this;
                    likeView8.f24548I = ((Integer) likeView8.f24545F.getAnimatedValue()).intValue();
                }
                LikeView.this.f24549J = 2;
                LikeView.this.invalidate();
            } else if (intValue <= 480) {
                LikeView.this.f24550K = LikeView.this.m12244a(340.0f, 480.0f, intValue);
                LikeView likeView9 = LikeView.this;
                likeView9.f24547H = (int) (likeView9.f24560i * LikeView.f24540z);
                LikeView.this.f24549J = 3;
                LikeView.this.invalidate();
            } else if (intValue <= 1200) {
                LikeView.this.f24550K = LikeView.this.m12244a(480.0f, 1200.0f, intValue);
                LikeView.this.f24549J = 4;
                LikeView.this.invalidate();
                if (intValue == 1200) {
                    LikeView.this.f24544E.cancel();
                    if (!LikeView.this.f24576y) {
                        LikeView.this.m12215g();
                    }
                }
            }
        }
    }

    /* renamed from: f */
    private void m12217f() {
        this.f24550K = 0.0f;
        this.f24547H = 0;
        this.f24555P = false;
        this.f24552M = 0.0f;
        this.f24551L = 0.0f;
        this.f24553N = 0.0f;
        this.f24554O = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ValueAnimator m12231a(int... iArr) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iArr);
        valueAnimator.setEvaluator(C4328a.m12210a());
        return valueAnimator;
    }

    /* renamed from: a */
    private float m12243a(int i) {
        return TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    private void m12232a(boolean z) {
        this.f24576y = z;
        if (z) {
            m12213h();
            m12221d();
        } else if (!m12211i()) {
            m12215g();
            m12219e();
        }
    }

    /* renamed from: b */
    private void m12226b(boolean z) {
        this.f24576y = z;
        m12213h();
        if (z) {
            this.f24548I = this.f24564m;
            this.f24547H = (int) this.f24560i;
            this.f24549J = 0;
            invalidate();
            return;
        }
        m12215g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m12215g() {
        this.f24548I = this.f24563l;
        this.f24547H = (int) this.f24560i;
        this.f24549J = 0;
        invalidate();
    }

    /* renamed from: h */
    private void m12213h() {
        if (m12211i()) {
            this.f24544E.cancel();
        }
    }

    /* renamed from: i */
    private boolean m12211i() {
        ValueAnimator valueAnimator = this.f24544E;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m12242a(this.f24544E);
        m12242a(this.f24545F);
        m12242a(this.f24557R);
    }

    /* renamed from: a */
    private void m12242a(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.end();
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        m12232a(z);
    }

    public void setCheckedWithoutAnimator(boolean z) {
        m12226b(z);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        m12232a(!this.f24576y);
    }

    /* renamed from: a */
    public void m12245a() {
        m12226b(!this.f24576y);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f24576y;
    }

    public void setDefaultColor(int i) {
        this.f24563l = i;
    }

    public void setCheckedColor(int i) {
        this.f24564m = i;
    }

    public void setUnSelectCycleTime(int i) {
        this.f24562k = i;
    }

    public void setLrGroupCRatio(float f) {
        this.f24565n = f;
    }

    public void setLrGroupBRatio(float f) {
        this.f24566o = f;
    }

    public void setBGroupACRatio(float f) {
        this.f24567p = f;
    }

    public void setTGroupBRatio(float f) {
        this.f24568q = f;
    }

    public void setDefaultIcon(Drawable drawable) {
        this.f24571t = drawable;
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f24572u = drawable;
    }

    public void setRadius(float f) {
        this.f24560i = f;
    }

    public void setCycleTime(int i) {
        this.f24561j = i;
    }

    public void setInnerShapeScale(int i) {
        this.f24569r = i;
    }

    public void setDotSizeScale(int i) {
        this.f24570s = i;
    }

    public void setDotColors(int[] iArr) {
        if (iArr.length == f24537f.length) {
            this.f24573v = iArr;
            return;
        }
        throw new IllegalArgumentException("length of dotColors should be " + f24537f.length);
    }

    public void setRingColor(int i) {
        this.f24574w = i;
    }

    public void setAllowRandomDotColor(boolean z) {
        this.f24575x = z;
    }
}
