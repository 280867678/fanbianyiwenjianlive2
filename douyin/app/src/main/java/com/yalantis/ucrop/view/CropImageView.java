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
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.d.c;
import com.yalantis.ucrop.f.g;
import com.yalantis.ucrop.view.TransformImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CropImageView extends TransformImageView {
    public static final int T0 = 0;
    public static final int U0 = 500;
    public static final float V0 = 10.0f;
    public static final float W0 = 0.0f;
    public static final float X0 = 0.0f;
    private final RectF H0;
    private final Matrix I0;
    private float J0;
    private float K0;
    private c L0;
    private Runnable M0;
    private Runnable N0;
    private float O0;
    private float P0;
    private int Q0;
    private int R0;
    private long S0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class a implements Runnable {
        private final WeakReference<CropImageView> o0;
        private final long p0;
        private final long q0 = System.currentTimeMillis();
        private final float r0;
        private final float s0;
        private final float t0;
        private final float u0;
        private final float v0;
        private final float w0;
        private final boolean x0;

        public a(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.o0 = new WeakReference<>(cropImageView);
            this.p0 = j;
            this.r0 = f;
            this.s0 = f2;
            this.t0 = f3;
            this.u0 = f4;
            this.v0 = f5;
            this.w0 = f6;
            this.x0 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.o0.get();
            if (cropImageView != null) {
                float min = (float) Math.min(this.p0, System.currentTimeMillis() - this.q0);
                float c2 = com.yalantis.ucrop.f.b.c(min, 0.0f, this.t0, (float) this.p0);
                float c3 = com.yalantis.ucrop.f.b.c(min, 0.0f, this.u0, (float) this.p0);
                float b2 = com.yalantis.ucrop.f.b.b(min, 0.0f, this.w0, (float) this.p0);
                if (min < ((float) this.p0)) {
                    float[] fArr = cropImageView.p0;
                    cropImageView.a(c2 - (fArr[0] - this.r0), c3 - (fArr[1] - this.s0));
                    if (!this.x0) {
                        cropImageView.c(this.v0 + b2, cropImageView.H0.centerX(), cropImageView.H0.centerY());
                    }
                    if (!cropImageView.d()) {
                        cropImageView.post(this);
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class b implements Runnable {
        private final WeakReference<CropImageView> o0;
        private final long p0;
        private final long q0 = System.currentTimeMillis();
        private final float r0;
        private final float s0;
        private final float t0;
        private final float u0;

        public b(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.o0 = new WeakReference<>(cropImageView);
            this.p0 = j;
            this.r0 = f;
            this.s0 = f2;
            this.t0 = f3;
            this.u0 = f4;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.o0.get();
            if (cropImageView != null) {
                float min = (float) Math.min(this.p0, System.currentTimeMillis() - this.q0);
                float b2 = com.yalantis.ucrop.f.b.b(min, 0.0f, this.s0, (float) this.p0);
                if (min < ((float) this.p0)) {
                    cropImageView.c(this.r0 + b2, this.t0, this.u0);
                    cropImageView.post(this);
                    return;
                }
                cropImageView.e();
            }
        }
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    private float[] f() {
        this.I0.reset();
        this.I0.setRotate(-getCurrentAngle());
        float[] fArr = this.o0;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        float[] b2 = g.b(this.H0);
        this.I0.mapPoints(copyOf);
        this.I0.mapPoints(b2);
        RectF b3 = g.b(copyOf);
        RectF b4 = g.b(b2);
        float f = b3.left - b4.left;
        float f2 = b3.top - b4.top;
        float f3 = b3.right - b4.right;
        float f4 = b3.bottom - b4.bottom;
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
        this.I0.reset();
        this.I0.setRotate(getCurrentAngle());
        this.I0.mapPoints(fArr2);
        return fArr2;
    }

    private void g() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            b(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    public void b(float f) {
        c(f, this.H0.centerX(), this.H0.centerY());
    }

    public void c(float f) {
        d(f, this.H0.centerX(), this.H0.centerY());
    }

    public void d(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            b(f / getCurrentScale(), f2, f3);
        }
    }

    public void e() {
        setImageToWrapCropBounds(true);
    }

    @Nullable
    public c getCropBoundsChangeListener() {
        return this.L0;
    }

    public float getMaxScale() {
        return this.O0;
    }

    public float getMinScale() {
        return this.P0;
    }

    public float getTargetAspectRatio() {
        return this.J0;
    }

    public void setCropBoundsChangeListener(@Nullable c cVar) {
        this.L0 = cVar;
    }

    public void setCropRect(RectF rectF) {
        this.J0 = rectF.width() / rectF.height();
        this.H0.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        g();
        e();
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float f2;
        float f3;
        if (this.y0 && !d()) {
            float[] fArr = this.p0;
            float f4 = fArr[0];
            float f5 = fArr[1];
            float currentScale = getCurrentScale();
            float centerX = this.H0.centerX() - f4;
            float centerY = this.H0.centerY() - f5;
            this.I0.reset();
            this.I0.setTranslate(centerX, centerY);
            float[] fArr2 = this.o0;
            float[] copyOf = Arrays.copyOf(fArr2, fArr2.length);
            this.I0.mapPoints(copyOf);
            boolean a2 = a(copyOf);
            if (a2) {
                float[] f6 = f();
                f3 = -(f6[0] + f6[2]);
                f2 = -(f6[1] + f6[3]);
                f = 0.0f;
            } else {
                RectF rectF = new RectF(this.H0);
                this.I0.reset();
                this.I0.setRotate(getCurrentAngle());
                this.I0.mapRect(rectF);
                float[] a3 = g.a(this.o0);
                f = (Math.max(rectF.width() / a3[0], rectF.height() / a3[1]) * currentScale) - currentScale;
                f3 = centerX;
                f2 = centerY;
            }
            if (z) {
                a aVar = new a(this, this.S0, f4, f5, f3, f2, currentScale, f, a2);
                this.M0 = aVar;
                post(aVar);
                return;
            }
            a(f3, f2);
            if (!a2) {
                c(currentScale + f, this.H0.centerX(), this.H0.centerY());
            }
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(@IntRange(from = 100) long j) {
        if (j > 0) {
            this.S0 = j;
            return;
        }
        throw new IllegalArgumentException("Animation duration cannot be negative value.");
    }

    public void setMaxResultImageSizeX(@IntRange(from = 10) int i) {
        this.Q0 = i;
    }

    public void setMaxResultImageSizeY(@IntRange(from = 10) int i) {
        this.R0 = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.K0 = f;
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.J0 = f;
            return;
        }
        if (f == 0.0f) {
            this.J0 = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        } else {
            this.J0 = f;
        }
        c cVar = this.L0;
        if (cVar != null) {
            cVar.a(this.J0);
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(@NonNull Bitmap.CompressFormat compressFormat, int i, @Nullable com.yalantis.ucrop.d.a aVar) {
        c();
        setImageToWrapCropBounds(false);
        new com.yalantis.ucrop.e.a(getContext(), getViewBitmap(), new com.yalantis.ucrop.model.c(this.H0, g.b(this.o0), getCurrentScale(), getCurrentAngle()), new com.yalantis.ucrop.model.a(this.Q0, this.R0, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo()), aVar).execute(new Void[0]);
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    public void b(float f, float f2, float f3) {
        if (f > 1.0f && getCurrentScale() * f <= getMaxScale()) {
            super.b(f, f2, f3);
        } else if (f < 1.0f && getCurrentScale() * f >= getMinScale()) {
            super.b(f, f2, f3);
        }
    }

    public void c(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            b(f / getCurrentScale(), f2, f3);
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.H0 = new RectF();
        this.I0 = new Matrix();
        this.K0 = 10.0f;
        this.N0 = null;
        this.Q0 = 0;
        this.R0 = 0;
        this.S0 = 500L;
    }

    protected boolean d() {
        return a(this.o0);
    }

    public void c() {
        removeCallbacks(this.M0);
        removeCallbacks(this.N0);
    }

    private void c(float f, float f2) {
        float width = this.H0.width();
        float height = this.H0.height();
        float max = Math.max(this.H0.width() / f, this.H0.height() / f2);
        RectF rectF = this.H0;
        float f3 = ((height - (f2 * max)) / 2.0f) + rectF.top;
        this.r0.reset();
        this.r0.postScale(max, max);
        this.r0.postTranslate(((width - (f * max)) / 2.0f) + rectF.left, f3);
        setImageMatrix(this.r0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yalantis.ucrop.view.TransformImageView
    public void b() {
        int i;
        int i2;
        int i3;
        super.b();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            if (this.J0 == 0.0f) {
                this.J0 = intrinsicWidth / intrinsicHeight;
            }
            int i4 = this.s0;
            float f = this.J0;
            int i5 = (int) (i4 / f);
            int i6 = this.t0;
            if (i5 > i6) {
                this.H0.set((i4 - ((int) (i6 * f))) / 2, 0.0f, i2 + i3, i6);
            } else {
                this.H0.set(0.0f, (i6 - i5) / 2, i4, i5 + i);
            }
            b(intrinsicWidth, intrinsicHeight);
            c(intrinsicWidth, intrinsicHeight);
            c cVar = this.L0;
            if (cVar != null) {
                cVar.a(this.J0);
            }
            TransformImageView.b bVar = this.u0;
            if (bVar != null) {
                bVar.b(getCurrentScale());
                this.u0.a(getCurrentAngle());
            }
        }
    }

    public void a(float f) {
        a(f, this.H0.centerX(), this.H0.centerY());
    }

    protected boolean a(float[] fArr) {
        this.I0.reset();
        this.I0.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        this.I0.mapPoints(copyOf);
        float[] b2 = g.b(this.H0);
        this.I0.mapPoints(b2);
        return g.b(copyOf).contains(g.b(b2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        b bVar = new b(this, j, currentScale, f - currentScale, f2, f3);
        this.N0 = bVar;
        post(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(@NonNull TypedArray typedArray) {
        float abs = Math.abs(typedArray.getFloat(R.styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float abs2 = Math.abs(typedArray.getFloat(R.styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (abs == 0.0f || abs2 == 0.0f) {
            this.J0 = 0.0f;
        } else {
            this.J0 = abs / abs2;
        }
    }

    private void b(float f, float f2) {
        this.P0 = Math.min(Math.min(this.H0.width() / f, this.H0.width() / f2), Math.min(this.H0.height() / f2, this.H0.height() / f));
        this.O0 = this.P0 * this.K0;
    }
}
