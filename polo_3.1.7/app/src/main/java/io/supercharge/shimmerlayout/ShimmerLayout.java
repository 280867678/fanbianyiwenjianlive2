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

    /* renamed from: b  reason: collision with root package name */
    public int f14929b;

    /* renamed from: c  reason: collision with root package name */
    public Rect f14930c;

    /* renamed from: d  reason: collision with root package name */
    public Paint f14931d;

    /* renamed from: e  reason: collision with root package name */
    public ValueAnimator f14932e;

    /* renamed from: f  reason: collision with root package name */
    public Bitmap f14933f;

    /* renamed from: g  reason: collision with root package name */
    public Bitmap f14934g;

    /* renamed from: h  reason: collision with root package name */
    public Canvas f14935h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f14936i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public float o;
    public float p;
    public ViewTreeObserver.OnPreDrawListener q;

    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ShimmerLayout.this.g();
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f14938b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f14939c;

        public b(int i2, int i3) {
            this.f14938b = i2;
            this.f14939c = i3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShimmerLayout.this.f14929b = this.f14938b + ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (ShimmerLayout.this.f14929b + this.f14939c >= 0) {
                ShimmerLayout.this.invalidate();
            }
        }
    }

    public ShimmerLayout(Context context) {
        this(context, null);
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (r1 / 2.0f), (r1 / 2.0f) + 0.5f, 1.0f};
        float f2 = this.p;
        return fArr;
    }

    private Bitmap getMaskBitmap() {
        if (this.f14934g == null) {
            this.f14934g = a(this.f14930c.width(), getHeight());
        }
        return this.f14934g;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.f14932e;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f14930c == null) {
            this.f14930c = a();
        }
        int width = getWidth();
        int i2 = getWidth() > this.f14930c.width() ? -width : -this.f14930c.width();
        int width2 = this.f14930c.width();
        int i3 = width - i2;
        this.f14932e = this.f14936i ? ValueAnimator.ofInt(i3, 0) : ValueAnimator.ofInt(0, i3);
        this.f14932e.setDuration(this.l);
        this.f14932e.setRepeatCount(-1);
        this.f14932e.addUpdateListener(new b(i2, width2));
        return this.f14932e;
    }

    public final void b(Canvas canvas) {
        c();
        canvas.save();
        canvas.translate(this.f14929b, 0.0f);
        Rect rect = this.f14930c;
        canvas.drawRect(rect.left, 0.0f, rect.width(), this.f14930c.height(), this.f14931d);
        canvas.restore();
    }

    public final void c() {
        if (this.f14931d == null) {
            int b2 = b(this.m);
            float width = (getWidth() / 2) * this.o;
            float height = this.n >= 0 ? getHeight() : 0.0f;
            int i2 = this.m;
            LinearGradient linearGradient = new LinearGradient(0.0f, height, ((float) Math.cos(Math.toRadians(this.n))) * width, height + (((float) Math.sin(Math.toRadians(this.n))) * width), new int[]{b2, i2, i2, b2}, getGradientColorDistribution(), Shader.TileMode.CLAMP);
            Bitmap bitmap = this.f14933f;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            ComposeShader composeShader = new ComposeShader(linearGradient, new BitmapShader(bitmap, tileMode, tileMode), PorterDuff.Mode.DST_IN);
            this.f14931d = new Paint();
            this.f14931d.setAntiAlias(true);
            this.f14931d.setDither(true);
            this.f14931d.setFilterBitmap(true);
            this.f14931d.setShader(composeShader);
        }
    }

    public final void d() {
        this.f14935h = null;
        Bitmap bitmap = this.f14934g;
        if (bitmap != null) {
            bitmap.recycle();
            this.f14934g = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.j || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            a(canvas);
        }
    }

    public final void e() {
        if (this.j) {
            f();
            g();
        }
    }

    public final void f() {
        ValueAnimator valueAnimator = this.f14932e;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f14932e.removeAllUpdateListeners();
        }
        this.f14932e = null;
        this.f14931d = null;
        this.j = false;
        d();
    }

    public void g() {
        if (!this.j) {
            if (getWidth() == 0) {
                this.q = new a();
                getViewTreeObserver().addOnPreDrawListener(this.q);
                return;
            }
            getShimmerAnimation().start();
            this.j = true;
        }
    }

    public void h() {
        if (this.q != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.q);
        }
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        f();
        super.onDetachedFromWindow();
    }

    public void setAnimationReversed(boolean z) {
        this.f14936i = z;
        e();
    }

    public void setGradientCenterColorWidth(float f2) {
        if (f2 <= 0.0f || 1.0f <= f2) {
            throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
        }
        this.p = f2;
        e();
    }

    public void setMaskWidth(float f2) {
        if (f2 <= 0.0f || 1.0f < f2) {
            throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
        }
        this.o = f2;
        e();
    }

    public void setShimmerAngle(int i2) {
        if (i2 < -45 || 45 < i2) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
        }
        this.n = i2;
        e();
    }

    public void setShimmerAnimationDuration(int i2) {
        this.l = i2;
        e();
    }

    public void setShimmerColor(int i2) {
        this.m = i2;
        e();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 != 0) {
            h();
        } else if (this.k) {
            g();
        }
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Finally extract failed */
    public ShimmerLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.ShimmerLayout, 0, 0);
        try {
            this.n = obtainStyledAttributes.getInteger(R$styleable.ShimmerLayout_shimmer_angle, 20);
            this.l = obtainStyledAttributes.getInteger(R$styleable.ShimmerLayout_shimmer_animation_duration, 1500);
            this.m = obtainStyledAttributes.getColor(R$styleable.ShimmerLayout_shimmer_color, a(R$color.shimmer_color));
            this.k = obtainStyledAttributes.getBoolean(R$styleable.ShimmerLayout_shimmer_auto_start, false);
            this.o = obtainStyledAttributes.getFloat(R$styleable.ShimmerLayout_shimmer_mask_width, 0.5f);
            this.p = obtainStyledAttributes.getFloat(R$styleable.ShimmerLayout_shimmer_gradient_center_color_width, 0.1f);
            this.f14936i = obtainStyledAttributes.getBoolean(R$styleable.ShimmerLayout_shimmer_reverse_animation, false);
            obtainStyledAttributes.recycle();
            setMaskWidth(this.o);
            setGradientCenterColorWidth(this.p);
            setShimmerAngle(this.n);
            if (this.k && getVisibility() == 0) {
                g();
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f14933f = getMaskBitmap();
        Bitmap bitmap = this.f14933f;
        if (bitmap != null) {
            if (this.f14935h == null) {
                this.f14935h = new Canvas(bitmap);
            }
            this.f14935h.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f14935h.save();
            this.f14935h.translate(-this.f14929b, 0.0f);
            super.dispatchDraw(this.f14935h);
            this.f14935h.restore();
            b(canvas);
            this.f14933f = null;
        }
    }

    public final int b(int i2) {
        return Color.argb(0, Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    public final int b() {
        double width = (getWidth() / 2) * this.o;
        double cos = Math.cos(Math.toRadians(Math.abs(this.n)));
        Double.isNaN(width);
        double d2 = width / cos;
        double height = getHeight();
        double tan = Math.tan(Math.toRadians(Math.abs(this.n)));
        Double.isNaN(height);
        return (int) (d2 + (height * tan));
    }

    public final Bitmap a(int i2, int i3) {
        try {
            return Bitmap.createBitmap(i2, i3, Bitmap.Config.ALPHA_8);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    public final int a(int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return getContext().getColor(i2);
        }
        return getResources().getColor(i2);
    }

    public final Rect a() {
        return new Rect(0, 0, b(), getHeight());
    }
}
