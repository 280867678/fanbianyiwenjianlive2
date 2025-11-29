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
import com.yalantis.ucrop.p392k.AbstractC7189b;
import com.yalantis.ucrop.p393l.C7195c;
import com.yalantis.ucrop.p395n.C7200a;
import com.yalantis.ucrop.p395n.C7203d;
import com.yalantis.ucrop.p395n.C7209g;

/* loaded from: classes2.dex */
public class TransformImageView extends ImageView {

    /* renamed from: a */
    protected final float[] f29361a;

    /* renamed from: b */
    protected final float[] f29362b;

    /* renamed from: c */
    private final float[] f29363c;

    /* renamed from: d */
    protected Matrix f29364d;

    /* renamed from: e */
    protected int f29365e;

    /* renamed from: f */
    protected int f29366f;

    /* renamed from: g */
    protected AbstractC7221b f29367g;

    /* renamed from: h */
    private float[] f29368h;

    /* renamed from: i */
    private float[] f29369i;

    /* renamed from: j */
    protected boolean f29370j;

    /* renamed from: k */
    protected boolean f29371k;

    /* renamed from: l */
    private int f29372l;

    /* renamed from: m */
    private String f29373m;

    /* renamed from: n */
    private String f29374n;

    /* renamed from: o */
    private C7195c f29375o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.TransformImageView$a */
    /* loaded from: classes2.dex */
    public class C7220a implements AbstractC7189b {
        C7220a() {
        }

        @Override // com.yalantis.ucrop.p392k.AbstractC7189b
        /* renamed from: a */
        public void mo2723a(Bitmap bitmap, C7195c c7195c, String str, String str2) {
            TransformImageView.this.f29373m = str;
            TransformImageView.this.f29374n = str2;
            TransformImageView.this.f29375o = c7195c;
            TransformImageView transformImageView = TransformImageView.this;
            transformImageView.f29370j = true;
            transformImageView.setImageBitmap(bitmap);
        }

        @Override // com.yalantis.ucrop.p392k.AbstractC7189b
        /* renamed from: b */
        public void mo2722b(Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            AbstractC7221b abstractC7221b = TransformImageView.this.f29367g;
            if (abstractC7221b != null) {
                abstractC7221b.mo2719c(exc);
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.view.TransformImageView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC7221b {
        /* renamed from: a */
        void mo2721a(float f);

        /* renamed from: b */
        void mo2720b();

        /* renamed from: c */
        void mo2719c(Exception exc);

        /* renamed from: d */
        void mo2718d(float f);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29361a = new float[8];
        this.f29362b = new float[2];
        this.f29363c = new float[9];
        this.f29364d = new Matrix();
        this.f29370j = false;
        this.f29371k = false;
        this.f29372l = 0;
        mo2730g();
    }

    /* renamed from: m */
    private void m2724m() {
        this.f29364d.mapPoints(this.f29361a, this.f29368h);
        this.f29364d.mapPoints(this.f29362b, this.f29369i);
    }

    /* renamed from: d */
    public float m2733d(Matrix matrix) {
        return (float) (-(Math.atan2(m2731f(matrix, 1), m2731f(matrix, 0)) * 57.29577951308232d));
    }

    /* renamed from: e */
    public float m2732e(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(m2731f(matrix, 0), 2.0d) + Math.pow(m2731f(matrix, 3), 2.0d));
    }

    /* renamed from: f */
    protected float m2731f(Matrix matrix, int i) {
        matrix.getValues(this.f29363c);
        return this.f29363c[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo2730g() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public float getCurrentAngle() {
        return m2733d(this.f29364d);
    }

    public float getCurrentScale() {
        return m2732e(this.f29364d);
    }

    public C7195c getExifInfo() {
        return this.f29375o;
    }

    public String getImageInputPath() {
        return this.f29373m;
    }

    public String getImageOutputPath() {
        return this.f29374n;
    }

    public int getMaxBitmapSize() {
        if (this.f29372l <= 0) {
            this.f29372l = C7200a.m2811b(getContext());
        }
        return this.f29372l;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof C7203d)) {
            return null;
        }
        return ((C7203d) getDrawable()).m2799a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo2729h() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.f29368h = C7209g.m2775b(rectF);
        this.f29369i = C7209g.m2776a(rectF);
        this.f29371k = true;
        AbstractC7221b abstractC7221b = this.f29367g;
        if (abstractC7221b == null) {
            return;
        }
        abstractC7221b.mo2720b();
    }

    /* renamed from: i */
    public void m2728i(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f29364d.postRotate(f, f2, f3);
            setImageMatrix(this.f29364d);
            AbstractC7221b abstractC7221b = this.f29367g;
            if (abstractC7221b == null) {
                return;
            }
            abstractC7221b.mo2721a(m2733d(this.f29364d));
        }
    }

    /* renamed from: j */
    public void mo2727j(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f29364d.postScale(f, f, f2, f3);
            setImageMatrix(this.f29364d);
            AbstractC7221b abstractC7221b = this.f29367g;
            if (abstractC7221b == null) {
                return;
            }
            abstractC7221b.mo2718d(m2732e(this.f29364d));
        }
    }

    /* renamed from: k */
    public void m2726k(float f, float f2) {
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        this.f29364d.postTranslate(f, f2);
        setImageMatrix(this.f29364d);
    }

    /* renamed from: l */
    public void m2725l(Uri uri, Uri uri2) {
        int maxBitmapSize = getMaxBitmapSize();
        C7200a.m2809d(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new C7220a());
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.f29370j && !this.f29371k)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f29365e = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f29366f = (getHeight() - getPaddingBottom()) - paddingTop;
            mo2729h();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new C7203d(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f29364d.set(matrix);
        m2724m();
    }

    public void setMaxBitmapSize(int i) {
        this.f29372l = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(AbstractC7221b abstractC7221b) {
        this.f29367g = abstractC7221b;
    }
}
