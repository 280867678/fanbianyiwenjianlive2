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
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.p308a.BitmapLoadCallback;
import com.yalantis.ucrop.p310c.BitmapLoadUtils;
import com.yalantis.ucrop.p310c.FastBitmapDrawable;
import com.yalantis.ucrop.p310c.RectUtils;

/* loaded from: classes2.dex */
public class TransformImageView extends ImageView {

    /* renamed from: a */
    private static final String f31522a = "TransformImageView";

    /* renamed from: b */
    private static final int f31523b = 8;

    /* renamed from: c */
    private static final int f31524c = 2;

    /* renamed from: d */
    private static final int f31525d = 9;

    /* renamed from: e */
    private final float[] f31526e;

    /* renamed from: f */
    protected final float[] f31527f;

    /* renamed from: g */
    protected final float[] f31528g;

    /* renamed from: h */
    protected Matrix f31529h;

    /* renamed from: i */
    protected int f31530i;

    /* renamed from: j */
    protected int f31531j;

    /* renamed from: k */
    protected AbstractC5897a f31532k;

    /* renamed from: l */
    protected boolean f31533l;

    /* renamed from: m */
    protected boolean f31534m;

    /* renamed from: n */
    private float[] f31535n;

    /* renamed from: o */
    private float[] f31536o;

    /* renamed from: p */
    private int f31537p;

    /* renamed from: q */
    private String f31538q;

    /* renamed from: r */
    private String f31539r;

    /* renamed from: s */
    private ExifInfo f31540s;

    /* renamed from: com.yalantis.ucrop.view.TransformImageView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5897a {
        /* renamed from: a */
        void mo4117a();

        /* renamed from: a */
        void mo4116a(float f);

        /* renamed from: a */
        void mo4115a(@NonNull Exception exc);

        /* renamed from: b */
        void mo4114b(float f);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31527f = new float[8];
        this.f31528g = new float[2];
        this.f31526e = new float[9];
        this.f31529h = new Matrix();
        this.f31533l = false;
        this.f31534m = false;
        this.f31537p = 0;
        mo4120g();
    }

    public void setTransformImageListener(AbstractC5897a aVar) {
        this.f31532k = aVar;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w(f31522a, "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setMaxBitmapSize(int i) {
        this.f31537p = i;
    }

    public int getMaxBitmapSize() {
        if (this.f31537p <= 0) {
            this.f31537p = BitmapLoadUtils.m4235a(getContext());
        }
        return this.f31537p;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new FastBitmapDrawable(bitmap));
    }

    public String getImageInputPath() {
        return this.f31538q;
    }

    public String getImageOutputPath() {
        return this.f31539r;
    }

    public ExifInfo getExifInfo() {
        return this.f31540s;
    }

    /* renamed from: a */
    public void m4129a(@NonNull Uri uri, @Nullable Uri uri2) throws Exception {
        int maxBitmapSize = getMaxBitmapSize();
        BitmapLoadUtils.m4233a(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new BitmapLoadCallback() { // from class: com.yalantis.ucrop.view.TransformImageView.1
            @Override // com.yalantis.ucrop.p308a.BitmapLoadCallback
            /* renamed from: a */
            public void mo4119a(@NonNull Bitmap bitmap, @NonNull ExifInfo bVar, @NonNull String str, @Nullable String str2) {
                TransformImageView.this.f31538q = str;
                TransformImageView.this.f31539r = str2;
                TransformImageView.this.f31540s = bVar;
                TransformImageView transformImageView = TransformImageView.this;
                transformImageView.f31533l = true;
                transformImageView.setImageBitmap(bitmap);
            }

            @Override // com.yalantis.ucrop.p308a.BitmapLoadCallback
            /* renamed from: a */
            public void mo4118a(@NonNull Exception exc) {
                Log.e(TransformImageView.f31522a, "onFailure: setImageUri", exc);
                if (TransformImageView.this.f31532k != null) {
                    TransformImageView.this.f31532k.mo4115a(exc);
                }
            }
        });
    }

    public float getCurrentScale() {
        return m4131a(this.f31529h);
    }

    /* renamed from: a */
    public float m4131a(@NonNull Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m4130a(matrix, 0), 2.0d) + Math.pow(m4130a(matrix, 3), 2.0d));
    }

    public float getCurrentAngle() {
        return m4125b(this.f31529h);
    }

    /* renamed from: b */
    public float m4125b(@NonNull Matrix matrix) {
        return (float) (-(Math.atan2(m4130a(matrix, 1), m4130a(matrix, 0)) * 57.29577951308232d));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f31529h.set(matrix);
        m4133a();
    }

    @Nullable
    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof FastBitmapDrawable)) {
            return null;
        }
        return ((FastBitmapDrawable) getDrawable()).m4222a();
    }

    /* renamed from: a */
    public void m4132a(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.f31529h.postTranslate(f, f2);
            setImageMatrix(this.f31529h);
        }
    }

    /* renamed from: c */
    public void mo4122c(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f31529h.postScale(f, f, f2, f3);
            setImageMatrix(this.f31529h);
            AbstractC5897a aVar = this.f31532k;
            if (aVar != null) {
                aVar.mo4114b(m4131a(this.f31529h));
            }
        }
    }

    /* renamed from: d */
    public void m4121d(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f31529h.postRotate(f, f2, f3);
            setImageMatrix(this.f31529h);
            AbstractC5897a aVar = this.f31532k;
            if (aVar != null) {
                aVar.mo4116a(m4125b(this.f31529h));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo4120g() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.f31533l && !this.f31534m)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f31530i = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f31531j = (getHeight() - getPaddingBottom()) - paddingTop;
            mo4123c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo4123c() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            Log.d(f31522a, String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
            RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            this.f31535n = RectUtils.m4197a(rectF);
            this.f31536o = RectUtils.m4195b(rectF);
            this.f31534m = true;
            AbstractC5897a aVar = this.f31532k;
            if (aVar != null) {
                aVar.mo4117a();
            }
        }
    }

    /* renamed from: a */
    protected float m4130a(@NonNull Matrix matrix, @IntRange(from = 0, m38905to = 9) int i) {
        matrix.getValues(this.f31526e);
        return this.f31526e[i];
    }

    /* renamed from: a */
    protected void m4126a(@NonNull String str, @NonNull Matrix matrix) {
        float a = m4130a(matrix, 2);
        float a2 = m4130a(matrix, 5);
        float a3 = m4131a(matrix);
        float b = m4125b(matrix);
        Log.d(f31522a, str + ": matrix: { x: " + a + ", y: " + a2 + ", scale: " + a3 + ", angle: " + b + " }");
    }

    /* renamed from: a */
    private void m4133a() {
        this.f31529h.mapPoints(this.f31527f, this.f31535n);
        this.f31529h.mapPoints(this.f31528g, this.f31536o);
    }
}
