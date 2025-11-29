package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.C0416f;

/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: c */
    private C0396c f1831c = new C0396c();

    /* renamed from: d */
    private boolean f1832d = true;

    /* renamed from: e */
    private float f1833e = 0.0f;

    /* renamed from: f */
    private float f1834f = 0.0f;

    /* renamed from: g */
    private float f1835g = Float.NaN;

    /* renamed from: h */
    private Path f1836h;

    /* renamed from: i */
    ViewOutlineProvider f1837i;

    /* renamed from: j */
    RectF f1838j;

    /* renamed from: k */
    Drawable[] f1839k;

    /* renamed from: l */
    LayerDrawable f1840l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$a */
    /* loaded from: classes.dex */
    public class C0394a extends ViewOutlineProvider {
        C0394a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterView.this.getWidth();
            int height = ImageFilterView.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.f1834f) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$b */
    /* loaded from: classes.dex */
    public class C0395b extends ViewOutlineProvider {
        C0395b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f1835g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$c */
    /* loaded from: classes.dex */
    public static class C0396c {

        /* renamed from: a */
        float[] f1843a = new float[20];

        /* renamed from: b */
        ColorMatrix f1844b = new ColorMatrix();

        /* renamed from: c */
        ColorMatrix f1845c = new ColorMatrix();

        /* renamed from: d */
        float f1846d = 1.0f;

        /* renamed from: e */
        float f1847e = 1.0f;

        /* renamed from: f */
        float f1848f = 1.0f;

        /* renamed from: g */
        float f1849g = 1.0f;

        /* renamed from: a */
        private void m25990a(float f) {
            float[] fArr = this.f1843a;
            fArr[0] = f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* renamed from: b */
        private void m25989b(float f) {
            float f2 = 1.0f - f;
            float f3 = 0.2999f * f2;
            float f4 = 0.587f * f2;
            float f5 = f2 * 0.114f;
            float[] fArr = this.f1843a;
            fArr[0] = f3 + f;
            fArr[1] = f4;
            fArr[2] = f5;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f3;
            fArr[6] = f4 + f;
            fArr[7] = f5;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f3;
            fArr[11] = f4;
            fArr[12] = f5 + f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* renamed from: d */
        private void m25987d(float f) {
            float log;
            float f2;
            if (f <= 0.0f) {
                f = 0.01f;
            }
            float f3 = (5000.0f / f) / 100.0f;
            if (f3 > 66.0f) {
                double d = f3 - 60.0f;
                f2 = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                log = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
            } else {
                log = (((float) Math.log(f3)) * 99.4708f) - 161.11957f;
                f2 = 255.0f;
            }
            float log2 = f3 < 66.0f ? f3 > 19.0f ? (((float) Math.log(f3 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float min = Math.min(255.0f, Math.max(f2, 0.0f));
            float min2 = Math.min(255.0f, Math.max(log, 0.0f));
            float min3 = Math.min(255.0f, Math.max(log2, 0.0f));
            float min4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float min5 = Math.min(255.0f, Math.max((((float) Math.log(50.0f)) * 99.4708f) - 161.11957f, 0.0f));
            float min6 = min3 / Math.min(255.0f, Math.max((((float) Math.log(40.0f)) * 138.51773f) - 305.0448f, 0.0f));
            float[] fArr = this.f1843a;
            fArr[0] = min / min4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = min2 / min5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = min6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public void m25988c(ImageView imageView) {
            boolean z;
            this.f1844b.reset();
            float f = this.f1847e;
            boolean z2 = true;
            if (f != 1.0f) {
                m25989b(f);
                this.f1844b.set(this.f1843a);
                z = true;
            } else {
                z = false;
            }
            float f2 = this.f1848f;
            if (f2 != 1.0f) {
                this.f1845c.setScale(f2, f2, f2, 1.0f);
                this.f1844b.postConcat(this.f1845c);
                z = true;
            }
            float f3 = this.f1849g;
            if (f3 != 1.0f) {
                m25987d(f3);
                this.f1845c.set(this.f1843a);
                this.f1844b.postConcat(this.f1845c);
                z = true;
            }
            float f4 = this.f1846d;
            if (f4 != 1.0f) {
                m25990a(f4);
                this.f1845c.set(this.f1843a);
                this.f1844b.postConcat(this.f1845c);
            } else {
                z2 = z;
            }
            if (z2) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f1844b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        m25991e(context, null);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25991e(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m25991e(context, attributeSet);
    }

    /* renamed from: e */
    private void m25991e(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2540s3);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(C0416f.f2549t3);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2567v3) {
                    this.f1833e = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == C0416f.f2131A3) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0416f.f2603z3) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0416f.f2558u3) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0416f.f2585x3) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                    }
                } else if (index == C0416f.f2594y3) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                    }
                } else if (index == C0416f.f2576w3) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f1832d));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable == null) {
                return;
            }
            Drawable[] drawableArr = new Drawable[2];
            this.f1839k = drawableArr;
            drawableArr[0] = getDrawable();
            this.f1839k[1] = drawable;
            LayerDrawable layerDrawable = new LayerDrawable(this.f1839k);
            this.f1840l = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f1833e * 255.0f));
            super.setImageDrawable(this.f1840l);
        }
    }

    private void setOverlay(boolean z) {
        this.f1832d = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21 || this.f1834f == 0.0f || this.f1836h == null) {
            z = false;
        } else {
            z = true;
            canvas.save();
            canvas.clipPath(this.f1836h);
        }
        super.draw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    public float getBrightness() {
        return this.f1831c.f1846d;
    }

    public float getContrast() {
        return this.f1831c.f1848f;
    }

    public float getCrossfade() {
        return this.f1833e;
    }

    public float getRound() {
        return this.f1835g;
    }

    public float getRoundPercent() {
        return this.f1834f;
    }

    public float getSaturation() {
        return this.f1831c.f1847e;
    }

    public float getWarmth() {
        return this.f1831c.f1849g;
    }

    public void setBrightness(float f) {
        C0396c c0396c = this.f1831c;
        c0396c.f1846d = f;
        c0396c.m25988c(this);
    }

    public void setContrast(float f) {
        C0396c c0396c = this.f1831c;
        c0396c.f1848f = f;
        c0396c.m25988c(this);
    }

    public void setCrossfade(float f) {
        this.f1833e = f;
        if (this.f1839k != null) {
            if (!this.f1832d) {
                this.f1840l.getDrawable(0).setAlpha((int) ((1.0f - this.f1833e) * 255.0f));
            }
            this.f1840l.getDrawable(1).setAlpha((int) (this.f1833e * 255.0f));
            super.setImageDrawable(this.f1840l);
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f1835g = f;
            float f2 = this.f1834f;
            this.f1834f = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f1835g != f;
        this.f1835g = f;
        if (f != 0.0f) {
            if (this.f1836h == null) {
                this.f1836h = new Path();
            }
            if (this.f1838j == null) {
                this.f1838j = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f1837i == null) {
                    C0395b c0395b = new C0395b();
                    this.f1837i = c0395b;
                    setOutlineProvider(c0395b);
                }
                setClipToOutline(true);
            }
            this.f1838j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1836h.reset();
            Path path = this.f1836h;
            RectF rectF = this.f1838j;
            float f3 = this.f1835g;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (!z || Build.VERSION.SDK_INT < 21) {
            return;
        }
        invalidateOutline();
    }

    public void setRoundPercent(float f) {
        boolean z = this.f1834f != f;
        this.f1834f = f;
        if (f != 0.0f) {
            if (this.f1836h == null) {
                this.f1836h = new Path();
            }
            if (this.f1838j == null) {
                this.f1838j = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f1837i == null) {
                    C0394a c0394a = new C0394a();
                    this.f1837i = c0394a;
                    setOutlineProvider(c0394a);
                }
                setClipToOutline(true);
            }
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f1834f) / 2.0f;
            this.f1838j.set(0.0f, 0.0f, width, height);
            this.f1836h.reset();
            this.f1836h.addRoundRect(this.f1838j, min, min, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (!z || Build.VERSION.SDK_INT < 21) {
            return;
        }
        invalidateOutline();
    }

    public void setSaturation(float f) {
        C0396c c0396c = this.f1831c;
        c0396c.f1847e = f;
        c0396c.m25988c(this);
    }

    public void setWarmth(float f) {
        C0396c c0396c = this.f1831c;
        c0396c.f1849g = f;
        c0396c.m25988c(this);
    }
}
