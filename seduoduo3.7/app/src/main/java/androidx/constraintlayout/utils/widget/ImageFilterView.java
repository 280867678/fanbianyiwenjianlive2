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
import androidx.constraintlayout.widget.C0220R;

/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: c */
    public ImageMatrix f2595c = new ImageMatrix();

    /* renamed from: d */
    public boolean f2596d = true;

    /* renamed from: e */
    public float f2597e = 0.0f;

    /* renamed from: f */
    public float f2598f = 0.0f;

    /* renamed from: g */
    public float f2599g = Float.NaN;

    /* renamed from: h */
    public Path f2600h;

    /* renamed from: i */
    public ViewOutlineProvider f2601i;

    /* renamed from: j */
    public RectF f2602j;

    /* renamed from: k */
    public Drawable[] f2603k;

    /* renamed from: l */
    public LayerDrawable f2604l;

    public ImageFilterView(Context context) {
        super(context);
        m40565a(context, null);
    }

    private void setOverlay(boolean z) {
        this.f2596d = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21 || this.f2598f == 0.0f || this.f2600h == null) {
            z = false;
        } else {
            z = true;
            canvas.save();
            canvas.clipPath(this.f2600h);
        }
        super.draw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    public float getBrightness() {
        return this.f2595c.f2608d;
    }

    public float getContrast() {
        return this.f2595c.f2610f;
    }

    public float getCrossfade() {
        return this.f2597e;
    }

    public float getRound() {
        return this.f2599g;
    }

    public float getRoundPercent() {
        return this.f2598f;
    }

    public float getSaturation() {
        return this.f2595c.f2609e;
    }

    public float getWarmth() {
        return this.f2595c.f2611g;
    }

    public void setBrightness(float f) {
        ImageMatrix imageMatrix = this.f2595c;
        imageMatrix.f2608d = f;
        imageMatrix.m40561a(this);
    }

    public void setContrast(float f) {
        ImageMatrix imageMatrix = this.f2595c;
        imageMatrix.f2610f = f;
        imageMatrix.m40561a(this);
    }

    public void setCrossfade(float f) {
        this.f2597e = f;
        if (this.f2603k != null) {
            if (!this.f2596d) {
                this.f2604l.getDrawable(0).setAlpha((int) ((1.0f - this.f2597e) * 255.0f));
            }
            this.f2604l.getDrawable(1).setAlpha((int) (this.f2597e * 255.0f));
            super.setImageDrawable(this.f2604l);
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f2599g = f;
            float f2 = this.f2598f;
            this.f2598f = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f2599g != f;
        this.f2599g = f;
        if (this.f2599g != 0.0f) {
            if (this.f2600h == null) {
                this.f2600h = new Path();
            }
            if (this.f2602j == null) {
                this.f2602j = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f2601i == null) {
                    this.f2601i = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.2
                        @Override // android.view.ViewOutlineProvider
                        public void getOutline(View view, Outline outline) {
                            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f2599g);
                        }
                    };
                    setOutlineProvider(this.f2601i);
                }
                setClipToOutline(true);
            }
            this.f2602j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f2600h.reset();
            Path path = this.f2600h;
            RectF rectF = this.f2602j;
            float f3 = this.f2599g;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f2598f != f;
        this.f2598f = f;
        if (this.f2598f != 0.0f) {
            if (this.f2600h == null) {
                this.f2600h = new Path();
            }
            if (this.f2602j == null) {
                this.f2602j = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f2601i == null) {
                    this.f2601i = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.1
                        @Override // android.view.ViewOutlineProvider
                        public void getOutline(View view, Outline outline) {
                            int width = ImageFilterView.this.getWidth();
                            int height = ImageFilterView.this.getHeight();
                            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.f2598f) / 2.0f);
                        }
                    };
                    setOutlineProvider(this.f2601i);
                }
                setClipToOutline(true);
            }
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f2598f) / 2.0f;
            this.f2602j.set(0.0f, 0.0f, width, height);
            this.f2600h.reset();
            this.f2600h.addRoundRect(this.f2602j, min, min, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        ImageMatrix imageMatrix = this.f2595c;
        imageMatrix.f2609e = f;
        imageMatrix.m40561a(this);
    }

    public void setWarmth(float f) {
        ImageMatrix imageMatrix = this.f2595c;
        imageMatrix.f2611g = f;
        imageMatrix.m40561a(this);
    }

    /* renamed from: a */
    public final void m40565a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(C0220R.styleable.ImageFilterView_altSrc);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.ImageFilterView_crossfade) {
                    this.f2597e = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == C0220R.styleable.ImageFilterView_warmth) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0220R.styleable.ImageFilterView_saturation) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0220R.styleable.ImageFilterView_contrast) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0220R.styleable.ImageFilterView_round) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == C0220R.styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0220R.styleable.ImageFilterView_overlay) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f2596d));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                this.f2603k = new Drawable[2];
                this.f2603k[0] = getDrawable();
                Drawable[] drawableArr = this.f2603k;
                drawableArr[1] = drawable;
                this.f2604l = new LayerDrawable(drawableArr);
                this.f2604l.getDrawable(1).setAlpha((int) (this.f2597e * 255.0f));
                super.setImageDrawable(this.f2604l);
            }
        }
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40565a(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40565a(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ImageMatrix {

        /* renamed from: a */
        public float[] f2605a = new float[20];

        /* renamed from: b */
        public ColorMatrix f2606b = new ColorMatrix();

        /* renamed from: c */
        public ColorMatrix f2607c = new ColorMatrix();

        /* renamed from: d */
        public float f2608d = 1.0f;

        /* renamed from: e */
        public float f2609e = 1.0f;

        /* renamed from: f */
        public float f2610f = 1.0f;

        /* renamed from: g */
        public float f2611g = 1.0f;

        /* renamed from: a */
        public final void m40562a(float f) {
            float[] fArr = this.f2605a;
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
        public final void m40560b(float f) {
            float f2 = 1.0f - f;
            float f3 = 0.2999f * f2;
            float f4 = 0.587f * f2;
            float f5 = f2 * 0.114f;
            float[] fArr = this.f2605a;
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

        /* renamed from: c */
        public final void m40559c(float f) {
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
            float[] fArr = this.f2605a;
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

        /* renamed from: a */
        public void m40561a(ImageView imageView) {
            boolean z;
            this.f2606b.reset();
            float f = this.f2609e;
            if (f != 1.0f) {
                m40560b(f);
                this.f2606b.set(this.f2605a);
                z = true;
            } else {
                z = false;
            }
            float f2 = this.f2610f;
            if (f2 != 1.0f) {
                this.f2607c.setScale(f2, f2, f2, 1.0f);
                this.f2606b.postConcat(this.f2607c);
                z = true;
            }
            float f3 = this.f2611g;
            if (f3 != 1.0f) {
                m40559c(f3);
                this.f2607c.set(this.f2605a);
                this.f2606b.postConcat(this.f2607c);
                z = true;
            }
            float f4 = this.f2608d;
            if (f4 != 1.0f) {
                m40562a(f4);
                this.f2607c.set(this.f2605a);
                this.f2606b.postConcat(this.f2607c);
                z = true;
            }
            if (z) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f2606b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }
}
