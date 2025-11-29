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
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import tencent.p020a0.C0820f;

/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: c */
    public C0101c f641c = new C0101c();

    /* renamed from: d */
    public boolean f642d = true;

    /* renamed from: e */
    public float f643e = 0.0f;

    /* renamed from: f */
    public float f644f = 0.0f;

    /* renamed from: g */
    public float f645g = Float.NaN;

    /* renamed from: h */
    public Path f646h;

    /* renamed from: i */
    public ViewOutlineProvider f647i;

    /* renamed from: j */
    public RectF f648j;

    /* renamed from: k */
    public Drawable[] f649k;

    /* renamed from: l */
    public LayerDrawable f650l;

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$a */
    /* loaded from: classes.dex */
    public class C0099a extends ViewOutlineProvider {
        public C0099a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterView.this.getWidth();
            int height = ImageFilterView.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.f644f) / 2.0f);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$b */
    /* loaded from: classes.dex */
    public class C0100b extends ViewOutlineProvider {
        public C0100b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f645g);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$c */
    /* loaded from: classes.dex */
    public static class C0101c {

        /* renamed from: a */
        public float[] f651a = new float[20];

        /* renamed from: b */
        public ColorMatrix f652b = new ColorMatrix();

        /* renamed from: c */
        public ColorMatrix f653c = new ColorMatrix();

        /* renamed from: d */
        public float f654d = 1.0f;

        /* renamed from: e */
        public float f655e = 1.0f;

        /* renamed from: f */
        public float f656f = 1.0f;

        /* renamed from: g */
        public float f657g = 1.0f;

        /* renamed from: a */
        public void m12394a(ImageView imageView) {
            boolean z;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            this.f652b.reset();
            float f6 = this.f655e;
            boolean z2 = true;
            if (f6 != 1.0f) {
                float f7 = 1.0f - f6;
                float f8 = 0.2999f * f7;
                float f9 = 0.587f * f7;
                float f10 = f7 * 0.114f;
                float[] fArr = this.f651a;
                fArr[0] = f8 + f6;
                fArr[1] = f9;
                fArr[2] = f10;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = f8;
                fArr[6] = f9 + f6;
                fArr[7] = f10;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[10] = f8;
                fArr[11] = f9;
                fArr[12] = f10 + f6;
                fArr[13] = 0.0f;
                fArr[14] = 0.0f;
                fArr[15] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                f = 1.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                this.f652b.set(fArr);
                z = true;
            } else {
                f = 1.0f;
                z = false;
            }
            float f11 = this.f656f;
            if (f11 != f) {
                this.f653c.setScale(f11, f11, f11, f);
                this.f652b.postConcat(this.f653c);
                z = true;
            }
            float f12 = this.f657g;
            if (f12 != f) {
                if (f12 <= 0.0f) {
                    f12 = 0.01f;
                }
                float f13 = (5000.0f / f12) / 100.0f;
                if (f13 > 66.0f) {
                    double d = f13 - 60.0f;
                    f3 = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                    f4 = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
                } else {
                    f4 = (((float) Math.log(f13)) * 99.4708f) - 161.11957f;
                    f3 = 255.0f;
                }
                if (f13 < 66.0f) {
                    f5 = f13 > 19.0f ? (((float) Math.log(f13 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
                } else {
                    f5 = 255.0f;
                }
                float min = Math.min(255.0f, Math.max(f3, 0.0f));
                float min2 = Math.min(255.0f, Math.max(f4, 0.0f));
                float min3 = Math.min(255.0f, Math.max(f5, 0.0f));
                float min4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
                float min5 = min2 / Math.min(255.0f, Math.max((((float) Math.log(50.0f)) * 99.4708f) - 161.11957f, 0.0f));
                float[] fArr2 = this.f651a;
                fArr2[0] = min / min4;
                fArr2[1] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[3] = 0.0f;
                fArr2[4] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[6] = min5;
                fArr2[7] = 0.0f;
                fArr2[8] = 0.0f;
                fArr2[9] = 0.0f;
                fArr2[10] = 0.0f;
                fArr2[11] = 0.0f;
                fArr2[12] = min3 / Math.min(255.0f, Math.max((((float) Math.log(40.0f)) * 138.51773f) - 305.0448f, 0.0f));
                fArr2[13] = 0.0f;
                fArr2[14] = 0.0f;
                fArr2[15] = 0.0f;
                fArr2[16] = 0.0f;
                fArr2[17] = 0.0f;
                f2 = 1.0f;
                fArr2[18] = 1.0f;
                fArr2[19] = 0.0f;
                this.f653c.set(fArr2);
                this.f652b.postConcat(this.f653c);
                z = true;
            } else {
                f2 = 1.0f;
            }
            float f14 = this.f654d;
            if (f14 != f2) {
                float[] fArr3 = this.f651a;
                fArr3[0] = f14;
                fArr3[1] = 0.0f;
                fArr3[2] = 0.0f;
                fArr3[3] = 0.0f;
                fArr3[4] = 0.0f;
                fArr3[5] = 0.0f;
                fArr3[6] = f14;
                fArr3[7] = 0.0f;
                fArr3[8] = 0.0f;
                fArr3[9] = 0.0f;
                fArr3[10] = 0.0f;
                fArr3[11] = 0.0f;
                fArr3[12] = f14;
                fArr3[13] = 0.0f;
                fArr3[14] = 0.0f;
                fArr3[15] = 0.0f;
                fArr3[16] = 0.0f;
                fArr3[17] = 0.0f;
                fArr3[18] = 1.0f;
                fArr3[19] = 0.0f;
                this.f653c.set(fArr3);
                this.f652b.postConcat(this.f653c);
            } else {
                z2 = z;
            }
            if (z2) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f652b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        m12395c(null);
    }

    private void setOverlay(boolean z) {
        this.f642d = z;
    }

    /* renamed from: c */
    public final void m12395c(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5260f);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 3) {
                    this.f643e = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 8) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 7) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 2) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 5) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 6) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 4) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f642d));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f649k = drawableArr;
                drawableArr[0] = getDrawable();
                this.f649k[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f649k);
                this.f650l = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f643e * 255.0f));
                super.setImageDrawable(this.f650l);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (0 != 0) {
            canvas.restore();
        }
    }

    public float getBrightness() {
        return this.f641c.f654d;
    }

    public float getContrast() {
        return this.f641c.f656f;
    }

    public float getCrossfade() {
        return this.f643e;
    }

    public float getRound() {
        return this.f645g;
    }

    public float getRoundPercent() {
        return this.f644f;
    }

    public float getSaturation() {
        return this.f641c.f655e;
    }

    public float getWarmth() {
        return this.f641c.f657g;
    }

    public void setBrightness(float f) {
        C0101c cVar = this.f641c;
        cVar.f654d = f;
        cVar.m12394a(this);
    }

    public void setContrast(float f) {
        C0101c cVar = this.f641c;
        cVar.f656f = f;
        cVar.m12394a(this);
    }

    public void setCrossfade(float f) {
        this.f643e = f;
        if (this.f649k != null) {
            if (!this.f642d) {
                this.f650l.getDrawable(0).setAlpha((int) ((1.0f - this.f643e) * 255.0f));
            }
            this.f650l.getDrawable(1).setAlpha((int) (this.f643e * 255.0f));
            super.setImageDrawable(this.f650l);
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f645g = f;
            float f2 = this.f644f;
            this.f644f = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f645g != f;
        this.f645g = f;
        if (f != 0.0f) {
            if (this.f646h == null) {
                this.f646h = new Path();
            }
            if (this.f648j == null) {
                this.f648j = new RectF();
            }
            if (this.f647i == null) {
                C0100b bVar = new C0100b();
                this.f647i = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f648j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f646h.reset();
            Path path = this.f646h;
            RectF rectF = this.f648j;
            float f3 = this.f645g;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f644f != f;
        this.f644f = f;
        if (f != 0.0f) {
            if (this.f646h == null) {
                this.f646h = new Path();
            }
            if (this.f648j == null) {
                this.f648j = new RectF();
            }
            if (this.f647i == null) {
                C0099a aVar = new C0099a();
                this.f647i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f644f) / 2.0f;
            this.f648j.set(0.0f, 0.0f, width, height);
            this.f646h.reset();
            this.f646h.addRoundRect(this.f648j, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        C0101c cVar = this.f641c;
        cVar.f655e = f;
        cVar.m12394a(this);
    }

    public void setWarmth(float f) {
        C0101c cVar = this.f641c;
        cVar.f657g = f;
        cVar.m12394a(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12395c(attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12395c(attributeSet);
    }
}
