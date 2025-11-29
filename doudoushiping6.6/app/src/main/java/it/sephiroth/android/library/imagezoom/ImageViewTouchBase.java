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
import it.sephiroth.android.library.easing.AbstractC18614e;
import it.sephiroth.android.library.easing.C18613d;
import it.sephiroth.android.library.imagezoom.p473a.C18633a;
import it.sephiroth.android.library.imagezoom.p474b.AbstractC18635a;

/* loaded from: classes.dex */
public abstract class ImageViewTouchBase extends ImageView implements AbstractC18635a {

    /* renamed from: l */
    public static final String f59255l = "1.0.4";

    /* renamed from: m */
    public static final String f59256m = "ImageViewTouchBase";

    /* renamed from: n */
    protected static final boolean f59257n = false;

    /* renamed from: o */
    public static final float f59258o = -1.0f;

    /* renamed from: A */
    protected RectF f59259A;

    /* renamed from: B */
    protected RectF f59260B;

    /* renamed from: C */
    protected RectF f59261C;

    /* renamed from: a */
    private float f59262a;

    /* renamed from: b */
    private float f59263b;

    /* renamed from: c */
    private boolean f59264c;

    /* renamed from: d */
    private boolean f59265d;

    /* renamed from: e */
    private int f59266e;

    /* renamed from: f */
    private int f59267f;

    /* renamed from: g */
    private PointF f59268g;

    /* renamed from: h */
    private boolean f59269h;

    /* renamed from: i */
    private boolean f59270i;

    /* renamed from: j */
    private AbstractC18630a f59271j;

    /* renamed from: k */
    private AbstractC18631b f59272k;

    /* renamed from: p */
    protected AbstractC18614e f59273p;

    /* renamed from: q */
    protected Matrix f59274q;

    /* renamed from: r */
    protected Matrix f59275r;

    /* renamed from: s */
    protected Matrix f59276s;

    /* renamed from: t */
    protected Handler f59277t;

    /* renamed from: u */
    protected Runnable f59278u;

    /* renamed from: v */
    protected boolean f59279v;

    /* renamed from: w */
    protected final Matrix f59280w;

    /* renamed from: x */
    protected final float[] f59281x;

    /* renamed from: y */
    protected DisplayType f59282y;

    /* renamed from: z */
    protected final int f59283z;

    /* loaded from: classes.dex */
    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER
    }

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouchBase$a */
    /* loaded from: classes.dex */
    public interface AbstractC18630a {
        /* renamed from: a */
        void m14997a(Drawable drawable);
    }

    /* renamed from: it.sephiroth.android.library.imagezoom.ImageViewTouchBase$b */
    /* loaded from: classes.dex */
    public interface AbstractC18631b {
        /* renamed from: a */
        void m14996a(boolean z, int i, int i2, int i3, int i4);
    }

    /* renamed from: a */
    protected void mo15029a(float f) {
    }

    /* renamed from: c */
    protected void m15005c(float f) {
    }

    /* renamed from: f */
    protected void m14998f() {
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f59273p = new C18613d();
        this.f59274q = new Matrix();
        this.f59275r = new Matrix();
        this.f59277t = new Handler();
        this.f59278u = null;
        this.f59279v = false;
        this.f59262a = -1.0f;
        this.f59263b = -1.0f;
        this.f59280w = new Matrix();
        this.f59281x = new float[9];
        this.f59266e = -1;
        this.f59267f = -1;
        this.f59268g = new PointF();
        this.f59282y = DisplayType.NONE;
        this.f59283z = 200;
        this.f59259A = new RectF();
        this.f59260B = new RectF();
        this.f59261C = new RectF();
        mo15024a(context, attributeSet, i);
    }

    public void setOnDrawableChangedListener(AbstractC18630a aVar) {
        this.f59271j = aVar;
    }

    public void setOnLayoutChangeListener(AbstractC18631b bVar) {
        this.f59272k = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo15024a(Context context, AttributeSet attributeSet, int i) {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w(f59256m, "Unsupported scaletype. Only MATRIX can be used");
        }
    }

    /* renamed from: a */
    public void m15031a() {
        setImageBitmap(null);
    }

    public void setDisplayType(DisplayType displayType) {
        if (displayType != this.f59282y) {
            this.f59279v = false;
            this.f59282y = displayType;
            this.f59269h = true;
            requestLayout();
        }
    }

    public DisplayType getDisplayType() {
        return this.f59282y;
    }

    protected void setMinScale(float f) {
        this.f59263b = f;
    }

    protected void setMaxScale(float f) {
        this.f59262a = f;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        float f;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int i7 = this.f59266e;
            int i8 = this.f59267f;
            this.f59266e = i3 - i;
            this.f59267f = i4 - i2;
            int i9 = this.f59266e;
            i6 = i9 - i7;
            int i10 = this.f59267f;
            i5 = i10 - i8;
            PointF pointF = this.f59268g;
            pointF.x = i9 / 2.0f;
            pointF.y = i10 / 2.0f;
        } else {
            i6 = 0;
            i5 = 0;
        }
        Runnable runnable = this.f59278u;
        if (runnable != null) {
            this.f59278u = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            if (this.f59270i) {
                m15019a(drawable);
            }
            if (z || this.f59270i || this.f59269h) {
                m15010b(i, i2, i3, i4);
            }
            if (this.f59270i) {
                this.f59270i = false;
            }
            if (this.f59269h) {
                this.f59269h = false;
            }
        } else if (z || this.f59269h || this.f59270i) {
            m15016a(this.f59282y);
            float d = m15000d(this.f59274q);
            float scale = getScale();
            float f2 = 1.0f;
            float min = Math.min(1.0f, 1.0f / d);
            m15018a(drawable, this.f59274q);
            float d2 = m15000d(this.f59274q);
            if (this.f59270i || this.f59269h) {
                Matrix matrix = this.f59276s;
                if (matrix != null) {
                    this.f59275r.set(matrix);
                    this.f59276s = null;
                    f = getScale();
                } else {
                    this.f59275r.reset();
                    f = m15016a(this.f59282y);
                }
                f2 = f;
                setImageMatrix(getImageViewMatrix());
                if (f2 != getScale()) {
                    m15013b(f2);
                }
            } else if (z) {
                if (!this.f59265d) {
                    this.f59263b = -1.0f;
                }
                if (!this.f59264c) {
                    this.f59262a = -1.0f;
                }
                setImageMatrix(getImageViewMatrix());
                m15012b(-i6, -i5);
                if (!this.f59279v) {
                    f2 = m15016a(this.f59282y);
                    m15013b(f2);
                } else {
                    if (Math.abs(scale - min) > 0.001d) {
                        f2 = (d / d2) * scale;
                    }
                    m15013b(f2);
                }
            }
            this.f59279v = false;
            if (f2 > getMaxScale() || f2 < getMinScale()) {
                m15013b(f2);
            }
            m15015a(true, true);
            if (this.f59270i) {
                m15019a(drawable);
            }
            if (z || this.f59270i || this.f59269h) {
                m15010b(i, i2, i3, i4);
            }
            if (this.f59269h) {
                this.f59269h = false;
            }
            if (this.f59270i) {
                this.f59270i = false;
            }
        }
    }

    /* renamed from: b */
    public void m15014b() {
        this.f59270i = true;
        requestLayout();
    }

    /* renamed from: c */
    public void m15006c() {
        this.f59275r = new Matrix();
        float a = m15016a(this.f59282y);
        setImageMatrix(getImageViewMatrix());
        if (a != getScale()) {
            m15013b(a);
        }
        postInvalidate();
    }

    /* renamed from: a */
    protected float m15016a(DisplayType displayType) {
        if (displayType == DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (displayType == DisplayType.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1.0f / m15000d(this.f59274q));
        }
        return 1.0f / m15000d(this.f59274q);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, null, -1.0f, -1.0f);
    }

    public void setImageBitmap(Bitmap bitmap, Matrix matrix, float f, float f2) {
        if (bitmap != null) {
            setImageDrawable(new C18633a(bitmap), matrix, f, f2);
        } else {
            setImageDrawable(null, matrix, f, f2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, null, -1.0f, -1.0f);
    }

    public void setImageDrawable(final Drawable drawable, final Matrix matrix, final float f, final float f2) {
        if (getWidth() <= 0) {
            this.f59278u = new Runnable() { // from class: it.sephiroth.android.library.imagezoom.ImageViewTouchBase.1
                @Override // java.lang.Runnable
                public void run() {
                    ImageViewTouchBase.this.setImageDrawable(drawable, matrix, f, f2);
                }
            };
        } else {
            mo15017a(drawable, matrix, f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo15017a(Drawable drawable, Matrix matrix, float f, float f2) {
        if (drawable != null) {
            super.setImageDrawable(drawable);
        } else {
            this.f59274q.reset();
            super.setImageDrawable(null);
        }
        if (f == -1.0f || f2 == -1.0f) {
            this.f59263b = -1.0f;
            this.f59262a = -1.0f;
            this.f59265d = false;
            this.f59264c = false;
        } else {
            float min = Math.min(f, f2);
            float max = Math.max(min, f2);
            this.f59263b = min;
            this.f59262a = max;
            this.f59265d = true;
            this.f59264c = true;
            if (this.f59282y == DisplayType.FIT_TO_SCREEN || this.f59282y == DisplayType.FIT_IF_BIGGER) {
                if (this.f59263b >= 1.0f) {
                    this.f59265d = false;
                    this.f59263b = -1.0f;
                }
                if (this.f59262a <= 1.0f) {
                    this.f59264c = true;
                    this.f59262a = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.f59276s = new Matrix(matrix);
        }
        this.f59270i = true;
        requestLayout();
    }

    /* renamed from: a */
    protected void m15019a(Drawable drawable) {
        m15008b(drawable);
    }

    /* renamed from: a */
    protected void m15025a(int i, int i2, int i3, int i4) {
        AbstractC18631b bVar = this.f59272k;
        if (bVar != null) {
            bVar.m14996a(true, i, i2, i3, i4);
        }
    }

    /* renamed from: b */
    protected void m15008b(Drawable drawable) {
        AbstractC18630a aVar = this.f59271j;
        if (aVar != null) {
            aVar.m14997a(drawable);
        }
    }

    /* renamed from: b */
    protected void m15010b(int i, int i2, int i3, int i4) {
        m15025a(i, i2, i3, i4);
    }

    /* renamed from: d */
    protected float m15002d() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 1.0f;
        }
        return Math.max(drawable.getIntrinsicWidth() / this.f59266e, drawable.getIntrinsicHeight() / this.f59267f) * 8.0f;
    }

    /* renamed from: e */
    protected float m14999e() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        return Math.min(1.0f, 1.0f / m15000d(this.f59274q));
    }

    public float getMaxScale() {
        if (this.f59262a == -1.0f) {
            this.f59262a = m15002d();
        }
        return this.f59262a;
    }

    public float getMinScale() {
        if (this.f59263b == -1.0f) {
            this.f59263b = m14999e();
        }
        return this.f59263b;
    }

    public Matrix getImageViewMatrix() {
        return m15023a(this.f59275r);
    }

    /* renamed from: a */
    public Matrix m15023a(Matrix matrix) {
        this.f59280w.set(this.f59274q);
        this.f59280w.postConcat(matrix);
        return this.f59280w;
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        Matrix imageMatrix = getImageMatrix();
        boolean z = (matrix == null && !imageMatrix.isIdentity()) || (matrix != null && !imageMatrix.equals(matrix));
        super.setImageMatrix(matrix);
        if (z) {
            m14998f();
        }
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.f59275r);
    }

    /* renamed from: a */
    protected void m15018a(Drawable drawable, Matrix matrix) {
        float f = this.f59266e;
        float f2 = this.f59267f;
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

    /* renamed from: b */
    protected void m15007b(Drawable drawable, Matrix matrix) {
        float f = this.f59266e;
        float f2 = this.f59267f;
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        matrix.reset();
        float min = Math.min(f / intrinsicWidth, f2 / intrinsicHeight);
        matrix.postScale(min, min);
        matrix.postTranslate((f - (intrinsicWidth * min)) / 2.0f, (f2 - (intrinsicHeight * min)) / 2.0f);
    }

    /* renamed from: a */
    protected float m15022a(Matrix matrix, int i) {
        matrix.getValues(this.f59281x);
        return this.f59281x[i];
    }

    /* renamed from: b */
    public void m15009b(Matrix matrix) {
        float a = m15022a(matrix, 0);
        float a2 = m15022a(matrix, 4);
        float a3 = m15022a(matrix, 2);
        float a4 = m15022a(matrix, 5);
        Log.d(f59256m, "matrix: { x: " + a3 + ", y: " + a4 + ", scalex: " + a + ", scaley: " + a2 + " }");
    }

    public RectF getBitmapRect() {
        return m15003c(this.f59275r);
    }

    /* renamed from: c */
    protected RectF m15003c(Matrix matrix) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        Matrix a = m15023a(matrix);
        this.f59259A.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        a.mapRect(this.f59259A);
        return this.f59259A;
    }

    /* renamed from: d */
    protected float m15000d(Matrix matrix) {
        return m15022a(matrix, 0);
    }

    public float getScale() {
        return m15000d(this.f59275r);
    }

    public float getBaseScale() {
        return m15000d(this.f59274q);
    }

    /* renamed from: a */
    protected void m15015a(boolean z, boolean z2) {
        if (getDrawable() != null) {
            RectF a = m15021a(this.f59275r, z, z2);
            if (a.left != 0.0f || a.top != 0.0f) {
                m15012b(a.left, a.top);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected android.graphics.RectF m15021a(android.graphics.Matrix r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            android.graphics.drawable.Drawable r0 = r5.getDrawable()
            r1 = 0
            if (r0 != 0) goto Ld
            android.graphics.RectF r6 = new android.graphics.RectF
            r6.<init>(r1, r1, r1, r1)
            return r6
        Ld:
            android.graphics.RectF r0 = r5.f59260B
            r0.set(r1, r1, r1, r1)
            android.graphics.RectF r6 = r5.m15003c(r6)
            float r0 = r6.height()
            float r2 = r6.width()
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L45
            int r8 = r5.f59267f
            float r8 = (float) r8
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 >= 0) goto L2f
            float r8 = r8 - r0
            float r8 = r8 / r3
            float r0 = r6.top
        L2d:
            float r8 = r8 - r0
            goto L46
        L2f:
            float r0 = r6.top
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L39
            float r8 = r6.top
            float r8 = -r8
            goto L46
        L39:
            float r0 = r6.bottom
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 >= 0) goto L45
            int r8 = r5.f59267f
            float r8 = (float) r8
            float r0 = r6.bottom
            goto L2d
        L45:
            r8 = 0
        L46:
            if (r7 == 0) goto L69
            int r7 = r5.f59266e
            float r7 = (float) r7
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 >= 0) goto L56
            float r7 = r7 - r2
            float r7 = r7 / r3
            float r6 = r6.left
        L53:
            float r6 = r7 - r6
            goto L6a
        L56:
            float r0 = r6.left
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L60
            float r6 = r6.left
            float r6 = -r6
            goto L6a
        L60:
            float r0 = r6.right
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 >= 0) goto L69
            float r6 = r6.right
            goto L53
        L69:
            r6 = 0
        L6a:
            android.graphics.RectF r7 = r5.f59260B
            r7.set(r6, r8, r1, r1)
            android.graphics.RectF r6 = r5.f59260B
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: it.sephiroth.android.library.imagezoom.ImageViewTouchBase.m15021a(android.graphics.Matrix, boolean, boolean):android.graphics.RectF");
    }

    /* renamed from: b */
    protected void m15012b(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.f59275r.postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    /* renamed from: a */
    protected void m15027a(float f, float f2, float f3) {
        this.f59275r.postScale(f, f, f2, f3);
        setImageMatrix(getImageViewMatrix());
    }

    protected PointF getCenter() {
        return this.f59268g;
    }

    /* renamed from: b */
    protected void m15013b(float f) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        if (f < getMinScale()) {
            f = getMinScale();
        }
        PointF center = getCenter();
        m15011b(f, center.x, center.y);
    }

    /* renamed from: c */
    public void m15004c(float f, float f2) {
        PointF center = getCenter();
        m15026a(f, center.x, center.y, f2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m15011b(float f, float f2, float f3) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        m15027a(f / getScale(), f2, f3);
        m15005c(getScale());
        m15015a(true, true);
    }

    /* renamed from: d */
    public void m15001d(float f, float f2) {
        m15030a(f, f2);
    }

    /* renamed from: a */
    protected void m15030a(double d, double d2) {
        RectF bitmapRect = getBitmapRect();
        this.f59261C.set((float) d, (float) d2, 0.0f, 0.0f);
        m15020a(bitmapRect, this.f59261C);
        m15012b(this.f59261C.left, this.f59261C.top);
        m15015a(true, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m15020a(RectF rectF, RectF rectF2) {
        if (rectF != null) {
            if (rectF.top >= 0.0f && rectF.bottom <= this.f59267f) {
                rectF2.top = 0.0f;
            }
            if (rectF.left >= 0.0f && rectF.right <= this.f59266e) {
                rectF2.left = 0.0f;
            }
            if (rectF.top + rectF2.top >= 0.0f && rectF.bottom > this.f59267f) {
                rectF2.top = (int) (0.0f - rectF.top);
            }
            if (rectF.bottom + rectF2.top <= this.f59267f + 0 && rectF.top < 0.0f) {
                rectF2.top = (int) ((this.f59267f + 0) - rectF.bottom);
            }
            if (rectF.left + rectF2.left >= 0.0f) {
                rectF2.left = (int) (0.0f - rectF.left);
            }
            float f = rectF.right + rectF2.left;
            int i = this.f59266e;
            if (f <= i + 0) {
                rectF2.left = (int) ((i + 0) - rectF.right);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m15028a(float f, float f2, final double d) {
        final double d2 = f;
        final double d3 = f2;
        final long currentTimeMillis = System.currentTimeMillis();
        this.f59277t.post(new Runnable() { // from class: it.sephiroth.android.library.imagezoom.ImageViewTouchBase.2

            /* renamed from: a */
            double f59289a = 0.0d;

            /* renamed from: b */
            double f59290b = 0.0d;

            @Override // java.lang.Runnable
            public void run() {
                double min = Math.min(d, System.currentTimeMillis() - currentTimeMillis);
                double a = ImageViewTouchBase.this.f59273p.mo15045a(min, 0.0d, d2, d);
                double a2 = ImageViewTouchBase.this.f59273p.mo15045a(min, 0.0d, d3, d);
                ImageViewTouchBase.this.m15030a(a - this.f59289a, a2 - this.f59290b);
                this.f59289a = a;
                this.f59290b = a2;
                if (min < d) {
                    ImageViewTouchBase.this.f59277t.post(this);
                    return;
                }
                ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
                RectF a3 = imageViewTouchBase.m15021a(imageViewTouchBase.f59275r, true, true);
                if (a3.left != 0.0f || a3.top != 0.0f) {
                    ImageViewTouchBase.this.m15001d(a3.left, a3.top);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m15026a(float f, float f2, float f3, final float f4) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        final long currentTimeMillis = System.currentTimeMillis();
        final float scale = getScale();
        final float f5 = f - scale;
        Matrix matrix = new Matrix(this.f59275r);
        matrix.postScale(f, f, f2, f3);
        RectF a = m15021a(matrix, true, true);
        final float f6 = f2 + (a.left * f);
        final float f7 = f3 + (a.top * f);
        this.f59277t.post(new Runnable() { // from class: it.sephiroth.android.library.imagezoom.ImageViewTouchBase.3
            @Override // java.lang.Runnable
            public void run() {
                float min = Math.min(f4, (float) (System.currentTimeMillis() - currentTimeMillis));
                ImageViewTouchBase.this.m15011b(scale + ((float) ImageViewTouchBase.this.f59273p.mo15043c(min, 0.0d, f5, f4)), f6, f7);
                if (min < f4) {
                    ImageViewTouchBase.this.f59277t.post(this);
                    return;
                }
                ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
                imageViewTouchBase.mo15029a(imageViewTouchBase.getScale());
                ImageViewTouchBase.this.m15015a(true, true);
            }
        });
    }

    @Override // it.sephiroth.android.library.imagezoom.p474b.AbstractC18635a
    /* renamed from: g */
    public void mo14991g() {
        m15031a();
    }
}
