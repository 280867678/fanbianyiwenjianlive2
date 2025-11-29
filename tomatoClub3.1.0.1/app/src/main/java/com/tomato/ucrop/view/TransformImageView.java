package com.tomato.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public class TransformImageView extends ImageView {
    protected final float[] a;
    protected final float[] b;
    private final float[] c;
    protected Matrix d;
    protected int e;
    protected int f;
    protected b g;
    private float[] h;
    private float[] i;
    protected boolean j;
    protected boolean k;
    private int l;
    private String m;
    private String n;
    private com.tomato.ucrop.model.b o;

    /* loaded from: classes2.dex */
    class a implements nn {
        a() {
        }

        @Override // defpackage.nn
        public void a(@NonNull Bitmap bitmap, @NonNull com.tomato.ucrop.model.b bVar, @NonNull String str, @Nullable String str2) {
            TransformImageView.this.m = str;
            TransformImageView.this.n = str2;
            TransformImageView.this.o = bVar;
            TransformImageView transformImageView = TransformImageView.this;
            transformImageView.j = true;
            transformImageView.setImageBitmap(bitmap);
        }

        @Override // defpackage.nn
        public void onFailure(@NonNull Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            b bVar = TransformImageView.this.g;
            if (bVar != null) {
                bVar.onLoadFailure(exc);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void onLoadComplete();

        void onLoadFailure(@NonNull Exception exc);

        void onRotate(float f);

        void onScale(float f);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    private void c() {
        this.d.mapPoints(this.a, this.h);
        this.d.mapPoints(this.b, this.i);
    }

    public float getCurrentAngle() {
        return a(this.d);
    }

    public float getCurrentScale() {
        return b(this.d);
    }

    public com.tomato.ucrop.model.b getExifInfo() {
        return this.o;
    }

    public String getImageInputPath() {
        return this.m;
    }

    public String getImageOutputPath() {
        return this.n;
    }

    public int getMaxBitmapSize() {
        if (this.l <= 0) {
            this.l = sn.a(getContext());
        }
        return this.l;
    }

    @Nullable
    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof vn)) {
            return null;
        }
        return ((vn) getDrawable()).a();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.j && !this.k)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.e = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f = (getHeight() - getPaddingBottom()) - paddingTop;
            b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new vn(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.d.set(matrix);
        c();
    }

    public void setImageUri(@NonNull Uri uri, @Nullable Uri uri2) throws Exception {
        int maxBitmapSize = getMaxBitmapSize();
        sn.a(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new a());
    }

    public void setMaxBitmapSize(int i) {
        this.l = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(b bVar) {
        this.g = bVar;
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public float b(@NonNull Matrix matrix) {
        return (float) Math.sqrt(Math.pow(a(matrix, 0), 2.0d) + Math.pow(a(matrix, 3), 2.0d));
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new float[8];
        this.b = new float[2];
        this.c = new float[9];
        this.d = new Matrix();
        this.j = false;
        this.k = false;
        this.l = 0;
        a();
    }

    public float a(@NonNull Matrix matrix) {
        return (float) (-(Math.atan2(a(matrix, 1), a(matrix, 0)) * 57.29577951308232d));
    }

    public void b(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.d.postScale(f, f, f2, f3);
            setImageMatrix(this.d);
            b bVar = this.g;
            if (bVar != null) {
                bVar.onScale(b(this.d));
            }
        }
    }

    public void a(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.d.postTranslate(f, f2);
            setImageMatrix(this.d);
        }
    }

    public void a(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.d.postRotate(f, f2, f3);
            setImageMatrix(this.d);
            b bVar = this.g;
            if (bVar != null) {
                bVar.onRotate(a(this.d));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
            RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            this.h = yn.b(rectF);
            this.i = yn.a(rectF);
            this.k = true;
            b bVar = this.g;
            if (bVar != null) {
                bVar.onLoadComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected float a(@NonNull Matrix matrix, @IntRange(from = 0, to = 9) int i) {
        matrix.getValues(this.c);
        return this.c[i];
    }
}
