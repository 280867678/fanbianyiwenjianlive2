package com.slzhibo.library.p018ui.view.widget.imagezoom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import p067e.p304t.p305a.p316h.p328f.p352k.p388s.p389a.FastBitmapDrawable;
import p067e.p304t.p305a.p316h.p328f.p352k.p388s.p390b.IDisposable;

/* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase */
/* loaded from: classes2.dex */
public abstract class ImageViewTouchBase extends ImageView implements IDisposable {

    /* renamed from: C */
    public static boolean f8701C = false;

    /* renamed from: A */
    public AbstractC2907e f8702A;

    /* renamed from: B */
    public AbstractC2908f f8703B;

    /* renamed from: b */
    public Matrix f8704b;

    /* renamed from: c */
    public Matrix f8705c;

    /* renamed from: d */
    public Matrix f8706d;

    /* renamed from: e */
    public Runnable f8707e;

    /* renamed from: f */
    public boolean f8708f;

    /* renamed from: g */
    public float f8709g;

    /* renamed from: h */
    public float f8710h;

    /* renamed from: i */
    public boolean f8711i;

    /* renamed from: j */
    public boolean f8712j;

    /* renamed from: k */
    public final Matrix f8713k;

    /* renamed from: l */
    public final float[] f8714l;

    /* renamed from: m */
    public DisplayType f8715m;

    /* renamed from: n */
    public boolean f8716n;

    /* renamed from: o */
    public boolean f8717o;

    /* renamed from: p */
    public int f8718p;

    /* renamed from: q */
    public int f8719q;

    /* renamed from: r */
    public int f8720r;

    /* renamed from: s */
    public PointF f8721s;

    /* renamed from: t */
    public RectF f8722t;

    /* renamed from: u */
    public RectF f8723u;

    /* renamed from: v */
    public RectF f8724v;

    /* renamed from: w */
    public PointF f8725w;

    /* renamed from: x */
    public RectF f8726x;

    /* renamed from: y */
    public RectF f8727y;

    /* renamed from: z */
    public Animator f8728z;

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase$DisplayType */
    /* loaded from: classes2.dex */
    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER,
        FIT_HEIGHT,
        FIT_WIDTH
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase$a */
    /* loaded from: classes2.dex */
    public class RunnableC2903a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Drawable f8729b;

        /* renamed from: c */
        public final /* synthetic */ Matrix f8730c;

        /* renamed from: d */
        public final /* synthetic */ float f8731d;

        /* renamed from: e */
        public final /* synthetic */ float f8732e;

        public RunnableC2903a(Drawable drawable, Matrix matrix, float f, float f2) {
            this.f8729b = drawable;
            this.f8730c = matrix;
            this.f8731d = f;
            this.f8732e = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageViewTouchBase.this.setImageDrawable(this.f8729b, this.f8730c, this.f8731d, this.f8732e);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase$b */
    /* loaded from: classes2.dex */
    public class C2904b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public float f8734b = 0.0f;

        /* renamed from: c */
        public float f8735c = 0.0f;

        /* renamed from: d */
        public final /* synthetic */ ValueAnimator f8736d;

        /* renamed from: e */
        public final /* synthetic */ ValueAnimator f8737e;

        public C2904b(ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
            this.f8736d = valueAnimator;
            this.f8737e = valueAnimator2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) this.f8736d.getAnimatedValue()).floatValue();
            float floatValue2 = ((Float) this.f8737e.getAnimatedValue()).floatValue();
            ImageViewTouchBase.this.m13883a(floatValue - this.f8734b, floatValue2 - this.f8735c);
            this.f8734b = floatValue;
            this.f8735c = floatValue2;
            ImageViewTouchBase.this.postInvalidateOnAnimation();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase$c */
    /* loaded from: classes2.dex */
    public class C2905c implements Animator.AnimatorListener {
        public C2905c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            RectF a = imageViewTouchBase.m13871a(imageViewTouchBase.f8705c, true, true);
            if (a.left != 0.0f || a.top != 0.0f) {
                ImageViewTouchBase.this.m13862b(a.left, a.top);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase$d */
    /* loaded from: classes2.dex */
    public class C2906d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public final /* synthetic */ float f8740b;

        /* renamed from: c */
        public final /* synthetic */ float f8741c;

        public C2906d(float f, float f2) {
            this.f8740b = f;
            this.f8741c = f2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageViewTouchBase.this.m13861b(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f8740b, this.f8741c);
            ImageViewTouchBase.this.postInvalidateOnAnimation();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase$e */
    /* loaded from: classes2.dex */
    public interface AbstractC2907e {
        /* renamed from: a */
        void m13849a(Drawable drawable);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase$f */
    /* loaded from: classes2.dex */
    public interface AbstractC2908f {
        /* renamed from: a */
        void m13848a(boolean z, int i, int i2, int i3, int i4);
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m13882a(float f) {
    }

    /* renamed from: a */
    public void mo13874a(Context context, AttributeSet attributeSet, int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f8719q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8720r = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8718p = getResources().getInteger(17694720);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: a */
    public void m13870a(RectF rectF, PointF pointF) {
        if (rectF == null) {
        }
    }

    /* renamed from: b */
    public void m13858b(Drawable drawable) {
        if (f8701C) {
            Log.i("ImageViewTouchBase", "onDrawableChanged");
            Log.v("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale());
        }
        m13869a(drawable);
    }

    /* renamed from: c */
    public void m13857c() {
    }

    /* renamed from: c */
    public void m13855c(Drawable drawable) {
        if (drawable != null) {
            this.f8722t.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            this.f8722t.setEmpty();
        }
    }

    /* renamed from: d */
    public void m13854d() {
        if (f8701C) {
            Log.i("ImageViewTouchBase", "resetMatrix");
        }
        this.f8705c = new Matrix();
        float a = m13866a(getDisplayType());
        setImageMatrix(getImageViewMatrix());
        if (f8701C) {
            Log.d("ImageViewTouchBase", "default scale: " + a + ", scale: " + getScale());
        }
        if (a != getScale()) {
            m13863b(a);
        }
        postInvalidate();
    }

    /* renamed from: e */
    public float m13851e(Matrix matrix) {
        return m13872a(matrix, 4);
    }

    /* renamed from: f */
    public void m13850f(Matrix matrix) {
        float a = m13872a(matrix, 0);
        float a2 = m13872a(matrix, 4);
        float a3 = m13872a(matrix, 2);
        float a4 = m13872a(matrix, 5);
        Log.d("ImageViewTouchBase", "matrix: { x: " + a3 + ", y: " + a4 + ", scalex: " + a + ", scaley: " + a2 + " }");
    }

    public float getBaseScale() {
        return m13856c(this.f8704b);
    }

    public boolean getBitmapChanged() {
        return this.f8717o;
    }

    public RectF getBitmapRect() {
        return m13873a(this.f8705c);
    }

    public PointF getCenter() {
        return this.f8721s;
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.f8705c);
    }

    public DisplayType getDisplayType() {
        return this.f8715m;
    }

    public Matrix getImageViewMatrix() {
        return m13859b(this.f8705c);
    }

    public float getMaxScale() {
        if (this.f8709g == -1.0f) {
            this.f8709g = m13884a();
        }
        return this.f8709g;
    }

    public float getMinScale() {
        if (f8701C) {
            Log.i("ImageViewTouchBase", "getMinScale, mMinZoom: " + this.f8710h);
        }
        if (this.f8710h == -1.0f) {
            this.f8710h = m13864b();
        }
        if (f8701C) {
            Log.v("ImageViewTouchBase", "mMinZoom: " + this.f8710h);
        }
        return this.f8710h;
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return m13856c(this.f8705c);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (f8701C) {
            Log.i("ImageViewTouchBase", "onConfigurationChanged. scale: " + getScale() + ", minScale: " + getMinScale() + ", mUserScaled: " + this.f8708f);
        }
        if (this.f8708f) {
            this.f8708f = Math.abs(getScale() - getMinScale()) > 0.1f;
        }
        if (f8701C) {
            Log.v("ImageViewTouchBase", "mUserScaled: " + this.f8708f);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getScaleType() == ImageView.ScaleType.FIT_XY) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2;
        float f2;
        boolean z3;
        float f3;
        if (f8701C) {
            Log.e("ImageViewTouchBase", "onLayout: " + z + ", bitmapChanged: " + this.f8717o + ", scaleChanged: " + this.f8716n);
        }
        float f4 = 0.0f;
        if (z) {
            this.f8727y.set(this.f8726x);
            m13879a(i, i2, i3, i4);
            f4 = this.f8726x.width() - this.f8727y.width();
            f = this.f8726x.height() - this.f8727y.height();
        } else {
            f = 0.0f;
        }
        super.onLayout(z, i, i2, i3, i4);
        Runnable runnable = this.f8707e;
        if (runnable != null) {
            this.f8707e = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            if (this.f8717o) {
                m13858b(drawable);
            }
            if (z || this.f8717o || this.f8716n) {
                mo13860b(i, i2, i3, i4);
            }
            if (this.f8717o) {
                z2 = false;
                this.f8717o = false;
            } else {
                z2 = false;
            }
            if (this.f8716n) {
                this.f8716n = z2;
            }
        } else if (z || this.f8716n || this.f8717o) {
            if (this.f8717o) {
                this.f8708f = false;
                this.f8704b.reset();
                if (!this.f8712j) {
                    this.f8710h = -1.0f;
                }
                if (!this.f8711i) {
                    this.f8709g = -1.0f;
                }
            }
            float a = m13866a(getDisplayType());
            float c = m13856c(this.f8704b);
            float scale = getScale();
            float min = Math.min(1.0f, 1.0f / c);
            m13867a(drawable, this.f8704b, this.f8726x);
            float c2 = m13856c(this.f8704b);
            if (f8701C) {
                Log.d("ImageViewTouchBase", "old matrix scale: " + c);
                Log.d("ImageViewTouchBase", "new matrix scale: " + c2);
                Log.d("ImageViewTouchBase", "old min scale: " + min);
                Log.d("ImageViewTouchBase", "old scale: " + scale);
            }
            if (this.f8717o || this.f8716n) {
                if (f8701C) {
                    Log.d("ImageViewTouchBase", "display type: " + getDisplayType());
                    Log.d("ImageViewTouchBase", "newMatrix: " + this.f8706d);
                }
                Matrix matrix = this.f8706d;
                if (matrix != null) {
                    this.f8705c.set(matrix);
                    this.f8706d = null;
                    f2 = getScale();
                } else {
                    this.f8705c.reset();
                    f2 = m13866a(getDisplayType());
                }
                setImageMatrix(getImageViewMatrix());
                if (f2 != getScale()) {
                    if (f8701C) {
                        Log.v("ImageViewTouchBase", "scale != getScale: " + f2 + " != " + getScale());
                    }
                    m13863b(f2);
                }
            } else if (z) {
                if (!this.f8712j) {
                    f3 = -1.0f;
                    this.f8710h = -1.0f;
                } else {
                    f3 = -1.0f;
                }
                if (!this.f8711i) {
                    this.f8709g = f3;
                }
                setImageMatrix(getImageViewMatrix());
                m13881a(-f4, -f);
                if (!this.f8708f) {
                    float a2 = m13866a(getDisplayType());
                    if (f8701C) {
                        Log.v("ImageViewTouchBase", "!userScaled. scale=" + a2);
                    }
                    m13863b(a2);
                    f2 = a2;
                } else {
                    f2 = Math.abs(scale - min) > 0.1f ? (c / c2) * scale : 1.0f;
                    if (f8701C) {
                        Log.v("ImageViewTouchBase", "userScaled. scale=" + f2);
                    }
                    m13863b(f2);
                }
                if (f8701C) {
                    Log.d("ImageViewTouchBase", "old min scale: " + a);
                    Log.d("ImageViewTouchBase", "old scale: " + scale);
                    Log.d("ImageViewTouchBase", "new scale: " + f2);
                }
            } else {
                f2 = 1.0f;
            }
            if (f2 > getMaxScale() || f2 < getMinScale()) {
                m13863b(f2);
            }
            m13865a(true, true);
            if (this.f8717o) {
                m13858b(drawable);
            }
            if (z || this.f8717o || this.f8716n) {
                mo13860b(i, i2, i3, i4);
            }
            if (this.f8716n) {
                z3 = false;
                this.f8716n = false;
            } else {
                z3 = false;
            }
            if (this.f8717o) {
                this.f8717o = z3;
            }
            if (f8701C) {
                Log.d("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale() + ", maxScale: " + getMaxScale());
            }
        }
    }

    public void setDisplayType(DisplayType displayType) {
        if (displayType != this.f8715m) {
            if (f8701C) {
                Log.i("ImageViewTouchBase", "setDisplayType: " + displayType);
            }
            this.f8708f = false;
            this.f8715m = displayType;
            this.f8716n = true;
            requestLayout();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        Matrix imageMatrix = getImageMatrix();
        boolean z = (matrix == null && !imageMatrix.isIdentity()) || (matrix != null && !imageMatrix.equals(matrix));
        super.setImageMatrix(matrix);
        if (z) {
            m13857c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    public void setMaxScale(float f) {
        if (f8701C) {
            Log.d("ImageViewTouchBase", "setMaxZoom: " + f);
        }
        this.f8709g = f;
    }

    public void setMinScale(float f) {
        if (f8701C) {
            Log.d("ImageViewTouchBase", "setMinZoom: " + f);
        }
        this.f8710h = f;
    }

    public void setOnDrawableChangedListener(AbstractC2907e eVar) {
        this.f8702A = eVar;
    }

    public void setOnLayoutChangeListener(AbstractC2908f fVar) {
        this.f8703B = fVar;
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: e */
    public void m13852e() {
        Animator animator = this.f8728z;
        if (animator != null) {
            animator.cancel();
            this.f8728z = null;
        }
    }

    public void setImageBitmap(Bitmap bitmap, Matrix matrix, float f, float f2) {
        if (bitmap != null) {
            setImageDrawable(new FastBitmapDrawable(bitmap), matrix, f, f2);
        } else {
            setImageDrawable(null, matrix, f, f2);
        }
    }

    public void setImageDrawable(Drawable drawable, Matrix matrix, float f, float f2) {
        if (getWidth() <= 0) {
            this.f8707e = new RunnableC2903a(drawable, matrix, f, f2);
        } else {
            m13868a(drawable, matrix, f, f2);
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8704b = new Matrix();
        this.f8705c = new Matrix();
        this.f8707e = null;
        this.f8708f = false;
        this.f8709g = -1.0f;
        this.f8710h = -1.0f;
        this.f8713k = new Matrix();
        this.f8714l = new float[9];
        this.f8715m = DisplayType.FIT_IF_BIGGER;
        this.f8721s = new PointF();
        this.f8722t = new RectF();
        this.f8723u = new RectF();
        this.f8724v = new RectF();
        this.f8725w = new PointF();
        this.f8726x = new RectF();
        this.f8727y = new RectF();
        mo13874a(context, attributeSet, i);
    }

    /* renamed from: c */
    public float m13856c(Matrix matrix) {
        return m13872a(matrix, 0);
    }

    /* renamed from: b */
    public void mo13860b(int i, int i2, int i3, int i4) {
        if (f8701C) {
            Log.i("ImageViewTouchBase", "onLayoutChanged");
        }
        m13875a(i, i2, i3, i4);
    }

    /* renamed from: a */
    public void m13879a(float f, float f2, float f3, float f4) {
        this.f8726x.set(f, f2, f3, f4);
        this.f8721s.x = this.f8726x.centerX();
        this.f8721s.y = this.f8726x.centerY();
    }

    /* renamed from: b */
    public float m13864b() {
        if (f8701C) {
            Log.i("ImageViewTouchBase", "computeMinZoom");
        }
        if (getDrawable() == null) {
            return 1.0f;
        }
        float min = Math.min(1.0f, 1.0f / m13856c(this.f8704b));
        if (f8701C) {
            Log.i("ImageViewTouchBase", "computeMinZoom: " + min);
        }
        return min;
    }

    /* renamed from: a */
    public float m13866a(DisplayType displayType) {
        if (displayType == DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (displayType == DisplayType.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1.0f / m13856c(this.f8704b));
        }
        if (displayType == DisplayType.FIT_HEIGHT) {
            return getHeight() / (m13851e(this.f8704b) * this.f8722t.height());
        }
        if (displayType == DisplayType.FIT_WIDTH) {
            return getWidth() / (m13853d(this.f8704b) * this.f8722t.width());
        }
        return 1.0f / m13856c(this.f8704b);
    }

    /* renamed from: d */
    public float m13853d(Matrix matrix) {
        return m13872a(matrix, 0);
    }

    /* renamed from: b */
    public Matrix m13859b(Matrix matrix) {
        this.f8713k.set(this.f8704b);
        this.f8713k.postConcat(matrix);
        return this.f8713k;
    }

    /* renamed from: a */
    public void m13868a(Drawable drawable, Matrix matrix, float f, float f2) {
        this.f8704b.reset();
        super.setImageDrawable(drawable);
        if (f == -1.0f || f2 == -1.0f) {
            this.f8710h = -1.0f;
            this.f8709g = -1.0f;
            this.f8712j = false;
            this.f8711i = false;
        } else {
            float min = Math.min(f, f2);
            float max = Math.max(min, f2);
            this.f8710h = min;
            this.f8709g = max;
            this.f8712j = true;
            this.f8711i = true;
            if (getDisplayType() == DisplayType.FIT_TO_SCREEN || getDisplayType() == DisplayType.FIT_IF_BIGGER) {
                if (this.f8710h >= 1.0f) {
                    this.f8712j = false;
                    this.f8710h = -1.0f;
                }
                if (this.f8709g <= 1.0f) {
                    this.f8711i = true;
                    this.f8709g = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.f8706d = new Matrix(matrix);
        }
        if (f8701C) {
            Log.v("ImageViewTouchBase", "mMinZoom: " + this.f8710h + ", mMaxZoom: " + this.f8709g);
        }
        this.f8717o = true;
        m13855c(drawable);
        requestLayout();
    }

    /* renamed from: b */
    public void m13863b(float f) {
        if (f8701C) {
            Log.i("ImageViewTouchBase", "zoomTo: " + f);
        }
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        if (f < getMinScale()) {
            f = getMinScale();
        }
        if (f8701C) {
            Log.d("ImageViewTouchBase", "sanitized scale: " + f);
        }
        PointF center = getCenter();
        m13861b(f, center.x, center.y);
    }

    /* renamed from: b */
    public void m13861b(float f, float f2, float f3) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        m13880a(f / getScale(), f2, f3);
        m13882a(getScale());
        m13865a(true, true);
    }

    /* renamed from: b */
    public void m13862b(float f, float f2) {
        m13883a(f, f2);
    }

    /* renamed from: a */
    public void m13875a(int i, int i2, int i3, int i4) {
        AbstractC2908f fVar = this.f8703B;
        if (fVar != null) {
            fVar.m13848a(true, i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public void m13869a(Drawable drawable) {
        AbstractC2907e eVar = this.f8702A;
        if (eVar != null) {
            eVar.m13849a(drawable);
        }
    }

    /* renamed from: a */
    public float m13884a() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        float max = Math.max(this.f8722t.width() / this.f8726x.width(), this.f8722t.height() / this.f8726x.height()) * 4.0f;
        if (f8701C) {
            Log.i("ImageViewTouchBase", "computeMaxZoom: " + max);
        }
        return max;
    }

    /* renamed from: a */
    public void m13867a(Drawable drawable, Matrix matrix, RectF rectF) {
        float width = this.f8722t.width();
        float height = this.f8722t.height();
        matrix.reset();
        float min = Math.min(rectF.width() / width, rectF.height() / height);
        matrix.postScale(min, min);
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.postTranslate((rectF.width() - (width * min)) / 2.0f, (rectF.height() - (height * min)) / 2.0f);
        m13850f(matrix);
    }

    /* renamed from: a */
    public float m13872a(Matrix matrix, int i) {
        matrix.getValues(this.f8714l);
        return this.f8714l[i];
    }

    /* renamed from: a */
    public RectF m13873a(Matrix matrix) {
        m13859b(matrix).mapRect(this.f8723u, this.f8722t);
        return this.f8723u;
    }

    /* renamed from: a */
    public void m13865a(boolean z, boolean z2) {
        if (getDrawable() != null) {
            RectF a = m13871a(this.f8705c, z, z2);
            if (a.left != 0.0f || a.top != 0.0f) {
                m13881a(a.left, a.top);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
        if (r7 < r8) goto L_0x0071;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.RectF m13871a(android.graphics.Matrix r7, boolean r8, boolean r9) {
        /*
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.getDrawable()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            android.graphics.RectF r7 = new android.graphics.RectF
            r7.<init>(r1, r1, r1, r1)
            return r7
        L_0x000d:
            android.graphics.RectF r0 = r6.f8724v
            r0.set(r1, r1, r1, r1)
            android.graphics.RectF r7 = r6.m13873a(r7)
            float r0 = r7.height()
            float r2 = r7.width()
            r3 = 1073741824(0x40000000, float:2.0)
            if (r9 == 0) goto L_0x0055
            android.graphics.RectF r9 = r6.f8726x
            float r9 = r9.height()
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x003d
            android.graphics.RectF r9 = r6.f8726x
            float r9 = r9.height()
            float r9 = r9 - r0
            float r9 = r9 / r3
            float r0 = r7.top
            android.graphics.RectF r4 = r6.f8726x
            float r4 = r4.top
            float r0 = r0 - r4
            float r9 = r9 - r0
            goto L_0x0056
        L_0x003d:
            float r9 = r7.top
            android.graphics.RectF r0 = r6.f8726x
            float r4 = r0.top
            int r5 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r5 <= 0) goto L_0x004a
            float r9 = r9 - r4
            float r9 = -r9
            goto L_0x0056
        L_0x004a:
            float r9 = r7.bottom
            float r0 = r0.bottom
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r4 >= 0) goto L_0x0055
            float r9 = r0 - r9
            goto L_0x0056
        L_0x0055:
            r9 = 0
        L_0x0056:
            if (r8 == 0) goto L_0x008a
            android.graphics.RectF r8 = r6.f8726x
            float r8 = r8.width()
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0074
            android.graphics.RectF r8 = r6.f8726x
            float r8 = r8.width()
            float r8 = r8 - r2
            float r8 = r8 / r3
            float r7 = r7.left
            android.graphics.RectF r0 = r6.f8726x
            float r0 = r0.left
            float r7 = r7 - r0
        L_0x0071:
            float r7 = r8 - r7
            goto L_0x008b
        L_0x0074:
            float r8 = r7.left
            android.graphics.RectF r0 = r6.f8726x
            float r2 = r0.left
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0081
            float r8 = r8 - r2
            float r7 = -r8
            goto L_0x008b
        L_0x0081:
            float r7 = r7.right
            float r8 = r0.right
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x008a
            goto L_0x0071
        L_0x008a:
            r7 = 0
        L_0x008b:
            android.graphics.RectF r8 = r6.f8724v
            r8.set(r7, r9, r1, r1)
            android.graphics.RectF r7 = r6.f8724v
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.widget.imagezoom.ImageViewTouchBase.m13871a(android.graphics.Matrix, boolean, boolean):android.graphics.RectF");
    }

    /* renamed from: a */
    public void m13881a(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.f8705c.postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    /* renamed from: a */
    public void m13880a(float f, float f2, float f3) {
        this.f8705c.postScale(f, f, f2, f3);
        setImageMatrix(getImageViewMatrix());
    }

    /* renamed from: a */
    public void m13876a(float f, long j) {
        PointF center = getCenter();
        m13878a(f, center.x, center.y, j);
    }

    /* renamed from: a */
    public void m13883a(double d, double d2) {
        RectF bitmapRect = getBitmapRect();
        this.f8725w.set((float) d, (float) d2);
        m13870a(bitmapRect, this.f8725w);
        PointF pointF = this.f8725w;
        if (pointF.x != 0.0f || pointF.y != 0.0f) {
            PointF pointF2 = this.f8725w;
            m13881a(pointF2.x, pointF2.y);
            m13865a(true, true);
        }
    }

    /* renamed from: a */
    public void m13877a(float f, float f2, long j) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, f).setDuration(j);
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, f2).setDuration(j);
        m13852e();
        this.f8728z = new AnimatorSet();
        ((AnimatorSet) this.f8728z).playTogether(duration, duration2);
        this.f8728z.setDuration(j);
        this.f8728z.setInterpolator(new DecelerateInterpolator());
        this.f8728z.start();
        duration2.addUpdateListener(new C2904b(duration, duration2));
        this.f8728z.addListener(new C2905c());
    }

    /* renamed from: a */
    public void m13878a(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float scale = getScale();
        Matrix matrix = new Matrix(this.f8705c);
        matrix.postScale(f, f, f2, f3);
        RectF a = m13871a(matrix, true, true);
        float f4 = f3 + (a.top * f);
        m13852e();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(scale, f);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        ofFloat.addUpdateListener(new C2906d(f2 + (a.left * f), f4));
        ofFloat.start();
    }
}
