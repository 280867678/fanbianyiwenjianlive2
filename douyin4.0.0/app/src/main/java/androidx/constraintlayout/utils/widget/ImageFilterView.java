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
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.C0416R;

/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: a */
    ViewOutlineProvider f3394a;

    /* renamed from: b */
    RectF f3395b;

    /* renamed from: c */
    Drawable[] f3396c;

    /* renamed from: d */
    LayerDrawable f3397d;

    /* renamed from: e */
    private C0411a f3398e = new C0411a();

    /* renamed from: f */
    private boolean f3399f = true;

    /* renamed from: g */
    private float f3400g = 0.0f;

    /* renamed from: h */
    private float f3401h = 0.0f;

    /* renamed from: i */
    private float f3402i = Float.NaN;

    /* renamed from: j */
    private Path f3403j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$a */
    /* loaded from: classes.dex */
    public static class C0411a {

        /* renamed from: a */
        float[] f3406a = new float[20];

        /* renamed from: b */
        ColorMatrix f3407b = new ColorMatrix();

        /* renamed from: c */
        ColorMatrix f3408c = new ColorMatrix();

        /* renamed from: d */
        float f3409d = 1.0f;

        /* renamed from: e */
        float f3410e = 1.0f;

        /* renamed from: f */
        float f3411f = 1.0f;

        /* renamed from: g */
        float f3412g = 1.0f;

        /* renamed from: a */
        private void m40736a(float f) {
            float f2 = 1.0f - f;
            float f3 = 0.2999f * f2;
            float f4 = 0.587f * f2;
            float f5 = f2 * 0.114f;
            float[] fArr = this.f3406a;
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

        /* renamed from: b */
        private void m40734b(float f) {
            float f2;
            float f3;
            float f4;
            if (f <= 0.0f) {
                f = 0.01f;
            }
            float f5 = (5000.0f / f) / 100.0f;
            if (f5 > 66.0f) {
                double d = f5 - 60.0f;
                f3 = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                f2 = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
            } else {
                f2 = (((float) Math.log(f5)) * 99.4708f) - 161.11957f;
                f3 = 255.0f;
            }
            if (f5 < 66.0f) {
                f4 = f5 > 19.0f ? (((float) Math.log(f5 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                f4 = 255.0f;
            }
            float min = Math.min(255.0f, Math.max(f3, 0.0f));
            float min2 = Math.min(255.0f, Math.max(f2, 0.0f));
            float min3 = Math.min(255.0f, Math.max(f4, 0.0f));
            float min4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float min5 = Math.min(255.0f, Math.max((((float) Math.log(50.0f)) * 99.4708f) - 161.11957f, 0.0f));
            float min6 = min3 / Math.min(255.0f, Math.max((((float) Math.log(40.0f)) * 138.51773f) - 305.0448f, 0.0f));
            float[] fArr = this.f3406a;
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

        /* renamed from: c */
        private void m40733c(float f) {
            float[] fArr = this.f3406a;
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

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m40735a(ImageView imageView) {
            boolean z;
            this.f3407b.reset();
            float f = this.f3410e;
            if (f != 1.0f) {
                m40736a(f);
                this.f3407b.set(this.f3406a);
                z = true;
            } else {
                z = false;
            }
            float f2 = this.f3411f;
            if (f2 != 1.0f) {
                this.f3408c.setScale(f2, f2, f2, 1.0f);
                this.f3407b.postConcat(this.f3408c);
                z = true;
            }
            float f3 = this.f3412g;
            if (f3 != 1.0f) {
                m40734b(f3);
                this.f3408c.set(this.f3406a);
                this.f3407b.postConcat(this.f3408c);
                z = true;
            }
            float f4 = this.f3409d;
            if (f4 != 1.0f) {
                m40733c(f4);
                this.f3408c.set(this.f3406a);
                this.f3407b.postConcat(this.f3408c);
                z = true;
            }
            if (z) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f3407b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        m40739a(context, null);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40739a(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40739a(context, attributeSet);
    }

    /* renamed from: a */
    private void m40739a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(C0416R.styleable.ImageFilterView_altSrc);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.ImageFilterView_crossfade) {
                    this.f3400g = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == C0416R.styleable.ImageFilterView_warmth) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0416R.styleable.ImageFilterView_saturation) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0416R.styleable.ImageFilterView_contrast) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0416R.styleable.ImageFilterView_round) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                    }
                } else if (index == C0416R.styleable.ImageFilterView_roundPercent) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                    }
                } else if (index == C0416R.styleable.ImageFilterView_overlay) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f3399f));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                this.f3396c = new Drawable[2];
                this.f3396c[0] = getDrawable();
                Drawable[] drawableArr = this.f3396c;
                drawableArr[1] = drawable;
                this.f3397d = new LayerDrawable(drawableArr);
                this.f3397d.getDrawable(1).setAlpha((int) (this.f3400g * 255.0f));
                super.setImageDrawable(this.f3397d);
            }
        }
    }

    private void setOverlay(boolean z) {
        this.f3399f = z;
    }

    public void setSaturation(float f) {
        C0411a aVar = this.f3398e;
        aVar.f3410e = f;
        aVar.m40735a(this);
    }

    public float getSaturation() {
        return this.f3398e.f3410e;
    }

    public void setContrast(float f) {
        C0411a aVar = this.f3398e;
        aVar.f3411f = f;
        aVar.m40735a(this);
    }

    public float getContrast() {
        return this.f3398e.f3411f;
    }

    public void setWarmth(float f) {
        C0411a aVar = this.f3398e;
        aVar.f3412g = f;
        aVar.m40735a(this);
    }

    public float getWarmth() {
        return this.f3398e.f3412g;
    }

    public void setCrossfade(float f) {
        this.f3400g = f;
        if (this.f3396c != null) {
            if (!this.f3399f) {
                this.f3397d.getDrawable(0).setAlpha((int) ((1.0f - this.f3400g) * 255.0f));
            }
            this.f3397d.getDrawable(1).setAlpha((int) (this.f3400g * 255.0f));
            super.setImageDrawable(this.f3397d);
        }
    }

    public float getCrossfade() {
        return this.f3400g;
    }

    public void setBrightness(float f) {
        C0411a aVar = this.f3398e;
        aVar.f3409d = f;
        aVar.m40735a(this);
    }

    public float getBrightness() {
        return this.f3398e.f3409d;
    }

    @RequiresApi(21)
    public void setRoundPercent(float f) {
        boolean z = this.f3401h != f;
        this.f3401h = f;
        if (this.f3401h != 0.0f) {
            if (this.f3403j == null) {
                this.f3403j = new Path();
            }
            if (this.f3395b == null) {
                this.f3395b = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f3394a == null) {
                    this.f3394a = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.1
                        @Override // android.view.ViewOutlineProvider
                        public void getOutline(View view, Outline outline) {
                            int width = ImageFilterView.this.getWidth();
                            int height = ImageFilterView.this.getHeight();
                            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.f3401h) / 2.0f);
                        }
                    };
                    setOutlineProvider(this.f3394a);
                }
                setClipToOutline(true);
            }
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f3401h) / 2.0f;
            this.f3395b.set(0.0f, 0.0f, width, height);
            this.f3403j.reset();
            this.f3403j.addRoundRect(this.f3395b, min, min, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @RequiresApi(21)
    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f3402i = f;
            float f2 = this.f3401h;
            this.f3401h = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f3402i != f;
        this.f3402i = f;
        if (this.f3402i != 0.0f) {
            if (this.f3403j == null) {
                this.f3403j = new Path();
            }
            if (this.f3395b == null) {
                this.f3395b = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f3394a == null) {
                    this.f3394a = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.2
                        @Override // android.view.ViewOutlineProvider
                        public void getOutline(View view, Outline outline) {
                            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f3402i);
                        }
                    };
                    setOutlineProvider(this.f3394a);
                }
                setClipToOutline(true);
            }
            this.f3395b.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f3403j.reset();
            Path path = this.f3403j;
            RectF rectF = this.f3395b;
            float f3 = this.f3402i;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public float getRoundPercent() {
        return this.f3401h;
    }

    public float getRound() {
        return this.f3402i;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21 || this.f3401h == 0.0f || this.f3403j == null) {
            z = false;
        } else {
            z = true;
            canvas.save();
            canvas.clipPath(this.f3403j);
        }
        super.draw(canvas);
        if (z) {
            canvas.restore();
        }
    }
}
