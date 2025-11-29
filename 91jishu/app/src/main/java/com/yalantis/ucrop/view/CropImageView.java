package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.yalantis.ucrop.C6843h;
import com.yalantis.ucrop.p387k.AbstractC6846a;
import com.yalantis.ucrop.p387k.AbstractC6848c;
import com.yalantis.ucrop.p388l.C6852b;
import com.yalantis.ucrop.p388l.C6854d;
import com.yalantis.ucrop.p389m.AsyncTaskC6855a;
import com.yalantis.ucrop.p390n.C6859b;
import com.yalantis.ucrop.p390n.C6867g;
import com.yalantis.ucrop.view.TransformImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CropImageView extends TransformImageView {

    /* renamed from: A */
    private long f28535A;

    /* renamed from: p */
    private final RectF f28536p;

    /* renamed from: q */
    private final Matrix f28537q;

    /* renamed from: r */
    private float f28538r;

    /* renamed from: s */
    private float f28539s;

    /* renamed from: t */
    private AbstractC6848c f28540t;

    /* renamed from: u */
    private Runnable f28541u;

    /* renamed from: v */
    private Runnable f28542v;

    /* renamed from: w */
    private float f28543w;

    /* renamed from: x */
    private float f28544x;

    /* renamed from: y */
    private int f28545y;

    /* renamed from: z */
    private int f28546z;

    /* renamed from: com.yalantis.ucrop.view.CropImageView$a */
    /* loaded from: classes2.dex */
    public static class RunnableC6872a implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f28547a;

        /* renamed from: b */
        private final long f28548b;

        /* renamed from: c */
        private final long f28549c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f28550d;

        /* renamed from: e */
        private final float f28551e;

        /* renamed from: f */
        private final float f28552f;

        /* renamed from: g */
        private final float f28553g;

        /* renamed from: h */
        private final float f28554h;

        /* renamed from: i */
        private final float f28555i;

        /* renamed from: j */
        private final boolean f28556j;

        public RunnableC6872a(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.f28547a = new WeakReference<>(cropImageView);
            this.f28548b = j;
            this.f28550d = f;
            this.f28551e = f2;
            this.f28552f = f3;
            this.f28553g = f4;
            this.f28554h = f5;
            this.f28555i = f6;
            this.f28556j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f28547a.get();
            if (cropImageView == null) {
                return;
            }
            float min = (float) Math.min(this.f28548b, System.currentTimeMillis() - this.f28549c);
            float m2674b = C6859b.m2674b(min, 0.0f, this.f28552f, (float) this.f28548b);
            float m2674b2 = C6859b.m2674b(min, 0.0f, this.f28553g, (float) this.f28548b);
            float m2675a = C6859b.m2675a(min, 0.0f, this.f28555i, (float) this.f28548b);
            if (min >= ((float) this.f28548b)) {
                return;
            }
            float[] fArr = cropImageView.f28604b;
            cropImageView.m2597k(m2674b - (fArr[0] - this.f28550d), m2674b2 - (fArr[1] - this.f28551e));
            if (!this.f28556j) {
                cropImageView.m2638B(this.f28554h + m2675a, cropImageView.f28536p.centerX(), cropImageView.f28536p.centerY());
            }
            if (cropImageView.m2628t()) {
                return;
            }
            cropImageView.post(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.view.CropImageView$b */
    /* loaded from: classes2.dex */
    public static class RunnableC6873b implements Runnable {

        /* renamed from: a */
        private final WeakReference<CropImageView> f28557a;

        /* renamed from: b */
        private final long f28558b;

        /* renamed from: c */
        private final long f28559c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f28560d;

        /* renamed from: e */
        private final float f28561e;

        /* renamed from: f */
        private final float f28562f;

        /* renamed from: g */
        private final float f28563g;

        public RunnableC6873b(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.f28557a = new WeakReference<>(cropImageView);
            this.f28558b = j;
            this.f28560d = f;
            this.f28561e = f2;
            this.f28562f = f3;
            this.f28563g = f4;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.f28557a.get();
            if (cropImageView == null) {
                return;
            }
            float min = (float) Math.min(this.f28558b, System.currentTimeMillis() - this.f28559c);
            float m2675a = C6859b.m2675a(min, 0.0f, this.f28561e, (float) this.f28558b);
            if (min >= ((float) this.f28558b)) {
                cropImageView.m2624x();
                return;
            }
            cropImageView.m2638B(this.f28560d + m2675a, this.f28562f, this.f28563g);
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
        this.f28536p = new RectF();
        this.f28537q = new Matrix();
        this.f28539s = 10.0f;
        this.f28542v = null;
        this.f28545y = 0;
        this.f28546z = 0;
        this.f28535A = 500L;
    }

    /* renamed from: o */
    private float[] m2634o() {
        this.f28537q.reset();
        this.f28537q.setRotate(-getCurrentAngle());
        float[] fArr = this.f28603a;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        float[] m2646b = C6867g.m2646b(this.f28536p);
        this.f28537q.mapPoints(copyOf);
        this.f28537q.mapPoints(m2646b);
        RectF m2644d = C6867g.m2644d(copyOf);
        RectF m2644d2 = C6867g.m2644d(m2646b);
        float f = m2644d.left - m2644d2.left;
        float f2 = m2644d.top - m2644d2.top;
        float f3 = m2644d.right - m2644d2.right;
        float f4 = m2644d.bottom - m2644d2.bottom;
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
        this.f28537q.reset();
        this.f28537q.setRotate(getCurrentAngle());
        this.f28537q.mapPoints(fArr2);
        return fArr2;
    }

    /* renamed from: p */
    private void m2633p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        m2632q(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* renamed from: q */
    private void m2632q(float f, float f2) {
        float min = Math.min(Math.min(this.f28536p.width() / f, this.f28536p.width() / f2), Math.min(this.f28536p.height() / f2, this.f28536p.height() / f));
        this.f28544x = min;
        this.f28543w = min * this.f28539s;
    }

    /* renamed from: y */
    private void m2623y(float f, float f2) {
        float width = this.f28536p.width();
        float height = this.f28536p.height();
        float max = Math.max(this.f28536p.width() / f, this.f28536p.height() / f2);
        RectF rectF = this.f28536p;
        float f3 = ((height - (f2 * max)) / 2.0f) + rectF.top;
        this.f28606d.reset();
        this.f28606d.postScale(max, max);
        this.f28606d.postTranslate(((width - (f * max)) / 2.0f) + rectF.left, f3);
        setImageMatrix(this.f28606d);
    }

    /* renamed from: A */
    public void m2639A(float f) {
        m2638B(f, this.f28536p.centerX(), this.f28536p.centerY());
    }

    /* renamed from: B */
    public void m2638B(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            mo2598j(f / getCurrentScale(), f2, f3);
        }
    }

    /* renamed from: C */
    public void m2637C(float f) {
        m2636D(f, this.f28536p.centerX(), this.f28536p.centerY());
    }

    /* renamed from: D */
    public void m2636D(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            mo2598j(f / getCurrentScale(), f2, f3);
        }
    }

    public AbstractC6848c getCropBoundsChangeListener() {
        return this.f28540t;
    }

    public float getMaxScale() {
        return this.f28543w;
    }

    public float getMinScale() {
        return this.f28544x;
    }

    public float getTargetAspectRatio() {
        return this.f28538r;
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: h */
    public void mo2600h() {
        int i;
        int i2;
        int i3;
        super.mo2600h();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.f28538r == 0.0f) {
            this.f28538r = intrinsicWidth / intrinsicHeight;
        }
        int i4 = this.f28607e;
        float f = this.f28538r;
        int i5 = (int) (i4 / f);
        int i6 = this.f28608f;
        if (i5 > i6) {
            this.f28536p.set((i4 - ((int) (i6 * f))) / 2, 0.0f, i2 + i3, i6);
        } else {
            this.f28536p.set(0.0f, (i6 - i5) / 2, i4, i5 + i);
        }
        m2632q(intrinsicWidth, intrinsicHeight);
        m2623y(intrinsicWidth, intrinsicHeight);
        AbstractC6848c abstractC6848c = this.f28540t;
        if (abstractC6848c != null) {
            abstractC6848c.mo2585a(this.f28538r);
        }
        TransformImageView.AbstractC6879b abstractC6879b = this.f28609g;
        if (abstractC6879b == null) {
            return;
        }
        abstractC6879b.mo2589d(getCurrentScale());
        this.f28609g.mo2592a(getCurrentAngle());
    }

    @Override // com.yalantis.ucrop.view.TransformImageView
    /* renamed from: j */
    public void mo2598j(float f, float f2, float f3) {
        if ((f <= 1.0f || getCurrentScale() * f > getMaxScale()) && (f >= 1.0f || getCurrentScale() * f < getMinScale())) {
            return;
        }
        super.mo2598j(f, f2, f3);
    }

    /* renamed from: r */
    public void m2631r() {
        removeCallbacks(this.f28541u);
        removeCallbacks(this.f28542v);
    }

    /* renamed from: s */
    public void m2630s(Bitmap.CompressFormat compressFormat, int i, AbstractC6846a abstractC6846a) {
        m2631r();
        setImageToWrapCropBounds(false);
        new AsyncTaskC6855a(getContext(), getViewBitmap(), new C6854d(this.f28536p, C6867g.m2644d(this.f28603a), getCurrentScale(), getCurrentAngle()), new C6852b(this.f28545y, this.f28546z, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo()), abstractC6846a).execute(new Void[0]);
    }

    public void setCropBoundsChangeListener(AbstractC6848c abstractC6848c) {
        this.f28540t = abstractC6848c;
    }

    public void setCropRect(RectF rectF) {
        this.f28538r = rectF.width() / rectF.height();
        this.f28536p.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        m2633p();
        m2624x();
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float max;
        float f2;
        if (!this.f28613k || m2628t()) {
            return;
        }
        float[] fArr = this.f28604b;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float currentScale = getCurrentScale();
        float centerX = this.f28536p.centerX() - f3;
        float centerY = this.f28536p.centerY() - f4;
        this.f28537q.reset();
        this.f28537q.setTranslate(centerX, centerY);
        float[] fArr2 = this.f28603a;
        float[] copyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.f28537q.mapPoints(copyOf);
        boolean m2627u = m2627u(copyOf);
        if (m2627u) {
            float[] m2634o = m2634o();
            f2 = -(m2634o[1] + m2634o[3]);
            f = -(m2634o[0] + m2634o[2]);
            max = 0.0f;
        } else {
            RectF rectF = new RectF(this.f28536p);
            this.f28537q.reset();
            this.f28537q.setRotate(getCurrentAngle());
            this.f28537q.mapRect(rectF);
            float[] m2645c = C6867g.m2645c(this.f28603a);
            f = centerX;
            max = (Math.max(rectF.width() / m2645c[0], rectF.height() / m2645c[1]) * currentScale) - currentScale;
            f2 = centerY;
        }
        if (z) {
            RunnableC6872a runnableC6872a = new RunnableC6872a(this, this.f28535A, f3, f4, f, f2, currentScale, max, m2627u);
            this.f28541u = runnableC6872a;
            post(runnableC6872a);
            return;
        }
        m2597k(f, f2);
        if (m2627u) {
            return;
        }
        m2638B(currentScale + max, this.f28536p.centerX(), this.f28536p.centerY());
    }

    /* renamed from: setImageToWrapCropBoundsAnimDuration */
    public void m2629xef3e7748(long j) {
        if (j > 0) {
            this.f28535A = j;
            return;
        }
        throw new IllegalArgumentException("Animation duration cannot be negative value.");
    }

    public void setMaxResultImageSizeX(int i) {
        this.f28545y = i;
    }

    public void setMaxResultImageSizeY(int i) {
        this.f28546z = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.f28539s = f;
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.f28538r = f;
            return;
        }
        if (f == 0.0f) {
            f = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        }
        this.f28538r = f;
        AbstractC6848c abstractC6848c = this.f28540t;
        if (abstractC6848c == null) {
            return;
        }
        abstractC6848c.mo2585a(this.f28538r);
    }

    /* renamed from: t */
    protected boolean m2628t() {
        return m2627u(this.f28603a);
    }

    /* renamed from: u */
    protected boolean m2627u(float[] fArr) {
        this.f28537q.reset();
        this.f28537q.setRotate(-getCurrentAngle());
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        this.f28537q.mapPoints(copyOf);
        float[] m2646b = C6867g.m2646b(this.f28536p);
        this.f28537q.mapPoints(m2646b);
        return C6867g.m2644d(copyOf).contains(C6867g.m2644d(m2646b));
    }

    /* renamed from: v */
    public void m2626v(float f) {
        m2599i(f, this.f28536p.centerX(), this.f28536p.centerY());
    }

    /* renamed from: w */
    public void m2625w(TypedArray typedArray) {
        float abs = Math.abs(typedArray.getFloat(C6843h.f28431P, 0.0f));
        float abs2 = Math.abs(typedArray.getFloat(C6843h.f28432Q, 0.0f));
        if (abs == 0.0f || abs2 == 0.0f) {
            this.f28538r = 0.0f;
        } else {
            this.f28538r = abs / abs2;
        }
    }

    /* renamed from: x */
    public void m2624x() {
        setImageToWrapCropBounds(true);
    }

    /* renamed from: z */
    public void m2622z(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        RunnableC6873b runnableC6873b = new RunnableC6873b(this, j, currentScale, f - currentScale, f2, f3);
        this.f28542v = runnableC6873b;
        post(runnableC6873b);
    }
}
