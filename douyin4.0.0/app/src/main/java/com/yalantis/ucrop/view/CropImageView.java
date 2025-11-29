package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.C6927R;
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.p337a.BitmapCropCallback;
import com.yalantis.ucrop.p337a.CropBoundsChangeListener;
import com.yalantis.ucrop.p338b.BitmapCropTask;
import com.yalantis.ucrop.p339c.CubicEasing;
import com.yalantis.ucrop.p339c.RectUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CropImageView extends TransformImageView {

    /* renamed from: a */
    public static final int f35065a = 0;

    /* renamed from: b */
    public static final int f35066b = 500;

    /* renamed from: c */
    public static final float f35067c = 10.0f;

    /* renamed from: d */
    public static final float f35068d = 0.0f;

    /* renamed from: e */
    public static final float f35069e = 0.0f;

    /* renamed from: n */
    private final RectF f35070n;

    /* renamed from: o */
    private final Matrix f35071o;

    /* renamed from: p */
    private float f35072p;

    /* renamed from: q */
    private float f35073q;

    /* renamed from: r */
    private CropBoundsChangeListener f35074r;

    /* renamed from: s */
    private Runnable f35075s;

    /* renamed from: t */
    private Runnable f35076t;

    /* renamed from: u */
    private float f35077u;

    /* renamed from: v */
    private float f35078v;

    /* renamed from: w */
    private int f35079w;

    /* renamed from: x */
    private int f35080x;

    /* renamed from: y */
    private long f35081y;

    public CropImageView(Context context) {
        this(context, null);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f35070n = new RectF();
        this.f35071o = new Matrix();
        this.f35073q = 10.0f;
        this.f35076t = null;
        this.f35079w = 0;
        this.f35080x = 0;
        this.f35081y = 500L;
    }

    /* renamed from: a */
    public void m4089a(@NonNull Bitmap.CompressFormat compressFormat, int i, @Nullable BitmapCropCallback aVar) {
        m4094a();
        setImageToWrapCropBounds(false);
        new BitmapCropTask(getContext(), getViewBitmap(), new ImageState(this.f35070n, RectUtils.m4121b(this.f35153f), getCurrentScale(), getCurrentAngle()), new CropParameters(this.f35079w, this.f35080x, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo()), aVar).execute(new Void[0]);
    }

    public float getMaxScale() {
        return this.f35077u;
    }

    public float getMinScale() {
        return this.f35078v;
    }

    public float getTargetAspectRatio() {
        return this.f35072p;
    }

    public void setCropRect(RectF rectF) {
        this.f35072p = rectF.width() / rectF.height();
        this.f35070n.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        m4078f();
        m4086b();
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.f35072p = f;
            return;
        }
        if (f == 0.0f) {
            this.f35072p = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        } else {
            this.f35072p = f;
        }
        CropBoundsChangeListener cVar = this.f35074r;
        if (cVar != null) {
            cVar.mo4036a(this.f35072p);
        }
    }

    @Nullable
    public CropBoundsChangeListener getCropBoundsChangeListener() {
        return this.f35074r;
    }

    public void setCropBoundsChangeListener(@Nullable CropBoundsChangeListener cVar) {
        this.f35074r = cVar;
    }

    public void setMaxResultImageSizeX(@IntRange(from = 10) int i) {
        this.f35079w = i;
    }

    public void setMaxResultImageSizeY(@IntRange(from = 10) int i) {
        this.f35080x = i;
    }

    public void setImageToWrapCropBoundsAnimDuration(@IntRange(from = 100) long j) {
        if (j > 0) {
            this.f35081y = j;
            return;
        }
        throw new IllegalArgumentException("Animation duration cannot be negative value.");
    }

    public void setMaxScaleMultiplier(float f) {
        this.f35073q = f;
    }

    /* renamed from: a */
    public void m4093a(float f) {
        m4092a(f, this.f35070n.centerX(), this.f35070n.centerY());
    }

    /* renamed from: a */
    public void m4092a(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            mo4049c(f / getCurrentScale(), f2, f3);
        }
    }

    /* renamed from: b */
    public void m4085b(float f) {
        m4083b(f, this.f35070n.centerX(), this.f35070n.centerY());
    }

    /* renamed from: b */
    public void m4083b(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            mo4049c(f / getCurrentScale(), f2, f3);
        }
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: c */
    public void mo4049c(float f, float f2, float f3) {
        if (f > 1.0f && getCurrentScale() * f <= getMaxScale()) {
            super.mo4049c(f, f2, f3);
        } else if (f < 1.0f && getCurrentScale() * f >= getMinScale()) {
            super.mo4049c(f, f2, f3);
        }
    }

    /* renamed from: c */
    public void m4082c(float f) {
        m4048d(f, this.f35070n.centerX(), this.f35070n.centerY());
    }

    /* renamed from: a */
    public void m4094a() {
        removeCallbacks(this.f35075s);
        removeCallbacks(this.f35076t);
    }

    /* renamed from: b */
    public void m4086b() {
        setImageToWrapCropBounds(true);
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float f2;
        float f3;
        if (this.f35160m && !m4080d()) {
            float f4 = this.f35154g[0];
            float f5 = this.f35154g[1];
            float currentScale = getCurrentScale();
            float centerX = this.f35070n.centerX() - f4;
            float centerY = this.f35070n.centerY() - f5;
            this.f35071o.reset();
            this.f35071o.setTranslate(centerX, centerY);
            float[] copyOf = Arrays.copyOf(this.f35153f, this.f35153f.length);
            this.f35071o.mapPoints(copyOf);
            boolean a = m4087a(copyOf);
            if (a) {
                float[] e = m4079e();
                f3 = -(e[0] + e[2]);
                f2 = -(e[1] + e[3]);
                f = 0.0f;
            } else {
                RectF rectF = new RectF(this.f35070n);
                this.f35071o.reset();
                this.f35071o.setRotate(getCurrentAngle());
                this.f35071o.mapRect(rectF);
                float[] a2 = RectUtils.m4123a(this.f35153f);
                f = (Math.max(rectF.width() / a2[0], rectF.height() / a2[1]) * currentScale) - currentScale;
                f3 = centerX;
                f2 = centerY;
            }
            if (z) {
                RunnableC6960a aVar = new RunnableC6960a(this, this.f35081y, f4, f5, f3, f2, currentScale, f, a);
                this.f35075s = aVar;
                post(aVar);
                return;
            }
            m4059a(f3, f2);
            if (!a) {
                m4083b(currentScale + f, this.f35070n.centerX(), this.f35070n.centerY());
            }
        }
    }

    /* renamed from: e */
    private float[] m4079e() {
        this.f35071o.reset();
        this.f35071o.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(this.f35153f, this.f35153f.length);
        float[] a = RectUtils.m4124a(this.f35070n);
        this.f35071o.mapPoints(copyOf);
        this.f35071o.mapPoints(a);
        RectF b = RectUtils.m4121b(copyOf);
        RectF b2 = RectUtils.m4121b(a);
        float f = b.left - b2.left;
        float f2 = b.top - b2.top;
        float f3 = b.right - b2.right;
        float f4 = b.bottom - b2.bottom;
        float[] fArr = new float[4];
        if (f <= 0.0f) {
            f = 0.0f;
        }
        fArr[0] = f;
        if (f2 <= 0.0f) {
            f2 = 0.0f;
        }
        fArr[1] = f2;
        if (f3 >= 0.0f) {
            f3 = 0.0f;
        }
        fArr[2] = f3;
        if (f4 >= 0.0f) {
            f4 = 0.0f;
        }
        fArr[3] = f4;
        this.f35071o.reset();
        this.f35071o.setRotate(getCurrentAngle());
        this.f35071o.mapPoints(fArr);
        return fArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: c */
    public void mo4050c() {
        int i;
        int i2;
        int i3;
        super.mo4050c();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            if (this.f35072p == 0.0f) {
                this.f35072p = intrinsicWidth / intrinsicHeight;
            }
            int i4 = (int) (this.f35156i / this.f35072p);
            if (i4 > this.f35157j) {
                this.f35070n.set((this.f35156i - ((int) (this.f35157j * this.f35072p))) / 2, 0.0f, i2 + i3, this.f35157j);
            } else {
                this.f35070n.set(0.0f, (this.f35157j - i4) / 2, this.f35156i, i4 + i);
            }
            m4084b(intrinsicWidth, intrinsicHeight);
            m4081c(intrinsicWidth, intrinsicHeight);
            CropBoundsChangeListener cVar = this.f35074r;
            if (cVar != null) {
                cVar.mo4036a(this.f35072p);
            }
            if (this.f35158k != null) {
                this.f35158k.mo4041b(getCurrentScale());
                this.f35158k.mo4043a(getCurrentAngle());
            }
        }
    }

    /* renamed from: d */
    protected boolean m4080d() {
        return m4087a(this.f35153f);
    }

    /* renamed from: a */
    protected boolean m4087a(float[] fArr) {
        this.f35071o.reset();
        this.f35071o.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        this.f35071o.mapPoints(copyOf);
        float[] a = RectUtils.m4124a(this.f35070n);
        this.f35071o.mapPoints(a);
        return RectUtils.m4121b(copyOf).contains(RectUtils.m4121b(a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4091a(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        RunnableC6961b bVar = new RunnableC6961b(this, j, currentScale, f - currentScale, f2, f3);
        this.f35076t = bVar;
        post(bVar);
    }

    /* renamed from: f */
    private void m4078f() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            m4084b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    /* renamed from: b */
    private void m4084b(float f, float f2) {
        this.f35078v = Math.min(Math.min(this.f35070n.width() / f, this.f35070n.width() / f2), Math.min(this.f35070n.height() / f2, this.f35070n.height() / f));
        this.f35077u = this.f35078v * this.f35073q;
    }

    /* renamed from: c */
    private void m4081c(float f, float f2) {
        float width = this.f35070n.width();
        float height = this.f35070n.height();
        float max = Math.max(this.f35070n.width() / f, this.f35070n.height() / f2);
        float f3 = ((height - (f2 * max)) / 2.0f) + this.f35070n.top;
        this.f35155h.reset();
        this.f35155h.postScale(max, max);
        this.f35155h.postTranslate(((width - (f * max)) / 2.0f) + this.f35070n.left, f3);
        setImageMatrix(this.f35155h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4090a(@NonNull TypedArray typedArray) {
        float abs = Math.abs(typedArray.getFloat(C6927R.styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float abs2 = Math.abs(typedArray.getFloat(C6927R.styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (abs == 0.0f || abs2 == 0.0f) {
            this.f35072p = 0.0f;
        } else {
            this.f35072p = abs / abs2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.CropImageView$a */
    /* loaded from: classes2.dex */
    public static class RunnableC6960a implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f35082a;

        /* renamed from: b */
        private final long f35083b;

        /* renamed from: c */
        private final long f35084c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f35085d;

        /* renamed from: e */
        private final float f35086e;

        /* renamed from: f */
        private final float f35087f;

        /* renamed from: g */
        private final float f35088g;

        /* renamed from: h */
        private final float f35089h;

        /* renamed from: i */
        private final float f35090i;

        /* renamed from: j */
        private final boolean f35091j;

        public RunnableC6960a(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.f35082a = new WeakReference<>(cropImageView);
            this.f35083b = j;
            this.f35085d = f;
            this.f35086e = f2;
            this.f35087f = f3;
            this.f35088g = f4;
            this.f35089h = f5;
            this.f35090i = f6;
            this.f35091j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f35082a.get();
            if (cropImageView != null) {
                float min = (float) Math.min(this.f35083b, System.currentTimeMillis() - this.f35084c);
                float a = CubicEasing.m4155a(min, 0.0f, this.f35087f, (float) this.f35083b);
                float a2 = CubicEasing.m4155a(min, 0.0f, this.f35088g, (float) this.f35083b);
                float c = CubicEasing.m4153c(min, 0.0f, this.f35090i, (float) this.f35083b);
                if (min < ((float) this.f35083b)) {
                    cropImageView.m4059a(a - (cropImageView.f35154g[0] - this.f35085d), a2 - (cropImageView.f35154g[1] - this.f35086e));
                    if (!this.f35091j) {
                        cropImageView.m4083b(this.f35089h + c, cropImageView.f35070n.centerX(), cropImageView.f35070n.centerY());
                    }
                    if (!cropImageView.m4080d()) {
                        cropImageView.post(this);
                    }
                }
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.view.CropImageView$b */
    /* loaded from: classes2.dex */
    private static class RunnableC6961b implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f35092a;

        /* renamed from: b */
        private final long f35093b;

        /* renamed from: c */
        private final long f35094c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f35095d;

        /* renamed from: e */
        private final float f35096e;

        /* renamed from: f */
        private final float f35097f;

        /* renamed from: g */
        private final float f35098g;

        public RunnableC6961b(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.f35092a = new WeakReference<>(cropImageView);
            this.f35093b = j;
            this.f35095d = f;
            this.f35096e = f2;
            this.f35097f = f3;
            this.f35098g = f4;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f35092a.get();
            if (cropImageView != null) {
                float min = (float) Math.min(this.f35093b, System.currentTimeMillis() - this.f35094c);
                float c = CubicEasing.m4153c(min, 0.0f, this.f35096e, (float) this.f35093b);
                if (min < ((float) this.f35093b)) {
                    cropImageView.m4083b(this.f35095d + c, this.f35097f, this.f35098g);
                    cropImageView.post(this);
                    return;
                }
                cropImageView.m4086b();
            }
        }
    }
}
