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

/* loaded from: classes2.dex */
public abstract class ImageViewTouchBase extends ImageView implements pt {
    protected mt a;
    protected Matrix b;
    protected Matrix c;
    protected Matrix d;
    protected Handler e;
    protected Runnable f;
    protected boolean g;
    private float h;
    private float i;
    private boolean j;
    private boolean k;
    protected final Matrix l;
    protected final float[] m;
    private int n;
    private int o;
    private PointF p;

    /* renamed from: q  reason: collision with root package name */
    protected DisplayType f279q;
    private boolean r;
    private boolean s;
    protected RectF t;
    protected RectF u;
    protected RectF v;
    private d w;
    private e x;

    /* loaded from: classes2.dex */
    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        final /* synthetic */ Drawable a;
        final /* synthetic */ Matrix b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;

        a(Drawable drawable, Matrix matrix, float f, float f2) {
            this.a = drawable;
            this.b = matrix;
            this.c = f;
            this.d = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageViewTouchBase.this.setImageDrawable(this.a, this.b, this.c, this.d);
        }
    }

    /* loaded from: classes2.dex */
    class b implements Runnable {
        double a = 0.0d;
        double b = 0.0d;
        final /* synthetic */ double c;
        final /* synthetic */ long d;
        final /* synthetic */ double e;
        final /* synthetic */ double f;

        b(double d, long j, double d2, double d3) {
            this.c = d;
            this.d = j;
            this.e = d2;
            this.f = d3;
        }

        @Override // java.lang.Runnable
        public void run() {
            double min = Math.min(this.c, System.currentTimeMillis() - this.d);
            double b = ImageViewTouchBase.this.a.b(min, 0.0d, this.e, this.c);
            double b2 = ImageViewTouchBase.this.a.b(min, 0.0d, this.f, this.c);
            ImageViewTouchBase.this.a(b - this.a, b2 - this.b);
            this.a = b;
            this.b = b2;
            if (min < this.c) {
                ImageViewTouchBase.this.e.post(this);
                return;
            }
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            RectF a = imageViewTouchBase.a(imageViewTouchBase.c, true, true);
            if (a.left != 0.0f || a.top != 0.0f) {
                ImageViewTouchBase.this.b(a.left, a.top);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        final /* synthetic */ float a;
        final /* synthetic */ long b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;
        final /* synthetic */ float f;

        c(float f, long j, float f2, float f3, float f4, float f5) {
            this.a = f;
            this.b = j;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f = f5;
        }

        @Override // java.lang.Runnable
        public void run() {
            float min = Math.min(this.a, (float) (System.currentTimeMillis() - this.b));
            ImageViewTouchBase.this.b(this.d + ((float) ImageViewTouchBase.this.a.a(min, 0.0d, this.c, this.a)), this.e, this.f);
            if (min < this.a) {
                ImageViewTouchBase.this.e.post(this);
                return;
            }
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            imageViewTouchBase.b(imageViewTouchBase.getScale());
            ImageViewTouchBase.this.a(true, true);
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(Drawable drawable);
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(boolean z, int i, int i2, int i3, int i4);
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    protected void a(float f) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Context context, AttributeSet attributeSet, int i) {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected void b(float f) {
    }

    protected void b(Drawable drawable) {
        a(drawable);
    }

    protected float c(Matrix matrix) {
        return a(matrix, 0);
    }

    protected void c() {
    }

    public void d() {
        this.s = true;
        requestLayout();
    }

    public void e() {
        this.c = new Matrix();
        float a2 = a(this.f279q);
        setImageMatrix(getImageViewMatrix());
        if (a2 != getScale()) {
            c(a2);
        }
        postInvalidate();
    }

    public float getBaseScale() {
        return c(this.b);
    }

    public RectF getBitmapRect() {
        return a(this.c);
    }

    protected PointF getCenter() {
        return this.p;
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.c);
    }

    public DisplayType getDisplayType() {
        return this.f279q;
    }

    public Matrix getImageViewMatrix() {
        return b(this.c);
    }

    public float getMaxScale() {
        if (this.h == -1.0f) {
            this.h = a();
        }
        return this.h;
    }

    public float getMinScale() {
        if (this.i == -1.0f) {
            this.i = b();
        }
        return this.i;
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return c(this.c);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        float f;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int i7 = this.n;
            int i8 = this.o;
            this.n = i3 - i;
            this.o = i4 - i2;
            int i9 = this.n;
            i6 = i9 - i7;
            int i10 = this.o;
            i5 = i10 - i8;
            PointF pointF = this.p;
            pointF.x = i9 / 2.0f;
            pointF.y = i10 / 2.0f;
        } else {
            i6 = 0;
            i5 = 0;
        }
        Runnable runnable = this.f;
        if (runnable != null) {
            this.f = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            if (this.s) {
                b(drawable);
            }
            if (z || this.s || this.r) {
                b(i, i2, i3, i4);
            }
            if (this.s) {
                this.s = false;
            }
            if (this.r) {
                this.r = false;
            }
        } else if (z || this.r || this.s) {
            a(this.f279q);
            float c2 = c(this.b);
            float scale = getScale();
            float f2 = 1.0f;
            float min = Math.min(1.0f, 1.0f / c2);
            a(drawable, this.b);
            float c3 = c(this.b);
            if (this.s || this.r) {
                Matrix matrix = this.d;
                if (matrix != null) {
                    this.c.set(matrix);
                    this.d = null;
                    f = getScale();
                } else {
                    this.c.reset();
                    f = a(this.f279q);
                }
                f2 = f;
                setImageMatrix(getImageViewMatrix());
                if (f2 != getScale()) {
                    c(f2);
                }
            } else if (z) {
                if (!this.k) {
                    this.i = -1.0f;
                }
                if (!this.j) {
                    this.h = -1.0f;
                }
                setImageMatrix(getImageViewMatrix());
                a(-i6, -i5);
                if (!this.g) {
                    f2 = a(this.f279q);
                    c(f2);
                } else {
                    if (Math.abs(scale - min) > 0.001d) {
                        f2 = (c2 / c3) * scale;
                    }
                    c(f2);
                }
            }
            this.g = false;
            if (f2 > getMaxScale() || f2 < getMinScale()) {
                c(f2);
            }
            a(true, true);
            if (this.s) {
                b(drawable);
            }
            if (z || this.s || this.r) {
                b(i, i2, i3, i4);
            }
            if (this.r) {
                this.r = false;
            }
            if (this.s) {
                this.s = false;
            }
        }
    }

    public void setDisplayType(DisplayType displayType) {
        if (displayType != this.f279q) {
            this.g = false;
            this.f279q = displayType;
            this.r = true;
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
            c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    protected void setMaxScale(float f) {
        this.h = f;
    }

    protected void setMinScale(float f) {
        this.i = f;
    }

    public void setOnDrawableChangedListener(d dVar) {
        this.w = dVar;
    }

    public void setOnLayoutChangeListener(e eVar) {
        this.x = eVar;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("ImageViewTouchBase", "Unsupported scaletype. Only MATRIX can be used");
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected float a(DisplayType displayType) {
        if (displayType == DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (displayType == DisplayType.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1.0f / c(this.b));
        }
        return 1.0f / c(this.b);
    }

    protected void b(int i, int i2, int i3, int i4) {
        a(i, i2, i3, i4);
    }

    protected void c(float f) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        if (f < getMinScale()) {
            f = getMinScale();
        }
        PointF center = getCenter();
        b(f, center.x, center.y);
    }

    public void setImageBitmap(Bitmap bitmap, Matrix matrix, float f, float f2) {
        if (bitmap != null) {
            setImageDrawable(new nt(bitmap), matrix, f, f2);
        } else {
            setImageDrawable(null, matrix, f, f2);
        }
    }

    public void setImageDrawable(Drawable drawable, Matrix matrix, float f, float f2) {
        if (getWidth() <= 0) {
            this.f = new a(drawable, matrix, f, f2);
        } else {
            a(drawable, matrix, f, f2);
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new lt();
        this.b = new Matrix();
        this.c = new Matrix();
        this.e = new Handler();
        this.f = null;
        this.g = false;
        this.h = -1.0f;
        this.i = -1.0f;
        this.l = new Matrix();
        this.m = new float[9];
        this.n = -1;
        this.o = -1;
        this.p = new PointF();
        this.f279q = DisplayType.NONE;
        this.t = new RectF();
        this.u = new RectF();
        this.v = new RectF();
        a(context, attributeSet, i);
    }

    protected float b() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        return Math.min(1.0f, 1.0f / c(this.b));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Drawable drawable, Matrix matrix, float f, float f2) {
        if (drawable != null) {
            super.setImageDrawable(drawable);
        } else {
            this.b.reset();
            super.setImageDrawable(null);
        }
        if (f == -1.0f || f2 == -1.0f) {
            this.i = -1.0f;
            this.h = -1.0f;
            this.k = false;
            this.j = false;
        } else {
            float min = Math.min(f, f2);
            float max = Math.max(min, f2);
            this.i = min;
            this.h = max;
            this.k = true;
            this.j = true;
            DisplayType displayType = this.f279q;
            if (displayType == DisplayType.FIT_TO_SCREEN || displayType == DisplayType.FIT_IF_BIGGER) {
                if (this.i >= 1.0f) {
                    this.k = false;
                    this.i = -1.0f;
                }
                if (this.h <= 1.0f) {
                    this.j = true;
                    this.h = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.d = new Matrix(matrix);
        }
        this.s = true;
        requestLayout();
    }

    public Matrix b(Matrix matrix) {
        this.l.set(this.b);
        this.l.postConcat(matrix);
        return this.l;
    }

    public void c(float f, float f2) {
        PointF center = getCenter();
        a(f, center.x, center.y, f2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(float f, float f2, float f3) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        a(f / getScale(), f2, f3);
        a(getScale());
        a(true, true);
    }

    public void b(float f, float f2) {
        a(f, f2);
    }

    protected void a(int i, int i2, int i3, int i4) {
        e eVar = this.x;
        if (eVar != null) {
            eVar.a(true, i, i2, i3, i4);
        }
    }

    protected void a(Drawable drawable) {
        d dVar = this.w;
        if (dVar != null) {
            dVar.a(drawable);
        }
    }

    protected float a() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 1.0f;
        }
        return Math.max(drawable.getIntrinsicWidth() / this.n, drawable.getIntrinsicHeight() / this.o) * 8.0f;
    }

    protected void a(Drawable drawable, Matrix matrix) {
        float f = this.n;
        float f2 = this.o;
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

    protected float a(Matrix matrix, int i) {
        matrix.getValues(this.m);
        return this.m[i];
    }

    protected RectF a(Matrix matrix) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        Matrix b2 = b(matrix);
        this.t.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        b2.mapRect(this.t);
        return this.t;
    }

    protected void a(boolean z, boolean z2) {
        if (getDrawable() != null) {
            RectF a2 = a(this.c, z, z2);
            if (a2.left != 0.0f || a2.top != 0.0f) {
                a(a2.left, a2.top);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
        if (r7 < r8) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected RectF a(Matrix matrix, boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        if (getDrawable() == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        this.u.set(0.0f, 0.0f, 0.0f, 0.0f);
        RectF a2 = a(matrix);
        float height = a2.height();
        float width = a2.width();
        if (z2) {
            int i = this.o;
            float f4 = i;
            if (height < f4) {
                f = ((f4 - height) / 2.0f) - a2.top;
            } else {
                float f5 = a2.top;
                if (f5 > 0.0f) {
                    f = -f5;
                } else {
                    float f6 = a2.bottom;
                    if (f6 < f4) {
                        f = i - f6;
                    }
                }
            }
            if (z) {
                float f7 = this.n;
                if (width < f7) {
                    f7 = (f7 - width) / 2.0f;
                    f3 = a2.left;
                } else {
                    float f8 = a2.left;
                    if (f8 > 0.0f) {
                        f2 = -f8;
                        this.u.set(f2, f, 0.0f, 0.0f);
                        return this.u;
                    }
                    f3 = a2.right;
                }
                f2 = f7 - f3;
                this.u.set(f2, f, 0.0f, 0.0f);
                return this.u;
            }
            f2 = 0.0f;
            this.u.set(f2, f, 0.0f, 0.0f);
            return this.u;
        }
        f = 0.0f;
        if (z) {
        }
        f2 = 0.0f;
        this.u.set(f2, f, 0.0f, 0.0f);
        return this.u;
    }

    protected void a(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.c.postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    protected void a(float f, float f2, float f3) {
        this.c.postScale(f, f, f2, f3);
        setImageMatrix(getImageViewMatrix());
    }

    protected void a(double d2, double d3) {
        RectF bitmapRect = getBitmapRect();
        this.v.set((float) d2, (float) d3, 0.0f, 0.0f);
        a(bitmapRect, this.v);
        RectF rectF = this.v;
        a(rectF.left, rectF.top);
        a(true, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(RectF rectF, RectF rectF2) {
        if (rectF != null) {
            if (rectF.top >= 0.0f && rectF.bottom <= this.o) {
                rectF2.top = 0.0f;
            }
            if (rectF.left >= 0.0f && rectF.right <= this.n) {
                rectF2.left = 0.0f;
            }
            float f = rectF.top;
            if (rectF2.top + f >= 0.0f && rectF.bottom > this.o) {
                rectF2.top = (int) (0.0f - f);
            }
            float f2 = rectF.bottom;
            int i = this.o;
            if (rectF2.top + f2 <= i + 0 && rectF.top < 0.0f) {
                rectF2.top = (int) ((i + 0) - f2);
            }
            float f3 = rectF.left;
            if (rectF2.left + f3 >= 0.0f) {
                rectF2.left = (int) (0.0f - f3);
            }
            float f4 = rectF.right;
            int i2 = this.n;
            if (rectF2.left + f4 <= i2 + 0) {
                rectF2.left = (int) ((i2 + 0) - f4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(float f, float f2, double d2) {
        this.e.post(new b(d2, System.currentTimeMillis(), f, f2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(float f, float f2, float f3, float f4) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        long currentTimeMillis = System.currentTimeMillis();
        float scale = getScale();
        Matrix matrix = new Matrix(this.c);
        matrix.postScale(f, f, f2, f3);
        RectF a2 = a(matrix, true, true);
        this.e.post(new c(f4, currentTimeMillis, f - scale, scale, f2 + (a2.left * f), f3 + (a2.top * f)));
    }
}
