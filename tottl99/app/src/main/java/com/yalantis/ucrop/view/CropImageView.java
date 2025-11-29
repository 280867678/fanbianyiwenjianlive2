package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yalantis.ucrop.C6816h;
import com.yalantis.ucrop.p388k.AbstractC6819a;
import com.yalantis.ucrop.p388k.AbstractC6821c;
import com.yalantis.ucrop.p389l.C6825b;
import com.yalantis.ucrop.p389l.C6827d;
import com.yalantis.ucrop.p390m.AsyncTaskC6828a;
import com.yalantis.ucrop.p391n.C6832b;
import com.yalantis.ucrop.p391n.C6840g;
import com.yalantis.ucrop.view.TransformImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CropImageView extends TransformImageView {

    /* renamed from: A */
    private long f25686A;

    /* renamed from: p */
    private final RectF f25687p;

    /* renamed from: q */
    private final Matrix f25688q;

    /* renamed from: r */
    private float f25689r;

    /* renamed from: s */
    private float f25690s;

    /* renamed from: t */
    private AbstractC6821c f25691t;

    /* renamed from: u */
    private Runnable f25692u;

    /* renamed from: v */
    private Runnable f25693v;

    /* renamed from: w */
    private float f25694w;

    /* renamed from: x */
    private float f25695x;

    /* renamed from: y */
    private int f25696y;

    /* renamed from: z */
    private int f25697z;

    /* renamed from: com.yalantis.ucrop.view.CropImageView$a */
    /* loaded from: classes2.dex */
    public static class RunnableC6845a implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f25698a;

        /* renamed from: b */
        private final long f25699b;

        /* renamed from: c */
        private final long f25700c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f25701d;

        /* renamed from: e */
        private final float f25702e;

        /* renamed from: f */
        private final float f25703f;

        /* renamed from: g */
        private final float f25704g;

        /* renamed from: h */
        private final float f25705h;

        /* renamed from: i */
        private final float f25706i;

        /* renamed from: j */
        private final boolean f25707j;

        public RunnableC6845a(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.f25698a = new WeakReference<>(cropImageView);
            this.f25699b = j;
            this.f25701d = f;
            this.f25702e = f2;
            this.f25703f = f3;
            this.f25704g = f4;
            this.f25705h = f5;
            this.f25706i = f6;
            this.f25707j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f25698a.get();
            if (cropImageView == null) {
                return;
            }
            float min = (float) Math.min(this.f25699b, System.currentTimeMillis() - this.f25700c);
            float m29669b = C6832b.m29669b(min, 0.0f, this.f25703f, (float) this.f25699b);
            float m29669b2 = C6832b.m29669b(min, 0.0f, this.f25704g, (float) this.f25699b);
            float m29668a = C6832b.m29668a(min, 0.0f, this.f25706i, (float) this.f25699b);
            if (min >= ((float) this.f25699b)) {
                return;
            }
            float[] fArr = cropImageView.f25755b;
            cropImageView.mo24487k(m29669b - (fArr[0] - this.f25701d), m29669b2 - (fArr[1] - this.f25702e));
            if (!this.f25707j) {
                cropImageView.mo24414B(this.f25705h + m29668a, cropImageView.f25687p.centerX(), cropImageView.f25687p.centerY());
            }
            if (cropImageView.mo24433t()) {
                return;
            }
            cropImageView.post(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.CropImageView$b */
    /* loaded from: classes2.dex */
    public static class RunnableC6846b implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f25708a;

        /* renamed from: b */
        private final long f25709b;

        /* renamed from: c */
        private final long f25710c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f25711d;

        /* renamed from: e */
        private final float f25712e;

        /* renamed from: f */
        private final float f25713f;

        /* renamed from: g */
        private final float f25714g;

        public RunnableC6846b(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.f25708a = new WeakReference<>(cropImageView);
            this.f25709b = j;
            this.f25711d = f;
            this.f25712e = f2;
            this.f25713f = f3;
            this.f25714g = f4;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f25708a.get();
            if (cropImageView == null) {
                return;
            }
            float min = (float) Math.min(this.f25709b, System.currentTimeMillis() - this.f25710c);
            float m29668a = C6832b.m29668a(min, 0.0f, this.f25712e, (float) this.f25709b);
            if (min >= ((float) this.f25709b)) {
                cropImageView.mo24437x();
                return;
            }
            cropImageView.mo24414B(this.f25711d + m29668a, this.f25713f, this.f25714g);
            cropImageView.post(this);
        }
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25687p = new RectF();
        this.f25688q = new Matrix();
        this.f25690s = 10.0f;
        this.f25693v = null;
        this.f25696y = 0;
        this.f25697z = 0;
        this.f25686A = 500L;
    }

    /* renamed from: o */
    private float[] m29708o() {
        this.f25688q.reset();
        this.f25688q.setRotate(-getCurrentAngle());
        float[] fArr = this.f25754a;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        float[] m29699b = C6840g.m29699b(this.f25687p);
        this.f25688q.mapPoints(copyOf);
        this.f25688q.mapPoints(m29699b);
        RectF m29701d = C6840g.m29701d(copyOf);
        RectF m29701d2 = C6840g.m29701d(m29699b);
        float f = m29701d.left - m29701d2.left;
        float f2 = m29701d.top - m29701d2.top;
        float f3 = m29701d.right - m29701d2.right;
        float f4 = m29701d.bottom - m29701d2.bottom;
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
        this.f25688q.reset();
        this.f25688q.setRotate(getCurrentAngle());
        this.f25688q.mapPoints(fArr2);
        return fArr2;
    }

    /* renamed from: p */
    private void m29709p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        m29710q(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* renamed from: q */
    private void m29710q(float f, float f2) {
        float min = Math.min(Math.min(this.f25687p.width() / f, this.f25687p.width() / f2), Math.min(this.f25687p.height() / f2, this.f25687p.height() / f));
        this.f25695x = min;
        this.f25694w = min * this.f25690s;
    }

    /* renamed from: y */
    private void m29711y(float f, float f2) {
        float width = this.f25687p.width();
        float height = this.f25687p.height();
        float max = Math.max(this.f25687p.width() / f, this.f25687p.height() / f2);
        RectF rectF = this.f25687p;
        float f3 = ((height - (f2 * max)) / 2.0f) + rectF.top;
        this.f25757d.reset();
        this.f25757d.postScale(max, max);
        this.f25757d.postTranslate(((width - (f * max)) / 2.0f) + rectF.left, f3);
        setImageMatrix(this.f25757d);
    }

    /* renamed from: A */
    public void mo24413A(float f) {
        mo24414B(f, this.f25687p.centerX(), this.f25687p.centerY());
    }

    /* renamed from: B */
    public void mo24414B(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            mo24422j(f / getCurrentScale(), f2, f3);
        }
    }

    /* renamed from: C */
    public void mo24415C(float f) {
        mo24416D(f, this.f25687p.centerX(), this.f25687p.centerY());
    }

    /* renamed from: D */
    public void mo24416D(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            mo24422j(f / getCurrentScale(), f2, f3);
        }
    }

    public AbstractC6821c getCropBoundsChangeListener() {
        return this.f25691t;
    }

    public float getMaxScale() {
        return this.f25694w;
    }

    public float getMinScale() {
        return this.f25695x;
    }

    public float getTargetAspectRatio() {
        return this.f25689r;
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: h */
    public void mo24421h() {
        int i;
        int i2;
        int i3;
        super.mo24421h();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.f25689r == 0.0f) {
            this.f25689r = intrinsicWidth / intrinsicHeight;
        }
        int i4 = this.f25758e;
        float f = this.f25689r;
        int i5 = (int) (i4 / f);
        int i6 = this.f25759f;
        if (i5 > i6) {
            this.f25687p.set((i4 - ((int) (i6 * f))) / 2, 0.0f, i2 + i3, i6);
        } else {
            this.f25687p.set(0.0f, (i6 - i5) / 2, i4, i5 + i);
        }
        m29710q(intrinsicWidth, intrinsicHeight);
        m29711y(intrinsicWidth, intrinsicHeight);
        AbstractC6821c abstractC6821c = this.f25691t;
        if (abstractC6821c != null) {
            abstractC6821c.mo24355a(this.f25689r);
        }
        TransformImageView.AbstractC6852b abstractC6852b = this.f25760g;
        if (abstractC6852b == null) {
            return;
        }
        abstractC6852b.mo24330d(getCurrentScale());
        this.f25760g.mo24327a(getCurrentAngle());
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: j */
    public void mo24422j(float f, float f2, float f3) {
        if ((f <= 1.0f || getCurrentScale() * f > getMaxScale()) && (f >= 1.0f || getCurrentScale() * f < getMinScale())) {
            return;
        }
        super.mo24422j(f, f2, f3);
    }

    /* renamed from: r */
    public void mo24423r() {
        removeCallbacks(this.f25692u);
        removeCallbacks(this.f25693v);
    }

    /* renamed from: s */
    public void mo24424s(Bitmap.CompressFormat compressFormat, int i, AbstractC6819a abstractC6819a) {
        mo24423r();
        setImageToWrapCropBounds(false);
        new AsyncTaskC6828a(getContext(), getViewBitmap(), new C6827d(this.f25687p, C6840g.m29701d(this.f25754a), getCurrentScale(), getCurrentAngle()), new C6825b(this.f25696y, this.f25697z, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo()), abstractC6819a).execute(new Void[0]);
    }

    public void setCropBoundsChangeListener(AbstractC6821c abstractC6821c) {
        this.f25691t = abstractC6821c;
    }

    public void setCropRect(RectF rectF) {
        this.f25689r = rectF.width() / rectF.height();
        this.f25687p.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        m29709p();
        mo24437x();
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float max;
        float f2;
        if (!this.f25764k || mo24433t()) {
            return;
        }
        float[] fArr = this.f25755b;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float currentScale = getCurrentScale();
        float centerX = this.f25687p.centerX() - f3;
        float centerY = this.f25687p.centerY() - f4;
        this.f25688q.reset();
        this.f25688q.setTranslate(centerX, centerY);
        float[] fArr2 = this.f25754a;
        float[] copyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.f25688q.mapPoints(copyOf);
        boolean mo24434u = mo24434u(copyOf);
        if (mo24434u) {
            float[] m29708o = m29708o();
            f2 = -(m29708o[1] + m29708o[3]);
            f = -(m29708o[0] + m29708o[2]);
            max = 0.0f;
        } else {
            RectF rectF = new RectF(this.f25687p);
            this.f25688q.reset();
            this.f25688q.setRotate(getCurrentAngle());
            this.f25688q.mapRect(rectF);
            float[] m29700c = C6840g.m29700c(this.f25754a);
            f = centerX;
            max = (Math.max(rectF.width() / m29700c[0], rectF.height() / m29700c[1]) * currentScale) - currentScale;
            f2 = centerY;
        }
        if (z) {
            RunnableC6845a runnableC6845a = new RunnableC6845a(this, this.f25686A, f3, f4, f, f2, currentScale, max, mo24434u);
            this.f25692u = runnableC6845a;
            post(runnableC6845a);
            return;
        }
        mo24487k(f, f2);
        if (mo24434u) {
            return;
        }
        mo24414B(currentScale + max, this.f25687p.centerX(), this.f25687p.centerY());
    }

    /* renamed from: setImageToWrapCropBoundsAnimDuration */
    public void m32905xef3e7748(long j) {
        if (j > 0) {
            this.f25686A = j;
            return;
        }
        throw new IllegalArgumentException("Animation duration cannot be negative value.");
    }

    public void setMaxResultImageSizeX(int i) {
        this.f25696y = i;
    }

    public void setMaxResultImageSizeY(int i) {
        this.f25697z = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.f25690s = f;
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.f25689r = f;
            return;
        }
        if (f == 0.0f) {
            f = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        }
        this.f25689r = f;
        AbstractC6821c abstractC6821c = this.f25691t;
        if (abstractC6821c == null) {
            return;
        }
        abstractC6821c.mo24355a(this.f25689r);
    }

    /* renamed from: t */
    protected boolean mo24433t() {
        return mo24434u(this.f25754a);
    }

    /* renamed from: u */
    protected boolean mo24434u(float[] fArr) {
        this.f25688q.reset();
        this.f25688q.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        this.f25688q.mapPoints(copyOf);
        float[] m29699b = C6840g.m29699b(this.f25687p);
        this.f25688q.mapPoints(m29699b);
        return C6840g.m29701d(copyOf).contains(C6840g.m29701d(m29699b));
    }

    /* renamed from: v */
    public void mo24435v(float f) {
        mo24486i(f, this.f25687p.centerX(), this.f25687p.centerY());
    }

    /* renamed from: w */
    public void mo24436w(TypedArray typedArray) {
        float abs = Math.abs(typedArray.getFloat(C6816h.f25582P, 0.0f));
        float abs2 = Math.abs(typedArray.getFloat(C6816h.f25583Q, 0.0f));
        if (abs == 0.0f || abs2 == 0.0f) {
            this.f25689r = 0.0f;
        } else {
            this.f25689r = abs / abs2;
        }
    }

    /* renamed from: x */
    public void mo24437x() {
        setImageToWrapCropBounds(true);
    }

    /* renamed from: z */
    public void mo24438z(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        RunnableC6846b runnableC6846b = new RunnableC6846b(this, j, currentScale, f - currentScale, f2, f3);
        this.f25693v = runnableC6846b;
        post(runnableC6846b);
    }
}
