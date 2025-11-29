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
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.C0220R;

/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: g */
    public Path f2589g;

    /* renamed from: h */
    public ViewOutlineProvider f2590h;

    /* renamed from: i */
    public RectF f2591i;

    /* renamed from: j */
    public Drawable[] f2592j;

    /* renamed from: k */
    public LayerDrawable f2593k;

    /* renamed from: c */
    public ImageFilterView.ImageMatrix f2585c = new ImageFilterView.ImageMatrix();

    /* renamed from: d */
    public float f2586d = 0.0f;

    /* renamed from: e */
    public float f2587e = 0.0f;

    /* renamed from: f */
    public float f2588f = Float.NaN;

    /* renamed from: l */
    public boolean f2594l = true;

    public ImageFilterButton(Context context) {
        super(context);
        m40568a(context, null);
    }

    private void setOverlay(boolean z) {
        this.f2594l = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21 || this.f2588f == 0.0f || this.f2589g == null) {
            z = false;
        } else {
            z = true;
            canvas.save();
            canvas.clipPath(this.f2589g);
        }
        super.draw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    public float getContrast() {
        return this.f2585c.f2610f;
    }

    public float getCrossfade() {
        return this.f2586d;
    }

    public float getRound() {
        return this.f2588f;
    }

    public float getRoundPercent() {
        return this.f2587e;
    }

    public float getSaturation() {
        return this.f2585c.f2609e;
    }

    public float getWarmth() {
        return this.f2585c.f2611g;
    }

    public void setBrightness(float f) {
        ImageFilterView.ImageMatrix imageMatrix = this.f2585c;
        imageMatrix.f2608d = f;
        imageMatrix.m40561a(this);
    }

    public void setContrast(float f) {
        ImageFilterView.ImageMatrix imageMatrix = this.f2585c;
        imageMatrix.f2610f = f;
        imageMatrix.m40561a(this);
    }

    public void setCrossfade(float f) {
        this.f2586d = f;
        if (this.f2592j != null) {
            if (!this.f2594l) {
                this.f2593k.getDrawable(0).setAlpha((int) ((1.0f - this.f2586d) * 255.0f));
            }
            this.f2593k.getDrawable(1).setAlpha((int) (this.f2586d * 255.0f));
            super.setImageDrawable(this.f2593k);
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f2588f = f;
            float f2 = this.f2587e;
            this.f2587e = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f2588f != f;
        this.f2588f = f;
        if (this.f2588f != 0.0f) {
            if (this.f2589g == null) {
                this.f2589g = new Path();
            }
            if (this.f2591i == null) {
                this.f2591i = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f2590h == null) {
                    this.f2590h = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.2
                        @Override // android.view.ViewOutlineProvider
                        public void getOutline(View view, Outline outline) {
                            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f2588f);
                        }
                    };
                    setOutlineProvider(this.f2590h);
                }
                setClipToOutline(true);
            }
            this.f2591i.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f2589g.reset();
            Path path = this.f2589g;
            RectF rectF = this.f2591i;
            float f3 = this.f2588f;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f2587e != f;
        this.f2587e = f;
        if (this.f2587e != 0.0f) {
            if (this.f2589g == null) {
                this.f2589g = new Path();
            }
            if (this.f2591i == null) {
                this.f2591i = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f2590h == null) {
                    this.f2590h = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.1
                        @Override // android.view.ViewOutlineProvider
                        public void getOutline(View view, Outline outline) {
                            int width = ImageFilterButton.this.getWidth();
                            int height = ImageFilterButton.this.getHeight();
                            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.f2587e) / 2.0f);
                        }
                    };
                    setOutlineProvider(this.f2590h);
                }
                setClipToOutline(true);
            }
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f2587e) / 2.0f;
            this.f2591i.set(0.0f, 0.0f, width, height);
            this.f2589g.reset();
            this.f2589g.addRoundRect(this.f2591i, min, min, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        ImageFilterView.ImageMatrix imageMatrix = this.f2585c;
        imageMatrix.f2609e = f;
        imageMatrix.m40561a(this);
    }

    public void setWarmth(float f) {
        ImageFilterView.ImageMatrix imageMatrix = this.f2585c;
        imageMatrix.f2611g = f;
        imageMatrix.m40561a(this);
    }

    /* renamed from: a */
    public final void m40568a(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(C0220R.styleable.ImageFilterView_altSrc);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.ImageFilterView_crossfade) {
                    this.f2586d = obtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f2594l));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                this.f2592j = new Drawable[2];
                this.f2592j[0] = getDrawable();
                Drawable[] drawableArr = this.f2592j;
                drawableArr[1] = drawable;
                this.f2593k = new LayerDrawable(drawableArr);
                this.f2593k.getDrawable(1).setAlpha((int) (this.f2586d * 255.0f));
                super.setImageDrawable(this.f2593k);
            }
        }
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40568a(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40568a(context, attributeSet);
    }
}
