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
    private int f30299a;

    /* renamed from: b */
    private Rect f30300b;

    /* renamed from: c */
    private Paint f30301c;

    /* renamed from: d */
    private ValueAnimator f30302d;

    /* renamed from: e */
    private Bitmap f30303e;

    /* renamed from: f */
    private Bitmap f30304f;

    /* renamed from: g */
    private Canvas f30305g;

    /* renamed from: h */
    private boolean f30306h;

    /* renamed from: i */
    private boolean f30307i;

    /* renamed from: j */
    private boolean f30308j;

    /* renamed from: k */
    private int f30309k;

    /* renamed from: l */
    private int f30310l;

    /* renamed from: m */
    private int f30311m;

    /* renamed from: n */
    private float f30312n;

    /* renamed from: o */
    private float f30313o;

    /* renamed from: p */
    private ViewTreeObserver.OnPreDrawListener f30314p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.supercharge.shimmerlayout.ShimmerLayout$a */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnPreDrawListenerC7611a implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC7611a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ShimmerLayout.this.m470n();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.supercharge.shimmerlayout.ShimmerLayout$b */
    /* loaded from: classes2.dex */
    public class C7612b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ int f30316a;

        /* renamed from: b */
        final /* synthetic */ int f30317b;

        C7612b(int i, int i2) {
            this.f30316a = i;
            this.f30317b = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShimmerLayout.this.f30299a = this.f30316a + ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (ShimmerLayout.this.f30299a + this.f30317b >= 0) {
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
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C7614b.f30320a, 0, 0);
        try {
            this.f30311m = obtainStyledAttributes.getInteger(C7614b.f30321b, 20);
            this.f30309k = obtainStyledAttributes.getInteger(C7614b.f30322c, 1500);
            this.f30310l = obtainStyledAttributes.getColor(C7614b.f30324e, m475i(C7613a.f30319a));
            this.f30308j = obtainStyledAttributes.getBoolean(C7614b.f30323d, false);
            this.f30312n = obtainStyledAttributes.getFloat(C7614b.f30326g, 0.5f);
            this.f30313o = obtainStyledAttributes.getFloat(C7614b.f30325f, 0.1f);
            this.f30306h = obtainStyledAttributes.getBoolean(C7614b.f30327h, false);
            obtainStyledAttributes.recycle();
            setMaskWidth(this.f30312n);
            setGradientCenterColorWidth(this.f30313o);
            setShimmerAngle(this.f30311m);
            if (!this.f30308j || getVisibility() != 0) {
                return;
            }
            m470n();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    private Rect m481c() {
        return new Rect(0, 0, m480d(), getHeight());
    }

    /* renamed from: d */
    private int m480d() {
        return (int) ((((getWidth() / 2) * this.f30312n) / Math.cos(Math.toRadians(Math.abs(this.f30311m)))) + (getHeight() * Math.tan(Math.toRadians(Math.abs(this.f30311m)))));
    }

    /* renamed from: e */
    private Bitmap m479e(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    /* renamed from: f */
    private void m478f() {
        if (this.f30301c != null) {
            return;
        }
        int m474j = m474j(this.f30310l);
        float width = (getWidth() / 2) * this.f30312n;
        float height = this.f30311m >= 0 ? getHeight() : 0.0f;
        int i = this.f30310l;
        LinearGradient linearGradient = new LinearGradient(0.0f, height, ((float) Math.cos(Math.toRadians(this.f30311m))) * width, height + (((float) Math.sin(Math.toRadians(this.f30311m))) * width), new int[]{m474j, i, i, m474j}, getGradientColorDistribution(), Shader.TileMode.CLAMP);
        Bitmap bitmap = this.f30303e;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        ComposeShader composeShader = new ComposeShader(linearGradient, new BitmapShader(bitmap, tileMode, tileMode), PorterDuff.Mode.DST_IN);
        Paint paint = new Paint();
        this.f30301c = paint;
        paint.setAntiAlias(true);
        this.f30301c.setDither(true);
        this.f30301c.setFilterBitmap(true);
        this.f30301c.setShader(composeShader);
    }

    /* renamed from: g */
    private void m477g(Canvas canvas) {
        super.dispatchDraw(canvas);
        Bitmap maskBitmap = getMaskBitmap();
        this.f30303e = maskBitmap;
        if (maskBitmap == null) {
            return;
        }
        if (this.f30305g == null) {
            this.f30305g = new Canvas(this.f30303e);
        }
        this.f30305g.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f30305g.save();
        this.f30305g.translate(-this.f30299a, 0.0f);
        super.dispatchDraw(this.f30305g);
        this.f30305g.restore();
        m476h(canvas);
        this.f30303e = null;
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (r1 / 2.0f), (r1 / 2.0f) + 0.5f, 1.0f};
        float f = this.f30313o;
        return fArr;
    }

    private Bitmap getMaskBitmap() {
        if (this.f30304f == null) {
            this.f30304f = m479e(this.f30300b.width(), getHeight());
        }
        return this.f30304f;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.f30302d;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f30300b == null) {
            this.f30300b = m481c();
        }
        int width = getWidth();
        int i = getWidth() > this.f30300b.width() ? -width : -this.f30300b.width();
        int width2 = this.f30300b.width();
        int i2 = width - i;
        ValueAnimator ofInt = this.f30306h ? ValueAnimator.ofInt(i2, 0) : ValueAnimator.ofInt(0, i2);
        this.f30302d = ofInt;
        ofInt.setDuration(this.f30309k);
        this.f30302d.setRepeatCount(-1);
        this.f30302d.addUpdateListener(new C7612b(i, width2));
        return this.f30302d;
    }

    /* renamed from: h */
    private void m476h(Canvas canvas) {
        m478f();
        canvas.save();
        canvas.translate(this.f30299a, 0.0f);
        Rect rect = this.f30300b;
        canvas.drawRect(rect.left, 0.0f, rect.width(), this.f30300b.height(), this.f30301c);
        canvas.restore();
    }

    /* renamed from: i */
    private int m475i(int i) {
        return Build.VERSION.SDK_INT >= 23 ? getContext().getColor(i) : getResources().getColor(i);
    }

    /* renamed from: j */
    private int m474j(int i) {
        return Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* renamed from: k */
    private void m473k() {
        this.f30305g = null;
        Bitmap bitmap = this.f30304f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f30304f = null;
        }
    }

    /* renamed from: l */
    private void m472l() {
        if (this.f30307i) {
            m471m();
            m470n();
        }
    }

    /* renamed from: m */
    private void m471m() {
        ValueAnimator valueAnimator = this.f30302d;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f30302d.removeAllUpdateListeners();
        }
        this.f30302d = null;
        this.f30301c = null;
        this.f30307i = false;
        m473k();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (!this.f30307i || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            m477g(canvas);
        }
    }

    /* renamed from: n */
    public void m470n() {
        if (this.f30307i) {
            return;
        }
        if (getWidth() == 0) {
            this.f30314p = new ViewTreeObserver$OnPreDrawListenerC7611a();
            getViewTreeObserver().addOnPreDrawListener(this.f30314p);
            return;
        }
        getShimmerAnimation().start();
        this.f30307i = true;
    }

    /* renamed from: o */
    public void m469o() {
        if (this.f30314p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f30314p);
        }
        m471m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m471m();
        super.onDetachedFromWindow();
    }

    public void setAnimationReversed(boolean z) {
        this.f30306h = z;
        m472l();
    }

    public void setGradientCenterColorWidth(float f) {
        if (f <= 0.0f || 1.0f <= f) {
            throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
        }
        this.f30313o = f;
        m472l();
    }

    public void setMaskWidth(float f) {
        if (f <= 0.0f || 1.0f < f) {
            throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
        }
        this.f30312n = f;
        m472l();
    }

    public void setShimmerAngle(int i) {
        if (i < -45 || 45 < i) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
        }
        this.f30311m = i;
        m472l();
    }

    public void setShimmerAnimationDuration(int i) {
        this.f30309k = i;
        m472l();
    }

    public void setShimmerColor(int i) {
        this.f30310l = i;
        m472l();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            m469o();
        } else if (!this.f30308j) {
        } else {
            m470n();
        }
    }
}
