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
import androidx.constraintlayout.widget.R;

/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {
    private c q0 = new c();
    private boolean r0 = true;
    private float s0 = 0.0f;
    private float t0 = 0.0f;
    private float u0 = Float.NaN;
    private Path v0;
    ViewOutlineProvider w0;
    RectF x0;
    Drawable[] y0;
    LayerDrawable z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterView.this.getWidth();
            int height = ImageFilterView.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.t0) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.u0);
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        a(context, null);
    }

    private void setOverlay(boolean z) {
        this.r0 = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21 || this.t0 == 0.0f || this.v0 == null) {
            z = false;
        } else {
            z = true;
            canvas.save();
            canvas.clipPath(this.v0);
        }
        super.draw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    public float getBrightness() {
        return this.q0.f558d;
    }

    public float getContrast() {
        return this.q0.f;
    }

    public float getCrossfade() {
        return this.s0;
    }

    public float getRound() {
        return this.u0;
    }

    public float getRoundPercent() {
        return this.t0;
    }

    public float getSaturation() {
        return this.q0.e;
    }

    public float getWarmth() {
        return this.q0.g;
    }

    public void setBrightness(float f) {
        c cVar = this.q0;
        cVar.f558d = f;
        cVar.a(this);
    }

    public void setContrast(float f) {
        c cVar = this.q0;
        cVar.f = f;
        cVar.a(this);
    }

    public void setCrossfade(float f) {
        this.s0 = f;
        if (this.y0 != null) {
            if (!this.r0) {
                this.z0.getDrawable(0).setAlpha((int) ((1.0f - this.s0) * 255.0f));
            }
            this.z0.getDrawable(1).setAlpha((int) (this.s0 * 255.0f));
            super.setImageDrawable(this.z0);
        }
    }

    @RequiresApi(21)
    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.u0 = f;
            float f2 = this.t0;
            this.t0 = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.u0 != f;
        this.u0 = f;
        if (this.u0 != 0.0f) {
            if (this.v0 == null) {
                this.v0 = new Path();
            }
            if (this.x0 == null) {
                this.x0 = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.w0 == null) {
                    this.w0 = new b();
                    setOutlineProvider(this.w0);
                }
                setClipToOutline(true);
            }
            this.x0.set(0.0f, 0.0f, getWidth(), getHeight());
            this.v0.reset();
            Path path = this.v0;
            RectF rectF = this.x0;
            float f3 = this.u0;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    @RequiresApi(21)
    public void setRoundPercent(float f) {
        boolean z = this.t0 != f;
        this.t0 = f;
        if (this.t0 != 0.0f) {
            if (this.v0 == null) {
                this.v0 = new Path();
            }
            if (this.x0 == null) {
                this.x0 = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.w0 == null) {
                    this.w0 = new a();
                    setOutlineProvider(this.w0);
                }
                setClipToOutline(true);
            }
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.t0) / 2.0f;
            this.x0.set(0.0f, 0.0f, width, height);
            this.v0.reset();
            this.v0.addRoundRect(this.x0, min, min, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        c cVar = this.q0;
        cVar.e = f;
        cVar.a(this);
    }

    public void setWarmth(float f) {
        c cVar = this.q0;
        cVar.g = f;
        cVar.a(this);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.ImageFilterView_altSrc);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ImageFilterView_crossfade) {
                    this.s0 = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == R.styleable.ImageFilterView_warmth) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.ImageFilterView_saturation) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.ImageFilterView_contrast) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.ImageFilterView_round) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                    }
                } else if (index == R.styleable.ImageFilterView_roundPercent) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                    }
                } else if (index == R.styleable.ImageFilterView_overlay) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.r0));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                this.y0 = new Drawable[2];
                this.y0[0] = getDrawable();
                Drawable[] drawableArr = this.y0;
                drawableArr[1] = drawable;
                this.z0 = new LayerDrawable(drawableArr);
                this.z0.getDrawable(1).setAlpha((int) (this.s0 * 255.0f));
                super.setImageDrawable(this.z0);
            }
        }
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        float[] f555a = new float[20];

        /* renamed from: b  reason: collision with root package name */
        ColorMatrix f556b = new ColorMatrix();

        /* renamed from: c  reason: collision with root package name */
        ColorMatrix f557c = new ColorMatrix();

        /* renamed from: d  reason: collision with root package name */
        float f558d = 1.0f;
        float e = 1.0f;
        float f = 1.0f;
        float g = 1.0f;

        private void a(float f) {
            float[] fArr = this.f555a;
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

        private void b(float f) {
            float f2 = 1.0f - f;
            float f3 = 0.2999f * f2;
            float f4 = 0.587f * f2;
            float f5 = f2 * 0.114f;
            float[] fArr = this.f555a;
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

        private void c(float f) {
            float f2;
            float f3;
            float f4;
            if (f <= 0.0f) {
                f = 0.01f;
            }
            float f5 = (5000.0f / f) / 100.0f;
            if (f5 > 66.0f) {
                double d2 = f5 - 60.0f;
                f3 = ((float) Math.pow(d2, -0.13320475816726685d)) * 329.69873f;
                f2 = ((float) Math.pow(d2, 0.07551484555006027d)) * 288.12216f;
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
            float[] fArr = this.f555a;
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
        public void a(ImageView imageView) {
            boolean z;
            this.f556b.reset();
            float f = this.e;
            if (f != 1.0f) {
                b(f);
                this.f556b.set(this.f555a);
                z = true;
            } else {
                z = false;
            }
            float f2 = this.f;
            if (f2 != 1.0f) {
                this.f557c.setScale(f2, f2, f2, 1.0f);
                this.f556b.postConcat(this.f557c);
                z = true;
            }
            float f3 = this.g;
            if (f3 != 1.0f) {
                c(f3);
                this.f557c.set(this.f555a);
                this.f556b.postConcat(this.f557c);
                z = true;
            }
            float f4 = this.f558d;
            if (f4 != 1.0f) {
                a(f4);
                this.f557c.set(this.f555a);
                this.f556b.postConcat(this.f557c);
                z = true;
            }
            if (z) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f556b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }
}
