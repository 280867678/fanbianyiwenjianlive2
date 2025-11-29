package com.soundcloud.android.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.ImageView;

/* loaded from: classes5.dex */
abstract class ImageViewTouchBase extends ImageView {

    /* renamed from: a */
    private static final float f40023a = 1.25f;

    /* renamed from: b */
    private final Matrix f40024b;

    /* renamed from: c */
    private final float[] f40025c;

    /* renamed from: d */
    protected Matrix f40026d;

    /* renamed from: e */
    protected Matrix f40027e;

    /* renamed from: f */
    protected final C11803f f40028f;

    /* renamed from: g */
    int f40029g;

    /* renamed from: h */
    int f40030h;

    /* renamed from: i */
    float f40031i;

    /* renamed from: j */
    protected Handler f40032j;

    /* renamed from: k */
    private Runnable f40033k;

    /* renamed from: l */
    private AbstractC11788a f40034l;

    /* renamed from: com.soundcloud.android.crop.ImageViewTouchBase$a */
    /* loaded from: classes5.dex */
    public interface AbstractC11788a {
        /* renamed from: a */
        void mo32818a(Bitmap bitmap);
    }

    public ImageViewTouchBase(Context context) {
        super(context);
        this.f40026d = new Matrix();
        this.f40027e = new Matrix();
        this.f40024b = new Matrix();
        this.f40025c = new float[9];
        this.f40028f = new C11803f(null, 0);
        this.f40029g = -1;
        this.f40030h = -1;
        this.f40032j = new Handler();
        m32819f();
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40026d = new Matrix();
        this.f40027e = new Matrix();
        this.f40024b = new Matrix();
        this.f40025c = new float[9];
        this.f40028f = new C11803f(null, 0);
        this.f40029g = -1;
        this.f40030h = -1;
        this.f40032j = new Handler();
        m32819f();
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f40026d = new Matrix();
        this.f40027e = new Matrix();
        this.f40024b = new Matrix();
        this.f40025c = new float[9];
        this.f40028f = new C11803f(null, 0);
        this.f40029g = -1;
        this.f40030h = -1;
        this.f40032j = new Handler();
        m32819f();
    }

    public void setRecycler(AbstractC11788a aVar) {
        this.f40034l = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f40029g = i3 - i;
        this.f40030h = i4 - i2;
        Runnable runnable = this.f40033k;
        if (runnable != null) {
            this.f40033k = null;
            runnable.run();
        }
        if (this.f40028f.m32776b() != null) {
            m32828a(this.f40028f, this.f40026d, true);
            setImageMatrix(getImageViewMatrix());
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4 || !keyEvent.isTracking() || keyEvent.isCanceled() || getScale() <= 1.0f) {
            return super.onKeyUp(i, keyEvent);
        }
        m32836a(1.0f);
        return true;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m32832a(bitmap, 0);
    }

    /* renamed from: a */
    private void m32832a(Bitmap bitmap, int i) {
        AbstractC11788a aVar;
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setDither(true);
        }
        Bitmap b = this.f40028f.m32776b();
        this.f40028f.m32777a(bitmap);
        this.f40028f.m32778a(i);
        if (b != null && b != bitmap && (aVar = this.f40034l) != null) {
            aVar.mo32818a(b);
        }
    }

    /* renamed from: c */
    public void mo32823c() {
        setImageBitmapResetBase(null, true);
    }

    public void setImageBitmapResetBase(Bitmap bitmap, boolean z) {
        setImageRotateBitmapResetBase(new C11803f(bitmap, 0), z);
    }

    public void setImageRotateBitmapResetBase(final C11803f fVar, final boolean z) {
        if (getWidth() <= 0) {
            this.f40033k = new Runnable() { // from class: com.soundcloud.android.crop.ImageViewTouchBase.1
                @Override // java.lang.Runnable
                public void run() {
                    ImageViewTouchBase.this.setImageRotateBitmapResetBase(fVar, z);
                }
            };
            return;
        }
        if (fVar.m32776b() != null) {
            m32828a(fVar, this.f40026d, true);
            m32832a(fVar.m32776b(), fVar.m32779a());
        } else {
            this.f40026d.reset();
            setImageBitmap(null);
        }
        if (z) {
            this.f40027e.reset();
        }
        setImageMatrix(getImageViewMatrix());
        this.f40031i = m32820e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m32821d() {
        Bitmap b = this.f40028f.m32776b();
        if (b != null) {
            Matrix imageViewMatrix = getImageViewMatrix();
            RectF rectF = new RectF(0.0f, 0.0f, b.getWidth(), b.getHeight());
            imageViewMatrix.mapRect(rectF);
            float height = rectF.height();
            float width = rectF.width();
            mo32835a(m32824b(rectF, width, 0.0f), m32829a(rectF, height, 0.0f));
            setImageMatrix(getImageViewMatrix());
        }
    }

    /* renamed from: a */
    private float m32829a(RectF rectF, float f, float f2) {
        float height = getHeight();
        if (f < height) {
            return ((height - f) / 2.0f) - rectF.top;
        }
        if (rectF.top > 0.0f) {
            return -rectF.top;
        }
        return rectF.bottom < height ? getHeight() - rectF.bottom : f2;
    }

    /* renamed from: b */
    private float m32824b(RectF rectF, float f, float f2) {
        float f3;
        float width = getWidth();
        if (f < width) {
            width = (width - f) / 2.0f;
            f3 = rectF.left;
        } else if (rectF.left > 0.0f) {
            return -rectF.left;
        } else {
            if (rectF.right >= width) {
                return f2;
            }
            f3 = rectF.right;
        }
        return width - f3;
    }

    /* renamed from: f */
    private void m32819f() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: a */
    protected float m32830a(Matrix matrix, int i) {
        matrix.getValues(this.f40025c);
        return this.f40025c[i];
    }

    /* renamed from: a */
    protected float m32831a(Matrix matrix) {
        return m32830a(matrix, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float getScale() {
        return m32831a(this.f40027e);
    }

    /* renamed from: a */
    private void m32828a(C11803f fVar, Matrix matrix, boolean z) {
        float width = getWidth();
        float height = getHeight();
        float f = fVar.m32772f();
        float e = fVar.m32773e();
        matrix.reset();
        float min = Math.min(Math.min(width / f, 3.0f), Math.min(height / e, 3.0f));
        if (z) {
            matrix.postConcat(fVar.m32775c());
        }
        matrix.postScale(min, min);
        matrix.postTranslate((width - (f * min)) / 2.0f, (height - (e * min)) / 2.0f);
    }

    protected Matrix getImageViewMatrix() {
        this.f40024b.set(this.f40026d);
        this.f40024b.postConcat(this.f40027e);
        return this.f40024b;
    }

    public Matrix getUnrotatedMatrix() {
        Matrix matrix = new Matrix();
        m32828a(this.f40028f, matrix, false);
        matrix.postConcat(this.f40027e);
        return matrix;
    }

    /* renamed from: e */
    protected float m32820e() {
        if (this.f40028f.m32776b() == null) {
            return 1.0f;
        }
        return Math.max(this.f40028f.m32772f() / this.f40029g, this.f40028f.m32773e() / this.f40030h) * 4.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo32834a(float f, float f2, float f3) {
        float f4 = this.f40031i;
        if (f > f4) {
            f = f4;
        }
        float scale = f / getScale();
        this.f40027e.postScale(scale, scale, f2, f3);
        setImageMatrix(getImageViewMatrix());
        m32821d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m32833a(float f, final float f2, final float f3, final float f4) {
        final float scale = (f - getScale()) / f4;
        final float scale2 = getScale();
        final long currentTimeMillis = System.currentTimeMillis();
        this.f40032j.post(new Runnable() { // from class: com.soundcloud.android.crop.ImageViewTouchBase.2
            @Override // java.lang.Runnable
            public void run() {
                float min = Math.min(f4, (float) (System.currentTimeMillis() - currentTimeMillis));
                ImageViewTouchBase.this.mo32834a(scale2 + (scale * min), f2, f3);
                if (min < f4) {
                    ImageViewTouchBase.this.f40032j.post(this);
                }
            }
        });
    }

    /* renamed from: a */
    protected void m32836a(float f) {
        mo32834a(f, getWidth() / 2.0f, getHeight() / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo32837a() {
        m32826b(f40023a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo32827b() {
        m32822c(f40023a);
    }

    /* renamed from: b */
    protected void m32826b(float f) {
        if (getScale() < this.f40031i && this.f40028f.m32776b() != null) {
            this.f40027e.postScale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
            setImageMatrix(getImageViewMatrix());
        }
    }

    /* renamed from: c */
    protected void m32822c(float f) {
        if (this.f40028f.m32776b() != null) {
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            Matrix matrix = new Matrix(this.f40027e);
            float f2 = 1.0f / f;
            matrix.postScale(f2, f2, width, height);
            if (m32831a(matrix) < 1.0f) {
                this.f40027e.setScale(1.0f, 1.0f, width, height);
            } else {
                this.f40027e.postScale(f2, f2, width, height);
            }
            setImageMatrix(getImageViewMatrix());
            m32821d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo32835a(float f, float f2) {
        this.f40027e.postTranslate(f, f2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m32825b(float f, float f2) {
        mo32835a(f, f2);
        setImageMatrix(getImageViewMatrix());
    }
}
