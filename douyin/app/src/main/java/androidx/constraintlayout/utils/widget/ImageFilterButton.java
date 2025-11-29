package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.R;

/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {
    private Path u0;
    ViewOutlineProvider v0;
    RectF w0;
    Drawable[] x0;
    LayerDrawable y0;
    private ImageFilterView.c q0 = new ImageFilterView.c();
    private float r0 = 0.0f;
    private float s0 = 0.0f;
    private float t0 = Float.NaN;
    private boolean z0 = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterButton.this.getWidth();
            int height = ImageFilterButton.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.s0) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.t0);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        a(context, null);
    }

    private void setOverlay(boolean z) {
        this.z0 = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21 || this.t0 == 0.0f || this.u0 == null) {
            z = false;
        } else {
            z = true;
            canvas.save();
            canvas.clipPath(this.u0);
        }
        super.draw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    public float getContrast() {
        return this.q0.f;
    }

    public float getCrossfade() {
        return this.r0;
    }

    public float getRound() {
        return this.t0;
    }

    public float getRoundPercent() {
        return this.s0;
    }

    public float getSaturation() {
        return this.q0.e;
    }

    public float getWarmth() {
        return this.q0.g;
    }

    public void setBrightness(float f) {
        ImageFilterView.c cVar = this.q0;
        cVar.f558d = f;
        cVar.a(this);
    }

    public void setContrast(float f) {
        ImageFilterView.c cVar = this.q0;
        cVar.f = f;
        cVar.a(this);
    }

    public void setCrossfade(float f) {
        this.r0 = f;
        if (this.x0 != null) {
            if (!this.z0) {
                this.y0.getDrawable(0).setAlpha((int) ((1.0f - this.r0) * 255.0f));
            }
            this.y0.getDrawable(1).setAlpha((int) (this.r0 * 255.0f));
            super.setImageDrawable(this.y0);
        }
    }

    @RequiresApi(21)
    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.t0 = f;
            float f2 = this.s0;
            this.s0 = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.t0 != f;
        this.t0 = f;
        if (this.t0 != 0.0f) {
            if (this.u0 == null) {
                this.u0 = new Path();
            }
            if (this.w0 == null) {
                this.w0 = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.v0 == null) {
                    this.v0 = new b();
                    setOutlineProvider(this.v0);
                }
                setClipToOutline(true);
            }
            this.w0.set(0.0f, 0.0f, getWidth(), getHeight());
            this.u0.reset();
            Path path = this.u0;
            RectF rectF = this.w0;
            float f3 = this.t0;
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
        boolean z = this.s0 != f;
        this.s0 = f;
        if (this.s0 != 0.0f) {
            if (this.u0 == null) {
                this.u0 = new Path();
            }
            if (this.w0 == null) {
                this.w0 = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.v0 == null) {
                    this.v0 = new a();
                    setOutlineProvider(this.v0);
                }
                setClipToOutline(true);
            }
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.s0) / 2.0f;
            this.w0.set(0.0f, 0.0f, width, height);
            this.u0.reset();
            this.u0.addRoundRect(this.w0, min, min, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        ImageFilterView.c cVar = this.q0;
        cVar.e = f;
        cVar.a(this);
    }

    public void setWarmth(float f) {
        ImageFilterView.c cVar = this.q0;
        cVar.g = f;
        cVar.a(this);
    }

    private void a(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.ImageFilterView_altSrc);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ImageFilterView_crossfade) {
                    this.r0 = obtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.z0));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                this.x0 = new Drawable[2];
                this.x0[0] = getDrawable();
                Drawable[] drawableArr = this.x0;
                drawableArr[1] = drawable;
                this.y0 = new LayerDrawable(drawableArr);
                this.y0.getDrawable(1).setAlpha((int) (this.r0 * 255.0f));
                super.setImageDrawable(this.y0);
            }
        }
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet);
    }
}
