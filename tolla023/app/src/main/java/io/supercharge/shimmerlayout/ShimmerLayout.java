package io.supercharge.shimmerlayout;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class ShimmerLayout extends FrameLayout {

    /* renamed from: a */
    private int f31171a;

    /* renamed from: b */
    private Rect f31172b;

    /* renamed from: c */
    private Paint f31173c;

    /* renamed from: d */
    private ValueAnimator f31174d;

    /* renamed from: e */
    private Bitmap f31175e;

    /* renamed from: f */
    private Bitmap f31176f;

    /* renamed from: g */
    private Canvas f31177g;

    /* renamed from: h */
    private boolean f31178h;

    /* renamed from: i */
    private boolean f31179i;

    /* renamed from: j */
    private boolean f31180j;

    /* renamed from: k */
    private int f31181k;

    /* renamed from: l */
    private int f31182l;

    /* renamed from: m */
    private int f31183m;

    /* renamed from: n */
    private float f31184n;

    /* renamed from: o */
    private float f31185o;

    /* renamed from: p */
    private ViewTreeObserver.OnPreDrawListener f31186p;

    /* renamed from: io.supercharge.shimmerlayout.ShimmerLayout$a */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnPreDrawListenerC7977a implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC7977a() {
            ShimmerLayout.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ShimmerLayout.this.m502n();
            return true;
        }
    }

    /* renamed from: io.supercharge.shimmerlayout.ShimmerLayout$b */
    /* loaded from: classes2.dex */
    public class C7978b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f31188a;

        /* renamed from: b */
        final /* synthetic */ int f31189b;

        C7978b(int i, int i2) {
            ShimmerLayout.this = r1;
            this.f31188a = i;
            this.f31189b = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShimmerLayout.this.f31171a = this.f31188a + ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (ShimmerLayout.this.f31171a + this.f31189b >= 0) {
                ShimmerLayout.this.invalidate();
            }
        }
    }

    public ShimmerLayout(Context context) {
        this(context, null);
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C7980b.f31192a, 0, 0);
        try {
            this.f31183m = obtainStyledAttributes.getInteger(C7980b.f31193b, 20);
            this.f31181k = obtainStyledAttributes.getInteger(C7980b.f31194c, 1500);
            this.f31182l = obtainStyledAttributes.getColor(C7980b.f31196e, m507i(C7979a.f31191a));
            this.f31180j = obtainStyledAttributes.getBoolean(C7980b.f31195d, false);
            this.f31184n = obtainStyledAttributes.getFloat(C7980b.f31198g, 0.5f);
            this.f31185o = obtainStyledAttributes.getFloat(C7980b.f31197f, 0.1f);
            this.f31178h = obtainStyledAttributes.getBoolean(C7980b.f31199h, false);
            obtainStyledAttributes.recycle();
            setMaskWidth(this.f31184n);
            setGradientCenterColorWidth(this.f31185o);
            setShimmerAngle(this.f31183m);
            if (!this.f31180j || getVisibility() != 0) {
                return;
            }
            m502n();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    private Rect m513c() {
        return new Rect(0, 0, m512d(), getHeight());
    }

    /* renamed from: d */
    private int m512d() {
        return (int) ((((getWidth() / 2) * this.f31184n) / Math.cos(Math.toRadians(Math.abs(this.f31183m)))) + (getHeight() * Math.tan(Math.toRadians(Math.abs(this.f31183m)))));
    }

    /* renamed from: e */
    private Bitmap m511e(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    /* renamed from: f */
    private void m510f() {
        if (this.f31173c != null) {
            return;
        }
        int m506j = m506j(this.f31182l);
        float width = (getWidth() / 2) * this.f31184n;
        float height = this.f31183m >= 0 ? getHeight() : 0.0f;
        int i = this.f31182l;
        LinearGradient linearGradient = new LinearGradient(0.0f, height, ((float) Math.cos(Math.toRadians(this.f31183m))) * width, height + (((float) Math.sin(Math.toRadians(this.f31183m))) * width), new int[]{m506j, i, i, m506j}, getGradientColorDistribution(), Shader.TileMode.CLAMP);
        Bitmap bitmap = this.f31175e;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        ComposeShader composeShader = new ComposeShader(linearGradient, new BitmapShader(bitmap, tileMode, tileMode), PorterDuff.Mode.DST_IN);
        Paint paint = new Paint();
        this.f31173c = paint;
        paint.setAntiAlias(true);
        this.f31173c.setDither(true);
        this.f31173c.setFilterBitmap(true);
        this.f31173c.setShader(composeShader);
    }

    /* renamed from: g */
    private void m509g(Canvas canvas) {
        super.dispatchDraw(canvas);
        Bitmap maskBitmap = getMaskBitmap();
        this.f31175e = maskBitmap;
        if (maskBitmap == null) {
            return;
        }
        if (this.f31177g == null) {
            this.f31177g = new Canvas(this.f31175e);
        }
        this.f31177g.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f31177g.save();
        this.f31177g.translate(-this.f31171a, 0.0f);
        super.dispatchDraw(this.f31177g);
        this.f31177g.restore();
        m508h(canvas);
        this.f31175e = null;
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (r1 / 2.0f), (r1 / 2.0f) + 0.5f, 1.0f};
        float f = this.f31185o;
        return fArr;
    }

    private Bitmap getMaskBitmap() {
        if (this.f31176f == null) {
            this.f31176f = m511e(this.f31172b.width(), getHeight());
        }
        return this.f31176f;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.f31174d;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f31172b == null) {
            this.f31172b = m513c();
        }
        int width = getWidth();
        int i = getWidth() > this.f31172b.width() ? -width : -this.f31172b.width();
        int width2 = this.f31172b.width();
        int i2 = width - i;
        ValueAnimator ofInt = this.f31178h ? ValueAnimator.ofInt(i2, 0) : ValueAnimator.ofInt(0, i2);
        this.f31174d = ofInt;
        ofInt.setDuration(this.f31181k);
        this.f31174d.setRepeatCount(-1);
        this.f31174d.addUpdateListener(new C7978b(i, width2));
        return this.f31174d;
    }

    /* renamed from: h */
    private void m508h(Canvas canvas) {
        m510f();
        canvas.save();
        canvas.translate(this.f31171a, 0.0f);
        Rect rect = this.f31172b;
        canvas.drawRect(rect.left, 0.0f, rect.width(), this.f31172b.height(), this.f31173c);
        canvas.restore();
    }

    /* renamed from: i */
    private int m507i(int i) {
        return Build.VERSION.SDK_INT >= 23 ? getContext().getColor(i) : getResources().getColor(i);
    }

    /* renamed from: j */
    private int m506j(int i) {
        return Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* renamed from: k */
    private void m505k() {
        this.f31177g = null;
        Bitmap bitmap = this.f31176f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f31176f = null;
        }
    }

    /* renamed from: l */
    private void m504l() {
        if (this.f31179i) {
            m503m();
            m502n();
        }
    }

    /* renamed from: m */
    private void m503m() {
        ValueAnimator valueAnimator = this.f31174d;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f31174d.removeAllUpdateListeners();
        }
        this.f31174d = null;
        this.f31173c = null;
        this.f31179i = false;
        m505k();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (!this.f31179i || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            m509g(canvas);
        }
    }

    /* renamed from: n */
    public void m502n() {
        if (this.f31179i) {
            return;
        }
        if (getWidth() == 0) {
            this.f31186p = new ViewTreeObserver$OnPreDrawListenerC7977a();
            getViewTreeObserver().addOnPreDrawListener(this.f31186p);
            return;
        }
        getShimmerAnimation().start();
        this.f31179i = true;
    }

    /* renamed from: o */
    public void m501o() {
        if (this.f31186p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f31186p);
        }
        m503m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m503m();
        super.onDetachedFromWindow();
    }

    public void setAnimationReversed(boolean z) {
        this.f31178h = z;
        m504l();
    }

    public void setGradientCenterColorWidth(float f) {
        if (f <= 0.0f || 1.0f <= f) {
            throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
        }
        this.f31185o = f;
        m504l();
    }

    public void setMaskWidth(float f) {
        if (f <= 0.0f || 1.0f < f) {
            throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
        }
        this.f31184n = f;
        m504l();
    }

    public void setShimmerAngle(int i) {
        if (i < -45 || 45 < i) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
        }
        this.f31183m = i;
        m504l();
    }

    public void setShimmerAnimationDuration(int i) {
        this.f31181k = i;
        m504l();
    }

    public void setShimmerColor(int i) {
        this.f31182l = i;
        m504l();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            m501o();
        } else if (!this.f31180j) {
        } else {
            m502n();
        }
    }
}
