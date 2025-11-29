package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yalantis.ucrop.C7185h;
import com.yalantis.ucrop.p392k.AbstractC7188a;
import com.yalantis.ucrop.p392k.AbstractC7190c;
import com.yalantis.ucrop.p393l.C7194b;
import com.yalantis.ucrop.p393l.C7196d;
import com.yalantis.ucrop.p394m.AsyncTaskC7197a;
import com.yalantis.ucrop.p395n.C7201b;
import com.yalantis.ucrop.p395n.C7209g;
import com.yalantis.ucrop.view.TransformImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CropImageView extends TransformImageView {

    /* renamed from: A */
    private long f29293A;

    /* renamed from: p */
    private final RectF f29294p;

    /* renamed from: q */
    private final Matrix f29295q;

    /* renamed from: r */
    private float f29296r;

    /* renamed from: s */
    private float f29297s;

    /* renamed from: t */
    private AbstractC7190c f29298t;

    /* renamed from: u */
    private Runnable f29299u;

    /* renamed from: v */
    private Runnable f29300v;

    /* renamed from: w */
    private float f29301w;

    /* renamed from: x */
    private float f29302x;

    /* renamed from: y */
    private int f29303y;

    /* renamed from: z */
    private int f29304z;

    /* renamed from: com.yalantis.ucrop.view.CropImageView$a */
    /* loaded from: classes2.dex */
    public static class RunnableC7214a implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f29305a;

        /* renamed from: b */
        private final long f29306b;

        /* renamed from: c */
        private final long f29307c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f29308d;

        /* renamed from: e */
        private final float f29309e;

        /* renamed from: f */
        private final float f29310f;

        /* renamed from: g */
        private final float f29311g;

        /* renamed from: h */
        private final float f29312h;

        /* renamed from: i */
        private final float f29313i;

        /* renamed from: j */
        private final boolean f29314j;

        public RunnableC7214a(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.f29305a = new WeakReference<>(cropImageView);
            this.f29306b = j;
            this.f29308d = f;
            this.f29309e = f2;
            this.f29310f = f3;
            this.f29311g = f4;
            this.f29312h = f5;
            this.f29313i = f6;
            this.f29314j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f29305a.get();
            if (cropImageView == null) {
                return;
            }
            float min = (float) Math.min(this.f29306b, System.currentTimeMillis() - this.f29307c);
            float m2803b = C7201b.m2803b(min, 0.0f, this.f29310f, (float) this.f29306b);
            float m2803b2 = C7201b.m2803b(min, 0.0f, this.f29311g, (float) this.f29306b);
            float m2804a = C7201b.m2804a(min, 0.0f, this.f29313i, (float) this.f29306b);
            if (min >= ((float) this.f29306b)) {
                return;
            }
            float[] fArr = cropImageView.f29362b;
            cropImageView.m2726k(m2803b - (fArr[0] - this.f29308d), m2803b2 - (fArr[1] - this.f29309e));
            if (!this.f29314j) {
                cropImageView.m2767B(this.f29312h + m2804a, cropImageView.f29294p.centerX(), cropImageView.f29294p.centerY());
            }
            if (cropImageView.m2757t()) {
                return;
            }
            cropImageView.post(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.CropImageView$b */
    /* loaded from: classes2.dex */
    public static class RunnableC7215b implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f29315a;

        /* renamed from: b */
        private final long f29316b;

        /* renamed from: c */
        private final long f29317c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f29318d;

        /* renamed from: e */
        private final float f29319e;

        /* renamed from: f */
        private final float f29320f;

        /* renamed from: g */
        private final float f29321g;

        public RunnableC7215b(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.f29315a = new WeakReference<>(cropImageView);
            this.f29316b = j;
            this.f29318d = f;
            this.f29319e = f2;
            this.f29320f = f3;
            this.f29321g = f4;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f29315a.get();
            if (cropImageView == null) {
                return;
            }
            float min = (float) Math.min(this.f29316b, System.currentTimeMillis() - this.f29317c);
            float m2804a = C7201b.m2804a(min, 0.0f, this.f29319e, (float) this.f29316b);
            if (min >= ((float) this.f29316b)) {
                cropImageView.m2753x();
                return;
            }
            cropImageView.m2767B(this.f29318d + m2804a, this.f29320f, this.f29321g);
            cropImageView.post(this);
        }
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29294p = new RectF();
        this.f29295q = new Matrix();
        this.f29297s = 10.0f;
        this.f29300v = null;
        this.f29303y = 0;
        this.f29304z = 0;
        this.f29293A = 500L;
    }

    /* renamed from: o */
    private float[] m2763o() {
        this.f29295q.reset();
        this.f29295q.setRotate(-getCurrentAngle());
        float[] fArr = this.f29361a;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        float[] m2775b = C7209g.m2775b(this.f29294p);
        this.f29295q.mapPoints(copyOf);
        this.f29295q.mapPoints(m2775b);
        RectF m2773d = C7209g.m2773d(copyOf);
        RectF m2773d2 = C7209g.m2773d(m2775b);
        float f = m2773d.left - m2773d2.left;
        float f2 = m2773d.top - m2773d2.top;
        float f3 = m2773d.right - m2773d2.right;
        float f4 = m2773d.bottom - m2773d2.bottom;
        float[] fArr2 = new float[4];
        if (f <= 0.0f) {
            f = 0.0f;
        }
        fArr2[0] = f;
        if (f2 <= 0.0f) {
            f2 = 0.0f;
        }
        fArr2[1] = f2;
        if (f3 >= 0.0f) {
            f3 = 0.0f;
        }
        fArr2[2] = f3;
        if (f4 >= 0.0f) {
            f4 = 0.0f;
        }
        fArr2[3] = f4;
        this.f29295q.reset();
        this.f29295q.setRotate(getCurrentAngle());
        this.f29295q.mapPoints(fArr2);
        return fArr2;
    }

    /* renamed from: p */
    private void m2762p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        m2761q(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* renamed from: q */
    private void m2761q(float f, float f2) {
        float min = Math.min(Math.min(this.f29294p.width() / f, this.f29294p.width() / f2), Math.min(this.f29294p.height() / f2, this.f29294p.height() / f));
        this.f29302x = min;
        this.f29301w = min * this.f29297s;
    }

    /* renamed from: y */
    private void m2752y(float f, float f2) {
        float width = this.f29294p.width();
        float height = this.f29294p.height();
        float max = Math.max(this.f29294p.width() / f, this.f29294p.height() / f2);
        RectF rectF = this.f29294p;
        float f3 = ((height - (f2 * max)) / 2.0f) + rectF.top;
        this.f29364d.reset();
        this.f29364d.postScale(max, max);
        this.f29364d.postTranslate(((width - (f * max)) / 2.0f) + rectF.left, f3);
        setImageMatrix(this.f29364d);
    }

    /* renamed from: A */
    public void m2768A(float f) {
        m2767B(f, this.f29294p.centerX(), this.f29294p.centerY());
    }

    /* renamed from: B */
    public void m2767B(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            mo2727j(f / getCurrentScale(), f2, f3);
        }
    }

    /* renamed from: C */
    public void m2766C(float f) {
        m2765D(f, this.f29294p.centerX(), this.f29294p.centerY());
    }

    /* renamed from: D */
    public void m2765D(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            mo2727j(f / getCurrentScale(), f2, f3);
        }
    }

    public AbstractC7190c getCropBoundsChangeListener() {
        return this.f29298t;
    }

    public float getMaxScale() {
        return this.f29301w;
    }

    public float getMinScale() {
        return this.f29302x;
    }

    public float getTargetAspectRatio() {
        return this.f29296r;
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: h */
    public void mo2729h() {
        int i;
        int i2;
        int i3;
        super.mo2729h();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.f29296r == 0.0f) {
            this.f29296r = intrinsicWidth / intrinsicHeight;
        }
        int i4 = this.f29365e;
        float f = this.f29296r;
        int i5 = (int) (i4 / f);
        int i6 = this.f29366f;
        if (i5 > i6) {
            this.f29294p.set((i4 - ((int) (i6 * f))) / 2, 0.0f, i2 + i3, i6);
        } else {
            this.f29294p.set(0.0f, (i6 - i5) / 2, i4, i5 + i);
        }
        m2761q(intrinsicWidth, intrinsicHeight);
        m2752y(intrinsicWidth, intrinsicHeight);
        AbstractC7190c abstractC7190c = this.f29298t;
        if (abstractC7190c != null) {
            abstractC7190c.mo2714a(this.f29296r);
        }
        TransformImageView.AbstractC7221b abstractC7221b = this.f29367g;
        if (abstractC7221b == null) {
            return;
        }
        abstractC7221b.mo2718d(getCurrentScale());
        this.f29367g.mo2721a(getCurrentAngle());
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: j */
    public void mo2727j(float f, float f2, float f3) {
        if ((f <= 1.0f || getCurrentScale() * f > getMaxScale()) && (f >= 1.0f || getCurrentScale() * f < getMinScale())) {
            return;
        }
        super.mo2727j(f, f2, f3);
    }

    /* renamed from: r */
    public void m2760r() {
        removeCallbacks(this.f29299u);
        removeCallbacks(this.f29300v);
    }

    /* renamed from: s */
    public void m2759s(Bitmap.CompressFormat compressFormat, int i, AbstractC7188a abstractC7188a) {
        m2760r();
        setImageToWrapCropBounds(false);
        new AsyncTaskC7197a(getContext(), getViewBitmap(), new C7196d(this.f29294p, C7209g.m2773d(this.f29361a), getCurrentScale(), getCurrentAngle()), new C7194b(this.f29303y, this.f29304z, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo()), abstractC7188a).execute(new Void[0]);
    }

    public void setCropBoundsChangeListener(AbstractC7190c abstractC7190c) {
        this.f29298t = abstractC7190c;
    }

    public void setCropRect(RectF rectF) {
        this.f29296r = rectF.width() / rectF.height();
        this.f29294p.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        m2762p();
        m2753x();
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float max;
        float f2;
        if (!this.f29371k || m2757t()) {
            return;
        }
        float[] fArr = this.f29362b;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float currentScale = getCurrentScale();
        float centerX = this.f29294p.centerX() - f3;
        float centerY = this.f29294p.centerY() - f4;
        this.f29295q.reset();
        this.f29295q.setTranslate(centerX, centerY);
        float[] fArr2 = this.f29361a;
        float[] copyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.f29295q.mapPoints(copyOf);
        boolean m2756u = m2756u(copyOf);
        if (m2756u) {
            float[] m2763o = m2763o();
            f2 = -(m2763o[1] + m2763o[3]);
            f = -(m2763o[0] + m2763o[2]);
            max = 0.0f;
        } else {
            RectF rectF = new RectF(this.f29294p);
            this.f29295q.reset();
            this.f29295q.setRotate(getCurrentAngle());
            this.f29295q.mapRect(rectF);
            float[] m2774c = C7209g.m2774c(this.f29361a);
            f = centerX;
            max = (Math.max(rectF.width() / m2774c[0], rectF.height() / m2774c[1]) * currentScale) - currentScale;
            f2 = centerY;
        }
        if (z) {
            RunnableC7214a runnableC7214a = new RunnableC7214a(this, this.f29293A, f3, f4, f, f2, currentScale, max, m2756u);
            this.f29299u = runnableC7214a;
            post(runnableC7214a);
            return;
        }
        m2726k(f, f2);
        if (m2756u) {
            return;
        }
        m2767B(currentScale + max, this.f29294p.centerX(), this.f29294p.centerY());
    }

    /* renamed from: setImageToWrapCropBoundsAnimDuration */
    public void m2758xef3e7748(long j) {
        if (j > 0) {
            this.f29293A = j;
            return;
        }
        throw new IllegalArgumentException("Animation duration cannot be negative value.");
    }

    public void setMaxResultImageSizeX(int i) {
        this.f29303y = i;
    }

    public void setMaxResultImageSizeY(int i) {
        this.f29304z = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.f29297s = f;
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.f29296r = f;
            return;
        }
        if (f == 0.0f) {
            f = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        }
        this.f29296r = f;
        AbstractC7190c abstractC7190c = this.f29298t;
        if (abstractC7190c == null) {
            return;
        }
        abstractC7190c.mo2714a(this.f29296r);
    }

    /* renamed from: t */
    protected boolean m2757t() {
        return m2756u(this.f29361a);
    }

    /* renamed from: u */
    protected boolean m2756u(float[] fArr) {
        this.f29295q.reset();
        this.f29295q.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        this.f29295q.mapPoints(copyOf);
        float[] m2775b = C7209g.m2775b(this.f29294p);
        this.f29295q.mapPoints(m2775b);
        return C7209g.m2773d(copyOf).contains(C7209g.m2773d(m2775b));
    }

    /* renamed from: v */
    public void m2755v(float f) {
        m2728i(f, this.f29294p.centerX(), this.f29294p.centerY());
    }

    /* renamed from: w */
    public void m2754w(TypedArray typedArray) {
        float abs = Math.abs(typedArray.getFloat(C7185h.f29189P, 0.0f));
        float abs2 = Math.abs(typedArray.getFloat(C7185h.f29190Q, 0.0f));
        if (abs == 0.0f || abs2 == 0.0f) {
            this.f29296r = 0.0f;
        } else {
            this.f29296r = abs / abs2;
        }
    }

    /* renamed from: x */
    public void m2753x() {
        setImageToWrapCropBounds(true);
    }

    /* renamed from: z */
    public void m2751z(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        RunnableC7215b runnableC7215b = new RunnableC7215b(this, j, currentScale, f - currentScale, f2, f3);
        this.f29300v = runnableC7215b;
        post(runnableC7215b);
    }
}
