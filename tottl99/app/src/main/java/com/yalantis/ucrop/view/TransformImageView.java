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
import com.yalantis.ucrop.p388k.AbstractC6820b;
import com.yalantis.ucrop.p389l.C6826c;
import com.yalantis.ucrop.p391n.C6831a;
import com.yalantis.ucrop.p391n.C6834d;
import com.yalantis.ucrop.p391n.C6840g;

/* loaded from: classes2.dex */
public class TransformImageView extends ImageView {

    /* renamed from: a */
    protected final float[] f25754a;

    /* renamed from: b */
    protected final float[] f25755b;

    /* renamed from: c */
    private final float[] f25756c;

    /* renamed from: d */
    protected Matrix f25757d;

    /* renamed from: e */
    protected int f25758e;

    /* renamed from: f */
    protected int f25759f;

    /* renamed from: g */
    protected AbstractC6852b f25760g;

    /* renamed from: h */
    private float[] f25761h;

    /* renamed from: i */
    private float[] f25762i;

    /* renamed from: j */
    protected boolean f25763j;

    /* renamed from: k */
    protected boolean f25764k;

    /* renamed from: l */
    private int f25765l;

    /* renamed from: m */
    private String f25766m;

    /* renamed from: n */
    private String f25767n;

    /* renamed from: o */
    private C6826c f25768o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.yalantis.ucrop.view.TransformImageView$a */
    /* loaded from: classes2.dex */
    public class C6851a implements AbstractC6820b {
        C6851a() {
        }

        @Override // com.yalantis.ucrop.p388k.AbstractC6820b
        /* renamed from: a */
        public void mo24353a(Bitmap bitmap, C6826c c6826c, String str, String str2) {
            TransformImageView.this.f25766m = str;
            TransformImageView.this.f25767n = str2;
            TransformImageView.this.f25768o = c6826c;
            TransformImageView transformImageView = TransformImageView.this;
            transformImageView.f25763j = true;
            transformImageView.setImageBitmap(bitmap);
        }

        @Override // com.yalantis.ucrop.p388k.AbstractC6820b
        /* renamed from: b */
        public void mo24354b(Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            AbstractC6852b abstractC6852b = TransformImageView.this.f25760g;
            if (abstractC6852b != null) {
                abstractC6852b.mo24329c(exc);
            }
        }
    }

    /* renamed from: com.yalantis.ucrop.view.TransformImageView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6852b {
        /* renamed from: a */
        void mo24327a(float f);

        /* renamed from: b */
        void mo24328b();

        /* renamed from: c */
        void mo24329c(Exception exc);

        /* renamed from: d */
        void mo24330d(float f);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25754a = new float[8];
        this.f25755b = new float[2];
        this.f25756c = new float[9];
        this.f25757d = new Matrix();
        this.f25763j = false;
        this.f25764k = false;
        this.f25765l = 0;
        mo24441g();
    }

    /* renamed from: m */
    private void m29744m() {
        this.f25757d.mapPoints(this.f25754a, this.f25761h);
        this.f25757d.mapPoints(this.f25755b, this.f25762i);
    }

    /* renamed from: d */
    public float mo24476d(Matrix matrix) {
        return (float) (-(Math.atan2(mo24478f(matrix, 1), mo24478f(matrix, 0)) * 57.29577951308232d));
    }

    /* renamed from: e */
    public float mo24477e(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(mo24478f(matrix, 0), 2.0d) + Math.pow(mo24478f(matrix, 3), 2.0d));
    }

    /* renamed from: f */
    protected float mo24478f(Matrix matrix, int i) {
        matrix.getValues(this.f25756c);
        return this.f25756c[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo24441g() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public float getCurrentAngle() {
        return mo24476d(this.f25757d);
    }

    public float getCurrentScale() {
        return mo24477e(this.f25757d);
    }

    public C6826c getExifInfo() {
        return this.f25768o;
    }

    public String getImageInputPath() {
        return this.f25766m;
    }

    public String getImageOutputPath() {
        return this.f25767n;
    }

    public int getMaxBitmapSize() {
        if (this.f25765l <= 0) {
            this.f25765l = C6831a.m29661b(getContext());
        }
        return this.f25765l;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof C6834d)) {
            return null;
        }
        return ((C6834d) getDrawable()).mo24387a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo24421h() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.f25761h = C6840g.m29699b(rectF);
        this.f25762i = C6840g.m29698a(rectF);
        this.f25764k = true;
        AbstractC6852b abstractC6852b = this.f25760g;
        if (abstractC6852b == null) {
            return;
        }
        abstractC6852b.mo24328b();
    }

    /* renamed from: i */
    public void mo24486i(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f25757d.postRotate(f, f2, f3);
            setImageMatrix(this.f25757d);
            AbstractC6852b abstractC6852b = this.f25760g;
            if (abstractC6852b == null) {
                return;
            }
            abstractC6852b.mo24327a(mo24476d(this.f25757d));
        }
    }

    /* renamed from: j */
    public void mo24422j(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f25757d.postScale(f, f, f2, f3);
            setImageMatrix(this.f25757d);
            AbstractC6852b abstractC6852b = this.f25760g;
            if (abstractC6852b == null) {
                return;
            }
            abstractC6852b.mo24330d(mo24477e(this.f25757d));
        }
    }

    /* renamed from: k */
    public void mo24487k(float f, float f2) {
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        this.f25757d.postTranslate(f, f2);
        setImageMatrix(this.f25757d);
    }

    /* renamed from: l */
    public void mo24488l(Uri uri, Uri uri2) {
        int maxBitmapSize = getMaxBitmapSize();
        C6831a.m29663d(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new C6851a());
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.f25763j && !this.f25764k)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.f25758e = (getWidth() - getPaddingRight()) - paddingLeft;
            this.f25759f = (getHeight() - getPaddingBottom()) - paddingTop;
            mo24421h();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new C6834d(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f25757d.set(matrix);
        m29744m();
    }

    public void setMaxBitmapSize(int i) {
        this.f25765l = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(AbstractC6852b abstractC6852b) {
        this.f25760g = abstractC6852b;
    }
}
