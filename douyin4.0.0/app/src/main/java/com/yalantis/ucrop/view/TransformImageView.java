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
import com.yalantis.ucrop.p337a.BitmapLoadCallback;
import com.yalantis.ucrop.p339c.BitmapLoadUtils;
import com.yalantis.ucrop.p339c.FastBitmapDrawable;
import com.yalantis.ucrop.p339c.RectUtils;

/* loaded from: classes2.dex */
public class TransformImageView extends ImageView {

    /* renamed from: a */
    private static final String f35148a = "TransformImageView";

    /* renamed from: b */
    private static final int f35149b = 8;

    /* renamed from: c */
    private static final int f35150c = 2;

    /* renamed from: d */
    private static final int f35151d = 9;

    /* renamed from: e */
    private final float[] f35152e;

    /* renamed from: f */
    protected final float[] f35153f;

    /* renamed from: g */
    protected final float[] f35154g;

    /* renamed from: h */
    protected Matrix f35155h;

    /* renamed from: i */
    protected int f35156i;

    /* renamed from: j */
    protected int f35157j;

    /* renamed from: k */
    protected AbstractC6967a f35158k;

    /* renamed from: l */
    protected boolean f35159l;

    /* renamed from: m */
    protected boolean f35160m;

    /* renamed from: n */
    private float[] f35161n;

    /* renamed from: o */
    private float[] f35162o;

    /* renamed from: p */
    private int f35163p;

    /* renamed from: q */
    private String f35164q;

    /* renamed from: r */
    private String f35165r;

    /* renamed from: s */
    private ExifInfo f35166s;

    /* renamed from: com.yalantis.ucrop.view.TransformImageView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6967a {
        /* renamed from: a */
        void mo4044a();

        /* renamed from: a */
        void mo4043a(float f);

        /* renamed from: a */
        void mo4042a(@NonNull Exception exc);

        /* renamed from: b */
        void mo4041b(float f);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f35153f = new float[8];
        this.f35154g = new float[2];
        this.f35152e = new float[9];
        this.f35155h = new Matrix();
        this.f35159l = false;
        this.f35160m = false;
        this.f35163p = 0;
        mo4047g();
    }

    public void setTransformImageListener(AbstractC6967a aVar) {
        this.f35158k = aVar;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w(f35148a, "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setMaxBitmapSize(int i) {
        this.f35163p = i;
    }

    public int getMaxBitmapSize() {
        if (this.f35163p <= 0) {
            this.f35163p = BitmapLoadUtils.m4162a(getContext());
        }
        return this.f35163p;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new FastBitmapDrawable(bitmap));
    }

    public String getImageInputPath() {
        return this.f35164q;
    }

    public String getImageOutputPath() {
        return this.f35165r;
    }

    public ExifInfo getExifInfo() {
        return this.f35166s;
    }

    /* renamed from: a */
    public void m4056a(@NonNull Uri uri, @Nullable Uri uri2) throws Exception {
        int maxBitmapSize = getMaxBitmapSize();
        BitmapLoadUtils.m4160a(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new BitmapLoadCallback() { // from class: com.yalantis.ucrop.view.TransformImageView.1
            @Override // com.yalantis.ucrop.p337a.BitmapLoadCallback
            /* renamed from: a */
            public void mo4046a(@NonNull Bitmap bitmap, @NonNull ExifInfo bVar, @NonNull String str, @Nullable String str2) {
                TransformImageView.this.f35164q = str;
                TransformImageView.this.f35165r = str2;
                TransformImageView.this.f35166s = bVar;
                TransformImageView transformImageView = TransformImageView.this;
                transformImageView.f35159l = true;
                transformImageView.setImageBitmap(bitmap);
            }

            @Override // com.yalantis.ucrop.p337a.BitmapLoadCallback
            /* renamed from: a */
            public void mo4045a(@NonNull Exception exc) {
                Log.e(TransformImageView.f35148a, "onFailure: setImageUri", exc);
                if (TransformImageView.this.f35158k != null) {
                    TransformImageView.this.f35158k.mo4042a(exc);
                }
            }
        });
    }

    public float getCurrentScale() {
        return m4058a(this.f35155h);
    }

    /* renamed from: a */
    public float m4058a(@NonNull Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m4057a(matrix, 0), 2.0d) + Math.pow(m4057a(matrix, 3), 2.0d));
    }

    public float getCurrentAngle() {
        return m4052b(this.f35155h);
    }

    /* renamed from: b */
    public float m4052b(@NonNull Matrix matrix) {
        return (float) (-(Math.atan2(m4057a(matrix, 1), m4057a(matrix, 0)) * 57.29577951308232d));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f35155h.set(matrix);
        m4060a();
    }

    @Nullable
    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof FastBitmapDrawable)) {
            return null;
        }
        return ((FastBitmapDrawable) getDrawable()).m4149a();
    }

    /* renamed from: a */
    public void m4059a(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.f35155h.postTranslate(f, f2);
            setImageMatrix(this.f35155h);
        }
    }

    /* renamed from: c */
    public void mo4049c(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f35155h.postScale(f, f, f2, f3);
            setImageMatrix(this.f35155h);
            AbstractC6967a aVar = this.f35158k;
            if (aVar != null) {
                aVar.mo4041b(m4058a(this.f35155h));
            }
        }
    }

    /* renamed from: d */
    public void m4048d(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f35155h.postRotate(f, f2, f3);
            setImageMatrix(this.f35155h);
            AbstractC6967a aVar = this.f35158k;
            if (aVar != null) {
                aVar.mo4043a(m4052b(this.f35155h));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo4047g() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.f35159l && !this.f35160m)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f35156i = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f35157j = (getHeight() - getPaddingBottom()) - paddingTop;
            mo4050c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo4050c() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            Log.d(f35148a, String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
            RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            this.f35161n = RectUtils.m4124a(rectF);
            this.f35162o = RectUtils.m4122b(rectF);
            this.f35160m = true;
            AbstractC6967a aVar = this.f35158k;
            if (aVar != null) {
                aVar.mo4044a();
            }
        }
    }

    /* renamed from: a */
    protected float m4057a(@NonNull Matrix matrix, @IntRange(from = 0, m43838to = 9) int i) {
        matrix.getValues(this.f35152e);
        return this.f35152e[i];
    }

    /* renamed from: a */
    protected void m4053a(@NonNull String str, @NonNull Matrix matrix) {
        float a = m4057a(matrix, 2);
        float a2 = m4057a(matrix, 5);
        float a3 = m4058a(matrix);
        float b = m4052b(matrix);
        Log.d(f35148a, str + ": matrix: { x: " + a + ", y: " + a2 + ", scale: " + a3 + ", angle: " + b + " }");
    }

    /* renamed from: a */
    private void m4060a() {
        this.f35155h.mapPoints(this.f35153f, this.f35161n);
        this.f35155h.mapPoints(this.f35154g, this.f35162o);
    }
}
