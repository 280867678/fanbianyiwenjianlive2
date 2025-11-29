package p464io.supercharge.shimmerlayout;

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

/* renamed from: io.supercharge.shimmerlayout.ShimmerLayout */
/* loaded from: classes2.dex */
public class ShimmerLayout extends FrameLayout {

    /* renamed from: a */
    private int f27450a;

    /* renamed from: b */
    private Rect f27451b;

    /* renamed from: c */
    private Paint f27452c;

    /* renamed from: d */
    private ValueAnimator f27453d;

    /* renamed from: e */
    private Bitmap f27454e;

    /* renamed from: f */
    private Bitmap f27455f;

    /* renamed from: g */
    private Canvas f27456g;

    /* renamed from: h */
    private boolean f27457h;

    /* renamed from: i */
    private boolean f27458i;

    /* renamed from: j */
    private boolean f27459j;

    /* renamed from: k */
    private int f27460k;

    /* renamed from: l */
    private int f27461l;

    /* renamed from: m */
    private int f27462m;

    /* renamed from: n */
    private float f27463n;

    /* renamed from: o */
    private float f27464o;

    /* renamed from: p */
    private ViewTreeObserver.OnPreDrawListener f27465p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.supercharge.shimmerlayout.ShimmerLayout$a */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnPreDrawListenerC7584a implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC7584a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ShimmerLayout.this.mo26126n();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.supercharge.shimmerlayout.ShimmerLayout$b */
    /* loaded from: classes2.dex */
    public class C7585b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f27467a;

        /* renamed from: b */
        final /* synthetic */ int f27468b;

        C7585b(int i, int i2) {
            this.f27467a = i;
            this.f27468b = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShimmerLayout.this.f27450a = this.f27467a + ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (ShimmerLayout.this.f27450a + this.f27468b >= 0) {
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
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C7587b.f27471a, 0, 0);
        try {
            this.f27462m = obtainStyledAttributes.getInteger(C7587b.f27472b, 20);
            this.f27460k = obtainStyledAttributes.getInteger(C7587b.f27473c, 1500);
            this.f27461l = obtainStyledAttributes.getColor(C7587b.f27475e, m32293i(C7586a.f27470a));
            this.f27459j = obtainStyledAttributes.getBoolean(C7587b.f27474d, false);
            this.f27463n = obtainStyledAttributes.getFloat(C7587b.f27477g, 0.5f);
            this.f27464o = obtainStyledAttributes.getFloat(C7587b.f27476f, 0.1f);
            this.f27457h = obtainStyledAttributes.getBoolean(C7587b.f27478h, false);
            obtainStyledAttributes.recycle();
            setMaskWidth(this.f27463n);
            setGradientCenterColorWidth(this.f27464o);
            setShimmerAngle(this.f27462m);
            if (!this.f27459j || getVisibility() != 0) {
                return;
            }
            mo26126n();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    private Rect m32287c() {
        return new Rect(0, 0, m32288d(), getHeight());
    }

    /* renamed from: d */
    private int m32288d() {
        return (int) ((((getWidth() / 2) * this.f27463n) / Math.cos(Math.toRadians(Math.abs(this.f27462m)))) + (getHeight() * Math.tan(Math.toRadians(Math.abs(this.f27462m)))));
    }

    /* renamed from: e */
    private Bitmap m32289e(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    /* renamed from: f */
    private void m32290f() {
        if (this.f27452c != null) {
            return;
        }
        int m32294j = m32294j(this.f27461l);
        float width = (getWidth() / 2) * this.f27463n;
        float height = this.f27462m >= 0 ? getHeight() : 0.0f;
        int i = this.f27461l;
        LinearGradient linearGradient = new LinearGradient(0.0f, height, ((float) Math.cos(Math.toRadians(this.f27462m))) * width, height + (((float) Math.sin(Math.toRadians(this.f27462m))) * width), new int[]{m32294j, i, i, m32294j}, getGradientColorDistribution(), Shader.TileMode.CLAMP);
        Bitmap bitmap = this.f27454e;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        ComposeShader composeShader = new ComposeShader(linearGradient, new BitmapShader(bitmap, tileMode, tileMode), PorterDuff.Mode.DST_IN);
        Paint paint = new Paint();
        this.f27452c = paint;
        paint.setAntiAlias(true);
        this.f27452c.setDither(true);
        this.f27452c.setFilterBitmap(true);
        this.f27452c.setShader(composeShader);
    }

    /* renamed from: g */
    private void m32291g(Canvas canvas) {
        super.dispatchDraw(canvas);
        Bitmap maskBitmap = getMaskBitmap();
        this.f27454e = maskBitmap;
        if (maskBitmap == null) {
            return;
        }
        if (this.f27456g == null) {
            this.f27456g = new Canvas(this.f27454e);
        }
        this.f27456g.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f27456g.save();
        this.f27456g.translate(-this.f27450a, 0.0f);
        super.dispatchDraw(this.f27456g);
        this.f27456g.restore();
        m32292h(canvas);
        this.f27454e = null;
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (r1 / 2.0f), (r1 / 2.0f) + 0.5f, 1.0f};
        float f = this.f27464o;
        return fArr;
    }

    private Bitmap getMaskBitmap() {
        if (this.f27455f == null) {
            this.f27455f = m32289e(this.f27451b.width(), getHeight());
        }
        return this.f27455f;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.f27453d;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f27451b == null) {
            this.f27451b = m32287c();
        }
        int width = getWidth();
        int i = getWidth() > this.f27451b.width() ? -width : -this.f27451b.width();
        int width2 = this.f27451b.width();
        int i2 = width - i;
        ValueAnimator ofInt = this.f27457h ? ValueAnimator.ofInt(i2, 0) : ValueAnimator.ofInt(0, i2);
        this.f27453d = ofInt;
        ofInt.setDuration(this.f27460k);
        this.f27453d.setRepeatCount(-1);
        this.f27453d.addUpdateListener(new C7585b(i, width2));
        return this.f27453d;
    }

    /* renamed from: h */
    private void m32292h(Canvas canvas) {
        m32290f();
        canvas.save();
        canvas.translate(this.f27450a, 0.0f);
        Rect rect = this.f27451b;
        canvas.drawRect(rect.left, 0.0f, rect.width(), this.f27451b.height(), this.f27452c);
        canvas.restore();
    }

    /* renamed from: i */
    private int m32293i(int i) {
        return Build.VERSION.SDK_INT >= 23 ? getContext().getColor(i) : getResources().getColor(i);
    }

    /* renamed from: j */
    private int m32294j(int i) {
        return Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* renamed from: k */
    private void m32295k() {
        this.f27456g = null;
        Bitmap bitmap = this.f27455f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f27455f = null;
        }
    }

    /* renamed from: l */
    private void m32296l() {
        if (this.f27458i) {
            m32297m();
            mo26126n();
        }
    }

    /* renamed from: m */
    private void m32297m() {
        ValueAnimator valueAnimator = this.f27453d;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f27453d.removeAllUpdateListeners();
        }
        this.f27453d = null;
        this.f27452c = null;
        this.f27458i = false;
        m32295k();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (!this.f27458i || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            m32291g(canvas);
        }
    }

    /* renamed from: n */
    public void mo26126n() {
        if (this.f27458i) {
            return;
        }
        if (getWidth() == 0) {
            this.f27465p = new ViewTreeObserver$OnPreDrawListenerC7584a();
            getViewTreeObserver().addOnPreDrawListener(this.f27465p);
            return;
        }
        getShimmerAnimation().start();
        this.f27458i = true;
    }

    /* renamed from: o */
    public void mo26127o() {
        if (this.f27465p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f27465p);
        }
        m32297m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m32297m();
        super.onDetachedFromWindow();
    }

    public void setAnimationReversed(boolean z) {
        this.f27457h = z;
        m32296l();
    }

    public void setGradientCenterColorWidth(float f) {
        if (f <= 0.0f || 1.0f <= f) {
            throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
        }
        this.f27464o = f;
        m32296l();
    }

    public void setMaskWidth(float f) {
        if (f <= 0.0f || 1.0f < f) {
            throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
        }
        this.f27463n = f;
        m32296l();
    }

    public void setShimmerAngle(int i) {
        if (i < -45 || 45 < i) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
        }
        this.f27462m = i;
        m32296l();
    }

    public void setShimmerAnimationDuration(int i) {
        this.f27460k = i;
        m32296l();
    }

    public void setShimmerColor(int i) {
        this.f27461l = i;
        m32296l();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            mo26127o();
        } else if (!this.f27459j) {
        } else {
            mo26126n();
        }
    }
}
