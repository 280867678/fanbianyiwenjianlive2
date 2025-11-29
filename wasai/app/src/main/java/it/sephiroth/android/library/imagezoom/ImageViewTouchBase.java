package it.sephiroth.android.library.imagezoom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import it.sephiroth.android.library.imagezoom.p470a.FastBitmapDrawable;
import it.sephiroth.android.library.p469a.Cubic;
import it.sephiroth.android.library.p469a.Easing;

/* renamed from: it.sephiroth.android.library.imagezoom.a */
/* loaded from: classes2.dex */
public abstract class ImageViewTouchBase extends ImageView {

    /* renamed from: a */
    private float f26345a;

    /* renamed from: b */
    private float f26346b;

    /* renamed from: c */
    private boolean f26347c;

    /* renamed from: d */
    private boolean f26348d;

    /* renamed from: e */
    private int f26349e;

    /* renamed from: f */
    private int f26350f;

    /* renamed from: g */
    private PointF f26351g;

    /* renamed from: h */
    private boolean f26352h;

    /* renamed from: i */
    private boolean f26353i;

    /* renamed from: j */
    private AbstractC6972b f26354j;

    /* renamed from: k */
    protected Easing f26355k;

    /* renamed from: l */
    protected Matrix f26356l;

    /* renamed from: m */
    protected Matrix f26357m;

    /* renamed from: n */
    protected Matrix f26358n;

    /* renamed from: o */
    protected Handler f26359o;

    /* renamed from: p */
    protected Runnable f26360p;

    /* renamed from: q */
    protected boolean f26361q;

    /* renamed from: r */
    protected final Matrix f26362r;

    /* renamed from: s */
    protected final float[] f26363s;

    /* renamed from: t */
    protected EnumC6971a f26364t;

    /* renamed from: u */
    protected final int f26365u;

    /* renamed from: v */
    protected RectF f26366v;

    /* renamed from: w */
    protected RectF f26367w;

    /* renamed from: x */
    protected RectF f26368x;

    /* renamed from: y */
    private AbstractC6973c f26369y;

    /* compiled from: ImageViewTouchBase.java */
    /* renamed from: it.sephiroth.android.library.imagezoom.a$a */
    /* loaded from: classes2.dex */
    public enum EnumC6971a {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER
    }

    /* compiled from: ImageViewTouchBase.java */
    /* renamed from: it.sephiroth.android.library.imagezoom.a$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6972b {
        /* renamed from: a */
        void m64a(Drawable drawable);
    }

    /* compiled from: ImageViewTouchBase.java */
    /* renamed from: it.sephiroth.android.library.imagezoom.a$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6973c {
        /* renamed from: a */
        void m63a(boolean z, int i, int i2, int i3, int i4);
    }

    /* renamed from: a */
    protected void mo94a(float f) {
    }

    /* renamed from: c */
    protected void m69c(float f) {
    }

    /* renamed from: d */
    protected void m66d() {
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26355k = new Cubic();
        this.f26356l = new Matrix();
        this.f26357m = new Matrix();
        this.f26359o = new Handler();
        this.f26360p = null;
        this.f26361q = false;
        this.f26345a = -1.0f;
        this.f26346b = -1.0f;
        this.f26362r = new Matrix();
        this.f26363s = new float[9];
        this.f26349e = -1;
        this.f26350f = -1;
        this.f26351g = new PointF();
        this.f26364t = EnumC6971a.NONE;
        this.f26365u = 200;
        this.f26366v = new RectF();
        this.f26367w = new RectF();
        this.f26368x = new RectF();
        mo89a(context, attributeSet, i);
    }

    public void setOnDrawableChangedListener(AbstractC6972b bVar) {
        this.f26354j = bVar;
    }

    public void setOnLayoutChangeListener(AbstractC6973c cVar) {
        this.f26369y = cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo89a(Context context, AttributeSet attributeSet, int i) {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("ImageViewTouchBase", "Unsupported scaletype. Only MATRIX can be used");
        }
    }

    public void setDisplayType(EnumC6971a aVar) {
        if (aVar != this.f26364t) {
            this.f26361q = false;
            this.f26364t = aVar;
            this.f26352h = true;
            requestLayout();
        }
    }

    public EnumC6971a getDisplayType() {
        return this.f26364t;
    }

    protected void setMinScale(float f) {
        this.f26346b = f;
    }

    protected void setMaxScale(float f) {
        this.f26345a = f;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int i7 = this.f26349e;
            int i8 = this.f26350f;
            this.f26349e = i3 - i;
            this.f26350f = i4 - i2;
            int i9 = this.f26349e;
            i6 = i9 - i7;
            int i10 = this.f26350f;
            i5 = i10 - i8;
            PointF pointF = this.f26351g;
            pointF.x = i9 / 2.0f;
            pointF.y = i10 / 2.0f;
        } else {
            i6 = 0;
            i5 = 0;
        }
        Runnable runnable = this.f26360p;
        if (runnable != null) {
            this.f26360p = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            if (this.f26353i) {
                m83a(drawable);
            }
            if (z || this.f26353i || this.f26352h) {
                m74b(i, i2, i3, i4);
            }
            if (this.f26353i) {
                this.f26353i = false;
            }
            if (this.f26352h) {
                this.f26352h = false;
            }
        } else if (z || this.f26352h || this.f26353i) {
            m80a(this.f26364t);
            float c = m67c(this.f26356l);
            float scale = getScale();
            float f = 1.0f;
            float min = Math.min(1.0f, 1.0f / c);
            m82a(drawable, this.f26356l);
            float c2 = m67c(this.f26356l);
            if (this.f26353i || this.f26352h) {
                Matrix matrix = this.f26358n;
                if (matrix != null) {
                    this.f26357m.set(matrix);
                    this.f26358n = null;
                    f = getScale();
                } else {
                    this.f26357m.reset();
                    f = m80a(this.f26364t);
                }
                setImageMatrix(getImageViewMatrix());
                if (f != getScale()) {
                    m77b(f);
                }
            } else if (z) {
                if (!this.f26348d) {
                    this.f26346b = -1.0f;
                }
                if (!this.f26347c) {
                    this.f26345a = -1.0f;
                }
                setImageMatrix(getImageViewMatrix());
                m76b(-i6, -i5);
                if (!this.f26361q) {
                    f = m80a(this.f26364t);
                    m77b(f);
                } else {
                    if (Math.abs(scale - min) > 0.001d) {
                        f = (c / c2) * scale;
                    }
                    m77b(f);
                }
            }
            this.f26361q = false;
            if (f > getMaxScale() || f < getMinScale()) {
                m77b(f);
            }
            m79a(true, true);
            if (this.f26353i) {
                m83a(drawable);
            }
            if (z || this.f26353i || this.f26352h) {
                m74b(i, i2, i3, i4);
            }
            if (this.f26352h) {
                this.f26352h = false;
            }
            if (this.f26353i) {
                this.f26353i = false;
            }
        }
    }

    /* renamed from: a */
    public void m96a() {
        this.f26357m = new Matrix();
        float a = m80a(this.f26364t);
        setImageMatrix(getImageViewMatrix());
        if (a != getScale()) {
            m77b(a);
        }
        postInvalidate();
    }

    /* renamed from: a */
    protected float m80a(EnumC6971a aVar) {
        if (aVar == EnumC6971a.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (aVar == EnumC6971a.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1.0f / m67c(this.f26356l));
        }
        return 1.0f / m67c(this.f26356l);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m88a(bitmap, (Matrix) null, -1.0f, -1.0f);
    }

    /* renamed from: a */
    public void m88a(Bitmap bitmap, Matrix matrix, float f, float f2) {
        if (bitmap != null) {
            m71b(new FastBitmapDrawable(bitmap), matrix, f, f2);
        } else {
            m71b((Drawable) null, matrix, f, f2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m71b(drawable, (Matrix) null, -1.0f, -1.0f);
    }

    /* renamed from: b */
    public void m71b(final Drawable drawable, final Matrix matrix, final float f, final float f2) {
        if (getWidth() <= 0) {
            this.f26360p = new Runnable() { // from class: it.sephiroth.android.library.imagezoom.a.1
                @Override // java.lang.Runnable
                public void run() {
                    ImageViewTouchBase.this.m71b(drawable, matrix, f, f2);
                }
            };
        } else {
            mo81a(drawable, matrix, f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo81a(Drawable drawable, Matrix matrix, float f, float f2) {
        if (drawable != null) {
            super.setImageDrawable(drawable);
        } else {
            this.f26356l.reset();
            super.setImageDrawable(null);
        }
        if (f == -1.0f || f2 == -1.0f) {
            this.f26346b = -1.0f;
            this.f26345a = -1.0f;
            this.f26348d = false;
            this.f26347c = false;
        } else {
            float min = Math.min(f, f2);
            float max = Math.max(min, f2);
            this.f26346b = min;
            this.f26345a = max;
            this.f26348d = true;
            this.f26347c = true;
            if (this.f26364t == EnumC6971a.FIT_TO_SCREEN || this.f26364t == EnumC6971a.FIT_IF_BIGGER) {
                if (this.f26346b >= 1.0f) {
                    this.f26348d = false;
                    this.f26346b = -1.0f;
                }
                if (this.f26345a <= 1.0f) {
                    this.f26347c = true;
                    this.f26345a = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.f26358n = new Matrix(matrix);
        }
        this.f26353i = true;
        requestLayout();
    }

    /* renamed from: a */
    protected void m83a(Drawable drawable) {
        m72b(drawable);
    }

    /* renamed from: a */
    protected void m90a(int i, int i2, int i3, int i4) {
        AbstractC6973c cVar = this.f26369y;
        if (cVar != null) {
            cVar.m63a(true, i, i2, i3, i4);
        }
    }

    /* renamed from: b */
    protected void m72b(Drawable drawable) {
        AbstractC6972b bVar = this.f26354j;
        if (bVar != null) {
            bVar.m64a(drawable);
        }
    }

    /* renamed from: b */
    protected void m74b(int i, int i2, int i3, int i4) {
        m90a(i, i2, i3, i4);
    }

    /* renamed from: b */
    protected float m78b() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 1.0f;
        }
        return Math.max(drawable.getIntrinsicWidth() / this.f26349e, drawable.getIntrinsicHeight() / this.f26350f) * 8.0f;
    }

    /* renamed from: c */
    protected float m70c() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        return Math.min(1.0f, 1.0f / m67c(this.f26356l));
    }

    public float getMaxScale() {
        if (this.f26345a == -1.0f) {
            this.f26345a = m78b();
        }
        return this.f26345a;
    }

    public float getMinScale() {
        if (this.f26346b == -1.0f) {
            this.f26346b = m70c();
        }
        return this.f26346b;
    }

    public Matrix getImageViewMatrix() {
        return m87a(this.f26357m);
    }

    /* renamed from: a */
    public Matrix m87a(Matrix matrix) {
        this.f26362r.set(this.f26356l);
        this.f26362r.postConcat(matrix);
        return this.f26362r;
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        Matrix imageMatrix = getImageMatrix();
        boolean z = (matrix == null && !imageMatrix.isIdentity()) || (matrix != null && !imageMatrix.equals(matrix));
        super.setImageMatrix(matrix);
        if (z) {
            m66d();
        }
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.f26357m);
    }

    /* renamed from: a */
    protected void m82a(Drawable drawable, Matrix matrix) {
        float f = this.f26349e;
        float f2 = this.f26350f;
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        matrix.reset();
        if (intrinsicWidth > f || intrinsicHeight > f2) {
            float min = Math.min(f / intrinsicWidth, f2 / intrinsicHeight);
            matrix.postScale(min, min);
            matrix.postTranslate((f - (intrinsicWidth * min)) / 2.0f, (f2 - (intrinsicHeight * min)) / 2.0f);
            return;
        }
        float min2 = Math.min(f / intrinsicWidth, f2 / intrinsicHeight);
        matrix.postScale(min2, min2);
        matrix.postTranslate((f - (intrinsicWidth * min2)) / 2.0f, (f2 - (intrinsicHeight * min2)) / 2.0f);
    }

    /* renamed from: a */
    protected float m86a(Matrix matrix, int i) {
        matrix.getValues(this.f26363s);
        return this.f26363s[i];
    }

    public RectF getBitmapRect() {
        return m73b(this.f26357m);
    }

    /* renamed from: b */
    protected RectF m73b(Matrix matrix) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        Matrix a = m87a(matrix);
        this.f26366v.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        a.mapRect(this.f26366v);
        return this.f26366v;
    }

    /* renamed from: c */
    protected float m67c(Matrix matrix) {
        return m86a(matrix, 0);
    }

    public float getScale() {
        return m67c(this.f26357m);
    }

    public float getBaseScale() {
        return m67c(this.f26356l);
    }

    /* renamed from: a */
    protected void m79a(boolean z, boolean z2) {
        if (getDrawable() != null) {
            RectF a = m85a(this.f26357m, z, z2);
            if (a.left != 0.0f || a.top != 0.0f) {
                m76b(a.left, a.top);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected android.graphics.RectF m85a(android.graphics.Matrix r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            android.graphics.drawable.Drawable r0 = r5.getDrawable()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>(r1, r1, r1, r1)
            return r6
        L_0x000d:
            android.graphics.RectF r0 = r5.f26367w
            r0.set(r1, r1, r1, r1)
            android.graphics.RectF r6 = r5.m73b(r6)
            float r0 = r6.height()
            float r2 = r6.width()
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L_0x0046
            int r8 = r5.f26350f
            float r8 = (float) r8
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 >= 0) goto L_0x002f
            float r8 = r8 - r0
            float r8 = r8 / r3
            float r0 = r6.top
            float r8 = r8 - r0
            goto L_0x0047
        L_0x002f:
            float r0 = r6.top
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x0039
            float r8 = r6.top
            float r8 = -r8
            goto L_0x0047
        L_0x0039:
            float r0 = r6.bottom
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0046
            int r8 = r5.f26350f
            float r8 = (float) r8
            float r0 = r6.bottom
            float r8 = r8 - r0
            goto L_0x0047
        L_0x0046:
            r8 = 0
        L_0x0047:
            if (r7 == 0) goto L_0x006c
            int r7 = r5.f26349e
            float r7 = (float) r7
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x0057
            float r7 = r7 - r2
            float r7 = r7 / r3
            float r6 = r6.left
            float r6 = r7 - r6
            goto L_0x006d
        L_0x0057:
            float r0 = r6.left
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x0061
            float r6 = r6.left
            float r6 = -r6
            goto L_0x006d
        L_0x0061:
            float r0 = r6.right
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x006c
            float r6 = r6.right
            float r6 = r7 - r6
            goto L_0x006d
        L_0x006c:
            r6 = 0
        L_0x006d:
            android.graphics.RectF r7 = r5.f26367w
            r7.set(r6, r8, r1, r1)
            android.graphics.RectF r6 = r5.f26367w
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: it.sephiroth.android.library.imagezoom.ImageViewTouchBase.m85a(android.graphics.Matrix, boolean, boolean):android.graphics.RectF");
    }

    /* renamed from: b */
    protected void m76b(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.f26357m.postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    /* renamed from: a */
    protected void m92a(float f, float f2, float f3) {
        this.f26357m.postScale(f, f, f2, f3);
        setImageMatrix(getImageViewMatrix());
    }

    protected PointF getCenter() {
        return this.f26351g;
    }

    /* renamed from: b */
    protected void m77b(float f) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        if (f < getMinScale()) {
            f = getMinScale();
        }
        PointF center = getCenter();
        m75b(f, center.x, center.y);
    }

    /* renamed from: c */
    public void m68c(float f, float f2) {
        PointF center = getCenter();
        m91a(f, center.x, center.y, f2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m75b(float f, float f2, float f3) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        m92a(f / getScale(), f2, f3);
        m69c(getScale());
        m79a(true, true);
    }

    /* renamed from: d */
    public void m65d(float f, float f2) {
        m95a(f, f2);
    }

    /* renamed from: a */
    protected void m95a(double d, double d2) {
        RectF bitmapRect = getBitmapRect();
        this.f26368x.set((float) d, (float) d2, 0.0f, 0.0f);
        m84a(bitmapRect, this.f26368x);
        m76b(this.f26368x.left, this.f26368x.top);
        m79a(true, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m84a(RectF rectF, RectF rectF2) {
        if (rectF != null) {
            if (rectF.top >= 0.0f && rectF.bottom <= this.f26350f) {
                rectF2.top = 0.0f;
            }
            if (rectF.left >= 0.0f && rectF.right <= this.f26349e) {
                rectF2.left = 0.0f;
            }
            if (rectF.top + rectF2.top >= 0.0f && rectF.bottom > this.f26350f) {
                rectF2.top = (int) (0.0f - rectF.top);
            }
            if (rectF.bottom + rectF2.top <= this.f26350f + 0 && rectF.top < 0.0f) {
                rectF2.top = (int) ((this.f26350f + 0) - rectF.bottom);
            }
            if (rectF.left + rectF2.left >= 0.0f) {
                rectF2.left = (int) (0.0f - rectF.left);
            }
            float f = rectF.right + rectF2.left;
            int i = this.f26349e;
            if (f <= i + 0) {
                rectF2.left = (int) ((i + 0) - rectF.right);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m93a(float f, float f2, final double d) {
        final double d2 = f;
        final double d3 = f2;
        final long currentTimeMillis = System.currentTimeMillis();
        this.f26359o.post(new Runnable() { // from class: it.sephiroth.android.library.imagezoom.a.2

            /* renamed from: a */
            double f26375a = 0.0d;

            /* renamed from: b */
            double f26376b = 0.0d;

            @Override // java.lang.Runnable
            public void run() {
                double min = Math.min(d, System.currentTimeMillis() - currentTimeMillis);
                double a = ImageViewTouchBase.this.f26355k.mo109a(min, 0.0d, d2, d);
                double a2 = ImageViewTouchBase.this.f26355k.mo109a(min, 0.0d, d3, d);
                ImageViewTouchBase.this.m95a(a - this.f26375a, a2 - this.f26376b);
                this.f26375a = a;
                this.f26376b = a2;
                if (min < d) {
                    ImageViewTouchBase.this.f26359o.post(this);
                    return;
                }
                ImageViewTouchBase aVar = ImageViewTouchBase.this;
                RectF a3 = aVar.m85a(aVar.f26357m, true, true);
                if (a3.left != 0.0f || a3.top != 0.0f) {
                    ImageViewTouchBase.this.m65d(a3.left, a3.top);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m91a(float f, float f2, float f3, final float f4) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        final long currentTimeMillis = System.currentTimeMillis();
        final float scale = getScale();
        final float f5 = f - scale;
        Matrix matrix = new Matrix(this.f26357m);
        matrix.postScale(f, f, f2, f3);
        RectF a = m85a(matrix, true, true);
        final float f6 = f2 + (a.left * f);
        final float f7 = f3 + (a.top * f);
        this.f26359o.post(new Runnable() { // from class: it.sephiroth.android.library.imagezoom.a.3
            @Override // java.lang.Runnable
            public void run() {
                float min = Math.min(f4, (float) (System.currentTimeMillis() - currentTimeMillis));
                ImageViewTouchBase.this.m75b(scale + ((float) ImageViewTouchBase.this.f26355k.mo108b(min, 0.0d, f5, f4)), f6, f7);
                if (min < f4) {
                    ImageViewTouchBase.this.f26359o.post(this);
                    return;
                }
                ImageViewTouchBase aVar = ImageViewTouchBase.this;
                aVar.mo94a(aVar.getScale());
                ImageViewTouchBase.this.m79a(true, true);
            }
        });
    }
}
