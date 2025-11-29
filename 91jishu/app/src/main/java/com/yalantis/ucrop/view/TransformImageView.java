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
import com.yalantis.ucrop.p387k.AbstractC6847b;
import com.yalantis.ucrop.p388l.C6853c;
import com.yalantis.ucrop.p390n.C6858a;
import com.yalantis.ucrop.p390n.C6861d;
import com.yalantis.ucrop.p390n.C6867g;

/* loaded from: classes2.dex */
public class TransformImageView extends ImageView {

    /* renamed from: a */
    protected final float[] f28603a;

    /* renamed from: b */
    protected final float[] f28604b;

    /* renamed from: c */
    private final float[] f28605c;

    /* renamed from: d */
    protected Matrix f28606d;

    /* renamed from: e */
    protected int f28607e;

    /* renamed from: f */
    protected int f28608f;

    /* renamed from: g */
    protected AbstractC6879b f28609g;

    /* renamed from: h */
    private float[] f28610h;

    /* renamed from: i */
    private float[] f28611i;

    /* renamed from: j */
    protected boolean f28612j;

    /* renamed from: k */
    protected boolean f28613k;

    /* renamed from: l */
    private int f28614l;

    /* renamed from: m */
    private String f28615m;

    /* renamed from: n */
    private String f28616n;

    /* renamed from: o */
    private C6853c f28617o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.TransformImageView$a */
    /* loaded from: classes2.dex */
    public class C6878a implements AbstractC6847b {
        C6878a() {
        }

        @Override // com.yalantis.ucrop.p387k.AbstractC6847b
        /* renamed from: a */
        public void mo2594a(Bitmap bitmap, C6853c c6853c, String str, String str2) {
            TransformImageView.this.f28615m = str;
            TransformImageView.this.f28616n = str2;
            TransformImageView.this.f28617o = c6853c;
            TransformImageView transformImageView = TransformImageView.this;
            transformImageView.f28612j = true;
            transformImageView.setImageBitmap(bitmap);
        }

        @Override // com.yalantis.ucrop.p387k.AbstractC6847b
        /* renamed from: b */
        public void mo2593b(Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            AbstractC6879b abstractC6879b = TransformImageView.this.f28609g;
            if (abstractC6879b != null) {
                abstractC6879b.mo2590c(exc);
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.view.TransformImageView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6879b {
        /* renamed from: a */
        void mo2592a(float f);

        /* renamed from: b */
        void mo2591b();

        /* renamed from: c */
        void mo2590c(Exception exc);

        /* renamed from: d */
        void mo2589d(float f);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28603a = new float[8];
        this.f28604b = new float[2];
        this.f28605c = new float[9];
        this.f28606d = new Matrix();
        this.f28612j = false;
        this.f28613k = false;
        this.f28614l = 0;
        mo2601g();
    }

    /* renamed from: m */
    private void m2595m() {
        this.f28606d.mapPoints(this.f28603a, this.f28610h);
        this.f28606d.mapPoints(this.f28604b, this.f28611i);
    }

    /* renamed from: d */
    public float m2604d(Matrix matrix) {
        return (float) (-(Math.atan2(m2602f(matrix, 1), m2602f(matrix, 0)) * 57.29577951308232d));
    }

    /* renamed from: e */
    public float m2603e(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m2602f(matrix, 0), 2.0d) + Math.pow(m2602f(matrix, 3), 2.0d));
    }

    /* renamed from: f */
    protected float m2602f(Matrix matrix, int i) {
        matrix.getValues(this.f28605c);
        return this.f28605c[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo2601g() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public float getCurrentAngle() {
        return m2604d(this.f28606d);
    }

    public float getCurrentScale() {
        return m2603e(this.f28606d);
    }

    public C6853c getExifInfo() {
        return this.f28617o;
    }

    public String getImageInputPath() {
        return this.f28615m;
    }

    public String getImageOutputPath() {
        return this.f28616n;
    }

    public int getMaxBitmapSize() {
        if (this.f28614l <= 0) {
            this.f28614l = C6858a.m2682b(getContext());
        }
        return this.f28614l;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof C6861d)) {
            return null;
        }
        return ((C6861d) getDrawable()).m2670a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo2600h() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.f28610h = C6867g.m2646b(rectF);
        this.f28611i = C6867g.m2647a(rectF);
        this.f28613k = true;
        AbstractC6879b abstractC6879b = this.f28609g;
        if (abstractC6879b == null) {
            return;
        }
        abstractC6879b.mo2591b();
    }

    /* renamed from: i */
    public void m2599i(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f28606d.postRotate(f, f2, f3);
            setImageMatrix(this.f28606d);
            AbstractC6879b abstractC6879b = this.f28609g;
            if (abstractC6879b == null) {
                return;
            }
            abstractC6879b.mo2592a(m2604d(this.f28606d));
        }
    }

    /* renamed from: j */
    public void mo2598j(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f28606d.postScale(f, f, f2, f3);
            setImageMatrix(this.f28606d);
            AbstractC6879b abstractC6879b = this.f28609g;
            if (abstractC6879b == null) {
                return;
            }
            abstractC6879b.mo2589d(m2603e(this.f28606d));
        }
    }

    /* renamed from: k */
    public void m2597k(float f, float f2) {
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        this.f28606d.postTranslate(f, f2);
        setImageMatrix(this.f28606d);
    }

    /* renamed from: l */
    public void m2596l(Uri uri, Uri uri2) {
        int maxBitmapSize = getMaxBitmapSize();
        C6858a.m2680d(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new C6878a());
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.f28612j && !this.f28613k)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f28607e = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f28608f = (getHeight() - getPaddingBottom()) - paddingTop;
            mo2600h();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new C6861d(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f28606d.set(matrix);
        m2595m();
    }

    public void setMaxBitmapSize(int i) {
        this.f28614l = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(AbstractC6879b abstractC6879b) {
        this.f28609g = abstractC6879b;
    }
}
