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
import com.yalantis.ucrop.C5857R;
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.p308a.BitmapCropCallback;
import com.yalantis.ucrop.p308a.CropBoundsChangeListener;
import com.yalantis.ucrop.p309b.BitmapCropTask;
import com.yalantis.ucrop.p310c.CubicEasing;
import com.yalantis.ucrop.p310c.RectUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CropImageView extends TransformImageView {

    /* renamed from: a */
    public static final int f31439a = 0;

    /* renamed from: b */
    public static final int f31440b = 500;

    /* renamed from: c */
    public static final float f31441c = 10.0f;

    /* renamed from: d */
    public static final float f31442d = 0.0f;

    /* renamed from: e */
    public static final float f31443e = 0.0f;

    /* renamed from: n */
    private final RectF f31444n;

    /* renamed from: o */
    private final Matrix f31445o;

    /* renamed from: p */
    private float f31446p;

    /* renamed from: q */
    private float f31447q;

    /* renamed from: r */
    private CropBoundsChangeListener f31448r;

    /* renamed from: s */
    private Runnable f31449s;

    /* renamed from: t */
    private Runnable f31450t;

    /* renamed from: u */
    private float f31451u;

    /* renamed from: v */
    private float f31452v;

    /* renamed from: w */
    private int f31453w;

    /* renamed from: x */
    private int f31454x;

    /* renamed from: y */
    private long f31455y;

    public CropImageView(Context context) {
        this(context, null);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31444n = new RectF();
        this.f31445o = new Matrix();
        this.f31447q = 10.0f;
        this.f31450t = null;
        this.f31453w = 0;
        this.f31454x = 0;
        this.f31455y = 500L;
    }

    /* renamed from: a */
    public void m4162a(@NonNull Bitmap.CompressFormat compressFormat, int i, @Nullable BitmapCropCallback aVar) {
        m4167a();
        setImageToWrapCropBounds(false);
        new BitmapCropTask(getContext(), getViewBitmap(), new ImageState(this.f31444n, RectUtils.m4194b(this.f31527f), getCurrentScale(), getCurrentAngle()), new CropParameters(this.f31453w, this.f31454x, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo()), aVar).execute(new Void[0]);
    }

    public float getMaxScale() {
        return this.f31451u;
    }

    public float getMinScale() {
        return this.f31452v;
    }

    public float getTargetAspectRatio() {
        return this.f31446p;
    }

    public void setCropRect(RectF rectF) {
        this.f31446p = rectF.width() / rectF.height();
        this.f31444n.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        m4151f();
        m4159b();
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.f31446p = f;
            return;
        }
        if (f == 0.0f) {
            this.f31446p = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        } else {
            this.f31446p = f;
        }
        CropBoundsChangeListener cVar = this.f31448r;
        if (cVar != null) {
            cVar.mo4109a(this.f31446p);
        }
    }

    @Nullable
    public CropBoundsChangeListener getCropBoundsChangeListener() {
        return this.f31448r;
    }

    public void setCropBoundsChangeListener(@Nullable CropBoundsChangeListener cVar) {
        this.f31448r = cVar;
    }

    public void setMaxResultImageSizeX(@IntRange(from = 10) int i) {
        this.f31453w = i;
    }

    public void setMaxResultImageSizeY(@IntRange(from = 10) int i) {
        this.f31454x = i;
    }

    public void setImageToWrapCropBoundsAnimDuration(@IntRange(from = 100) long j) {
        if (j > 0) {
            this.f31455y = j;
            return;
        }
        throw new IllegalArgumentException("Animation duration cannot be negative value.");
    }

    public void setMaxScaleMultiplier(float f) {
        this.f31447q = f;
    }

    /* renamed from: a */
    public void m4166a(float f) {
        m4165a(f, this.f31444n.centerX(), this.f31444n.centerY());
    }

    /* renamed from: a */
    public void m4165a(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            mo4122c(f / getCurrentScale(), f2, f3);
        }
    }

    /* renamed from: b */
    public void m4158b(float f) {
        m4156b(f, this.f31444n.centerX(), this.f31444n.centerY());
    }

    /* renamed from: b */
    public void m4156b(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            mo4122c(f / getCurrentScale(), f2, f3);
        }
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: c */
    public void mo4122c(float f, float f2, float f3) {
        if (f > 1.0f && getCurrentScale() * f <= getMaxScale()) {
            super.mo4122c(f, f2, f3);
        } else if (f < 1.0f && getCurrentScale() * f >= getMinScale()) {
            super.mo4122c(f, f2, f3);
        }
    }

    /* renamed from: c */
    public void m4155c(float f) {
        m4121d(f, this.f31444n.centerX(), this.f31444n.centerY());
    }

    /* renamed from: a */
    public void m4167a() {
        removeCallbacks(this.f31449s);
        removeCallbacks(this.f31450t);
    }

    /* renamed from: b */
    public void m4159b() {
        setImageToWrapCropBounds(true);
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float f2;
        float f3;
        if (this.f31534m && !m4153d()) {
            float f4 = this.f31528g[0];
            float f5 = this.f31528g[1];
            float currentScale = getCurrentScale();
            float centerX = this.f31444n.centerX() - f4;
            float centerY = this.f31444n.centerY() - f5;
            this.f31445o.reset();
            this.f31445o.setTranslate(centerX, centerY);
            float[] copyOf = Arrays.copyOf(this.f31527f, this.f31527f.length);
            this.f31445o.mapPoints(copyOf);
            boolean a = m4160a(copyOf);
            if (a) {
                float[] e = m4152e();
                f3 = -(e[0] + e[2]);
                f2 = -(e[1] + e[3]);
                f = 0.0f;
            } else {
                RectF rectF = new RectF(this.f31444n);
                this.f31445o.reset();
                this.f31445o.setRotate(getCurrentAngle());
                this.f31445o.mapRect(rectF);
                float[] a2 = RectUtils.m4196a(this.f31527f);
                f = (Math.max(rectF.width() / a2[0], rectF.height() / a2[1]) * currentScale) - currentScale;
                f3 = centerX;
                f2 = centerY;
            }
            if (z) {
                RunnableC5890a aVar = new RunnableC5890a(this, this.f31455y, f4, f5, f3, f2, currentScale, f, a);
                this.f31449s = aVar;
                post(aVar);
                return;
            }
            m4132a(f3, f2);
            if (!a) {
                m4156b(currentScale + f, this.f31444n.centerX(), this.f31444n.centerY());
            }
        }
    }

    /* renamed from: e */
    private float[] m4152e() {
        this.f31445o.reset();
        this.f31445o.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(this.f31527f, this.f31527f.length);
        float[] a = RectUtils.m4197a(this.f31444n);
        this.f31445o.mapPoints(copyOf);
        this.f31445o.mapPoints(a);
        RectF b = RectUtils.m4194b(copyOf);
        RectF b2 = RectUtils.m4194b(a);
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
        this.f31445o.reset();
        this.f31445o.setRotate(getCurrentAngle());
        this.f31445o.mapPoints(fArr);
        return fArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: c */
    public void mo4123c() {
        int i;
        int i2;
        int i3;
        super.mo4123c();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            if (this.f31446p == 0.0f) {
                this.f31446p = intrinsicWidth / intrinsicHeight;
            }
            int i4 = (int) (this.f31530i / this.f31446p);
            if (i4 > this.f31531j) {
                this.f31444n.set((this.f31530i - ((int) (this.f31531j * this.f31446p))) / 2, 0.0f, i2 + i3, this.f31531j);
            } else {
                this.f31444n.set(0.0f, (this.f31531j - i4) / 2, this.f31530i, i4 + i);
            }
            m4157b(intrinsicWidth, intrinsicHeight);
            m4154c(intrinsicWidth, intrinsicHeight);
            CropBoundsChangeListener cVar = this.f31448r;
            if (cVar != null) {
                cVar.mo4109a(this.f31446p);
            }
            if (this.f31532k != null) {
                this.f31532k.mo4114b(getCurrentScale());
                this.f31532k.mo4116a(getCurrentAngle());
            }
        }
    }

    /* renamed from: d */
    protected boolean m4153d() {
        return m4160a(this.f31527f);
    }

    /* renamed from: a */
    protected boolean m4160a(float[] fArr) {
        this.f31445o.reset();
        this.f31445o.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        this.f31445o.mapPoints(copyOf);
        float[] a = RectUtils.m4197a(this.f31444n);
        this.f31445o.mapPoints(a);
        return RectUtils.m4194b(copyOf).contains(RectUtils.m4194b(a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4164a(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        RunnableC5891b bVar = new RunnableC5891b(this, j, currentScale, f - currentScale, f2, f3);
        this.f31450t = bVar;
        post(bVar);
    }

    /* renamed from: f */
    private void m4151f() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            m4157b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    /* renamed from: b */
    private void m4157b(float f, float f2) {
        this.f31452v = Math.min(Math.min(this.f31444n.width() / f, this.f31444n.width() / f2), Math.min(this.f31444n.height() / f2, this.f31444n.height() / f));
        this.f31451u = this.f31452v * this.f31447q;
    }

    /* renamed from: c */
    private void m4154c(float f, float f2) {
        float width = this.f31444n.width();
        float height = this.f31444n.height();
        float max = Math.max(this.f31444n.width() / f, this.f31444n.height() / f2);
        float f3 = ((height - (f2 * max)) / 2.0f) + this.f31444n.top;
        this.f31529h.reset();
        this.f31529h.postScale(max, max);
        this.f31529h.postTranslate(((width - (f * max)) / 2.0f) + this.f31444n.left, f3);
        setImageMatrix(this.f31529h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4163a(@NonNull TypedArray typedArray) {
        float abs = Math.abs(typedArray.getFloat(C5857R.styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float abs2 = Math.abs(typedArray.getFloat(C5857R.styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (abs == 0.0f || abs2 == 0.0f) {
            this.f31446p = 0.0f;
        } else {
            this.f31446p = abs / abs2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.CropImageView$a */
    /* loaded from: classes2.dex */
    public static class RunnableC5890a implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f31456a;

        /* renamed from: b */
        private final long f31457b;

        /* renamed from: c */
        private final long f31458c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f31459d;

        /* renamed from: e */
        private final float f31460e;

        /* renamed from: f */
        private final float f31461f;

        /* renamed from: g */
        private final float f31462g;

        /* renamed from: h */
        private final float f31463h;

        /* renamed from: i */
        private final float f31464i;

        /* renamed from: j */
        private final boolean f31465j;

        public RunnableC5890a(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.f31456a = new WeakReference<>(cropImageView);
            this.f31457b = j;
            this.f31459d = f;
            this.f31460e = f2;
            this.f31461f = f3;
            this.f31462g = f4;
            this.f31463h = f5;
            this.f31464i = f6;
            this.f31465j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f31456a.get();
            if (cropImageView != null) {
                float min = (float) Math.min(this.f31457b, System.currentTimeMillis() - this.f31458c);
                float a = CubicEasing.m4228a(min, 0.0f, this.f31461f, (float) this.f31457b);
                float a2 = CubicEasing.m4228a(min, 0.0f, this.f31462g, (float) this.f31457b);
                float c = CubicEasing.m4226c(min, 0.0f, this.f31464i, (float) this.f31457b);
                if (min < ((float) this.f31457b)) {
                    cropImageView.m4132a(a - (cropImageView.f31528g[0] - this.f31459d), a2 - (cropImageView.f31528g[1] - this.f31460e));
                    if (!this.f31465j) {
                        cropImageView.m4156b(this.f31463h + c, cropImageView.f31444n.centerX(), cropImageView.f31444n.centerY());
                    }
                    if (!cropImageView.m4153d()) {
                        cropImageView.post(this);
                    }
                }
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.view.CropImageView$b */
    /* loaded from: classes2.dex */
    private static class RunnableC5891b implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f31466a;

        /* renamed from: b */
        private final long f31467b;

        /* renamed from: c */
        private final long f31468c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f31469d;

        /* renamed from: e */
        private final float f31470e;

        /* renamed from: f */
        private final float f31471f;

        /* renamed from: g */
        private final float f31472g;

        public RunnableC5891b(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.f31466a = new WeakReference<>(cropImageView);
            this.f31467b = j;
            this.f31469d = f;
            this.f31470e = f2;
            this.f31471f = f3;
            this.f31472g = f4;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f31466a.get();
            if (cropImageView != null) {
                float min = (float) Math.min(this.f31467b, System.currentTimeMillis() - this.f31468c);
                float c = CubicEasing.m4226c(min, 0.0f, this.f31470e, (float) this.f31467b);
                if (min < ((float) this.f31467b)) {
                    cropImageView.m4156b(this.f31469d + c, this.f31471f, this.f31472g);
                    cropImageView.post(this);
                    return;
                }
                cropImageView.m4159b();
            }
        }
    }
}
