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

    /* renamed from: b */
    public int f21247b;

    /* renamed from: c */
    public Rect f21248c;

    /* renamed from: d */
    public Paint f21249d;

    /* renamed from: e */
    public ValueAnimator f21250e;

    /* renamed from: f */
    public Bitmap f21251f;

    /* renamed from: g */
    public Bitmap f21252g;

    /* renamed from: h */
    public Canvas f21253h;

    /* renamed from: i */
    public boolean f21254i;

    /* renamed from: j */
    public boolean f21255j;

    /* renamed from: k */
    public boolean f21256k;

    /* renamed from: l */
    public int f21257l;

    /* renamed from: m */
    public int f21258m;

    /* renamed from: n */
    public int f21259n;

    /* renamed from: o */
    public float f21260o;

    /* renamed from: p */
    public float f21261p;

    /* renamed from: q */
    public ViewTreeObserver.OnPreDrawListener f21262q;

    /* renamed from: io.supercharge.shimmerlayout.ShimmerLayout$a */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnPreDrawListenerC6356a implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserver$OnPreDrawListenerC6356a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ShimmerLayout.this.m84g();
            return true;
        }
    }

    /* renamed from: io.supercharge.shimmerlayout.ShimmerLayout$b */
    /* loaded from: classes2.dex */
    public class C6357b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public final /* synthetic */ int f21264b;

        /* renamed from: c */
        public final /* synthetic */ int f21265c;

        public C6357b(int i, int i2) {
            this.f21264b = i;
            this.f21265c = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShimmerLayout.this.f21247b = this.f21264b + ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (ShimmerLayout.this.f21247b + this.f21265c >= 0) {
                ShimmerLayout.this.invalidate();
            }
        }
    }

    public ShimmerLayout(Context context) {
        this(context, null);
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (r1 / 2.0f), (r1 / 2.0f) + 0.5f, 1.0f};
        float f = this.f21261p;
        return fArr;
    }

    private Bitmap getMaskBitmap() {
        if (this.f21252g == null) {
            this.f21252g = m95a(this.f21248c.width(), getHeight());
        }
        return this.f21252g;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.f21250e;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f21248c == null) {
            this.f21248c = m97a();
        }
        int width = getWidth();
        int i = getWidth() > this.f21248c.width() ? -width : -this.f21248c.width();
        int width2 = this.f21248c.width();
        int i2 = width - i;
        this.f21250e = this.f21254i ? ValueAnimator.ofInt(i2, 0) : ValueAnimator.ofInt(0, i2);
        this.f21250e.setDuration(this.f21257l);
        this.f21250e.setRepeatCount(-1);
        this.f21250e.addUpdateListener(new C6357b(i, width2));
        return this.f21250e;
    }

    /* renamed from: b */
    public final void m89b(Canvas canvas) {
        m88c();
        canvas.save();
        canvas.translate(this.f21247b, 0.0f);
        Rect rect = this.f21248c;
        canvas.drawRect(rect.left, 0.0f, rect.width(), this.f21248c.height(), this.f21249d);
        canvas.restore();
    }

    /* renamed from: c */
    public final void m88c() {
        if (this.f21249d == null) {
            int b = m90b(this.f21258m);
            float width = (getWidth() / 2) * this.f21260o;
            float height = this.f21259n >= 0 ? getHeight() : 0.0f;
            int i = this.f21258m;
            LinearGradient linearGradient = new LinearGradient(0.0f, height, ((float) Math.cos(Math.toRadians(this.f21259n))) * width, height + (((float) Math.sin(Math.toRadians(this.f21259n))) * width), new int[]{b, i, i, b}, getGradientColorDistribution(), Shader.TileMode.CLAMP);
            Bitmap bitmap = this.f21251f;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            ComposeShader composeShader = new ComposeShader(linearGradient, new BitmapShader(bitmap, tileMode, tileMode), PorterDuff.Mode.DST_IN);
            this.f21249d = new Paint();
            this.f21249d.setAntiAlias(true);
            this.f21249d.setDither(true);
            this.f21249d.setFilterBitmap(true);
            this.f21249d.setShader(composeShader);
        }
    }

    /* renamed from: d */
    public final void m87d() {
        this.f21253h = null;
        Bitmap bitmap = this.f21252g;
        if (bitmap != null) {
            bitmap.recycle();
            this.f21252g = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.f21255j || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            m94a(canvas);
        }
    }

    /* renamed from: e */
    public final void m86e() {
        if (this.f21255j) {
            m85f();
            m84g();
        }
    }

    /* renamed from: f */
    public final void m85f() {
        ValueAnimator valueAnimator = this.f21250e;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f21250e.removeAllUpdateListeners();
        }
        this.f21250e = null;
        this.f21249d = null;
        this.f21255j = false;
        m87d();
    }

    /* renamed from: g */
    public void m84g() {
        if (!this.f21255j) {
            if (getWidth() == 0) {
                this.f21262q = new ViewTreeObserver$OnPreDrawListenerC6356a();
                getViewTreeObserver().addOnPreDrawListener(this.f21262q);
                return;
            }
            getShimmerAnimation().start();
            this.f21255j = true;
        }
    }

    /* renamed from: h */
    public void m83h() {
        if (this.f21262q != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f21262q);
        }
        m85f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m85f();
        super.onDetachedFromWindow();
    }

    public void setAnimationReversed(boolean z) {
        this.f21254i = z;
        m86e();
    }

    public void setGradientCenterColorWidth(float f) {
        if (f <= 0.0f || 1.0f <= f) {
            throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
        }
        this.f21261p = f;
        m86e();
    }

    public void setMaskWidth(float f) {
        if (f <= 0.0f || 1.0f < f) {
            throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
        }
        this.f21260o = f;
        m86e();
    }

    public void setShimmerAngle(int i) {
        if (i < -45 || 45 < i) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
        }
        this.f21259n = i;
        m86e();
    }

    public void setShimmerAnimationDuration(int i) {
        this.f21257l = i;
        m86e();
    }

    public void setShimmerColor(int i) {
        this.f21258m = i;
        m86e();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            m83h();
        } else if (this.f21256k) {
            m84g();
        }
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Finally extract failed */
    public ShimmerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.ShimmerLayout, 0, 0);
        try {
            this.f21259n = obtainStyledAttributes.getInteger(R$styleable.ShimmerLayout_shimmer_angle, 20);
            this.f21257l = obtainStyledAttributes.getInteger(R$styleable.ShimmerLayout_shimmer_animation_duration, 1500);
            this.f21258m = obtainStyledAttributes.getColor(R$styleable.ShimmerLayout_shimmer_color, m96a(R$color.shimmer_color));
            this.f21256k = obtainStyledAttributes.getBoolean(R$styleable.ShimmerLayout_shimmer_auto_start, false);
            this.f21260o = obtainStyledAttributes.getFloat(R$styleable.ShimmerLayout_shimmer_mask_width, 0.5f);
            this.f21261p = obtainStyledAttributes.getFloat(R$styleable.ShimmerLayout_shimmer_gradient_center_color_width, 0.1f);
            this.f21254i = obtainStyledAttributes.getBoolean(R$styleable.ShimmerLayout_shimmer_reverse_animation, false);
            obtainStyledAttributes.recycle();
            setMaskWidth(this.f21260o);
            setGradientCenterColorWidth(this.f21261p);
            setShimmerAngle(this.f21259n);
            if (this.f21256k && getVisibility() == 0) {
                m84g();
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: a */
    public final void m94a(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f21251f = getMaskBitmap();
        Bitmap bitmap = this.f21251f;
        if (bitmap != null) {
            if (this.f21253h == null) {
                this.f21253h = new Canvas(bitmap);
            }
            this.f21253h.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f21253h.save();
            this.f21253h.translate(-this.f21247b, 0.0f);
            super.dispatchDraw(this.f21253h);
            this.f21253h.restore();
            m89b(canvas);
            this.f21251f = null;
        }
    }

    /* renamed from: b */
    public final int m90b(int i) {
        return Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* renamed from: b */
    public final int m91b() {
        double width = (getWidth() / 2) * this.f21260o;
        double cos = Math.cos(Math.toRadians(Math.abs(this.f21259n)));
        Double.isNaN(width);
        double d = width / cos;
        double height = getHeight();
        double tan = Math.tan(Math.toRadians(Math.abs(this.f21259n)));
        Double.isNaN(height);
        return (int) (d + (height * tan));
    }

    /* renamed from: a */
    public final Bitmap m95a(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    /* renamed from: a */
    public final int m96a(int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return getContext().getColor(i);
        }
        return getResources().getColor(i);
    }

    /* renamed from: a */
    public final Rect m97a() {
        return new Rect(0, 0, m91b(), getHeight());
    }
}
