package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.f.d;
import com.yalantis.ucrop.f.g;

/* loaded from: classes2.dex */
public class TransformImageView extends ImageView {
    private static final String D0 = "TransformImageView";
    private static final int E0 = 8;
    private static final int F0 = 2;
    private static final int G0 = 9;
    private String A0;
    private String B0;
    private com.yalantis.ucrop.model.b C0;
    protected final float[] o0;
    protected final float[] p0;
    private final float[] q0;
    protected Matrix r0;
    protected int s0;
    protected int t0;
    protected b u0;
    private float[] v0;
    private float[] w0;
    protected boolean x0;
    protected boolean y0;
    private int z0;

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void a(float f);

        void a(@NonNull Exception exc);

        void b(float f);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    private void c() {
        this.r0.mapPoints(this.o0, this.v0);
        this.r0.mapPoints(this.p0, this.w0);
    }

    public float getCurrentAngle() {
        return a(this.r0);
    }

    public float getCurrentScale() {
        return b(this.r0);
    }

    public com.yalantis.ucrop.model.b getExifInfo() {
        return this.C0;
    }

    public String getImageInputPath() {
        return this.A0;
    }

    public String getImageOutputPath() {
        return this.B0;
    }

    public int getMaxBitmapSize() {
        if (this.z0 <= 0) {
            this.z0 = com.yalantis.ucrop.f.a.a(getContext());
        }
        return this.z0;
    }

    @Nullable
    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof d)) {
            return null;
        }
        return ((d) getDrawable()).a();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.x0 && !this.y0)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.s0 = (getWidth() - getPaddingRight()) - paddingLeft;
            this.t0 = (getHeight() - getPaddingBottom()) - paddingTop;
            b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new d(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.r0.set(matrix);
        c();
    }

    public void setMaxBitmapSize(int i) {
        this.z0 = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w(D0, "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(b bVar) {
        this.u0 = bVar;
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public float b(@NonNull Matrix matrix) {
        return (float) Math.sqrt(Math.pow(a(matrix, 0), 2.0d) + Math.pow(a(matrix, 3), 2.0d));
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = new float[8];
        this.p0 = new float[2];
        this.q0 = new float[9];
        this.r0 = new Matrix();
        this.x0 = false;
        this.y0 = false;
        this.z0 = 0;
        a();
    }

    public void a(@NonNull Uri uri, @Nullable Uri uri2) throws Exception {
        int maxBitmapSize = getMaxBitmapSize();
        com.yalantis.ucrop.f.a.a(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new a());
    }

    /* loaded from: classes2.dex */
    class a implements com.yalantis.ucrop.d.b {
        a() {
        }

        @Override // com.yalantis.ucrop.d.b
        public void a(@NonNull Bitmap bitmap, @NonNull com.yalantis.ucrop.model.b bVar, @NonNull String str, @Nullable String str2) {
            TransformImageView.this.A0 = str;
            TransformImageView.this.B0 = str2;
            TransformImageView.this.C0 = bVar;
            TransformImageView transformImageView = TransformImageView.this;
            transformImageView.x0 = true;
            transformImageView.setImageBitmap(bitmap);
        }

        @Override // com.yalantis.ucrop.d.b
        public void a(@NonNull Exception exc) {
            Log.e(TransformImageView.D0, "onFailure: setImageUri", exc);
            b bVar = TransformImageView.this.u0;
            if (bVar != null) {
                bVar.a(exc);
            }
        }
    }

    public float a(@NonNull Matrix matrix) {
        return (float) (-(Math.atan2(a(matrix, 1), a(matrix, 0)) * 57.29577951308232d));
    }

    public void b(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.r0.postScale(f, f, f2, f3);
            setImageMatrix(this.r0);
            b bVar = this.u0;
            if (bVar != null) {
                bVar.b(b(this.r0));
            }
        }
    }

    public void a(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.r0.postTranslate(f, f2);
            setImageMatrix(this.r0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            Log.d(D0, String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
            RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            this.v0 = g.b(rectF);
            this.w0 = g.a(rectF);
            this.y0 = true;
            b bVar = this.u0;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public void a(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.r0.postRotate(f, f2, f3);
            setImageMatrix(this.r0);
            b bVar = this.u0;
            if (bVar != null) {
                bVar.a(a(this.r0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected float a(@NonNull Matrix matrix, @IntRange(from = 0, to = 9) int i) {
        matrix.getValues(this.q0);
        return this.q0[i];
    }

    protected void a(@NonNull String str, @NonNull Matrix matrix) {
        float a2 = a(matrix, 2);
        float a3 = a(matrix, 5);
        float b2 = b(matrix);
        float a4 = a(matrix);
        Log.d(D0, str + ": matrix: { x: " + a2 + ", y: " + a3 + ", scale: " + b2 + ", angle: " + a4 + " }");
    }
}
