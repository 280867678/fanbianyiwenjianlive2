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
import androidx.constraintlayout.widget.C0416R;

/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: a */
    ViewOutlineProvider f3382a;

    /* renamed from: b */
    RectF f3383b;

    /* renamed from: c */
    Drawable[] f3384c;

    /* renamed from: d */
    LayerDrawable f3385d;

    /* renamed from: i */
    private Path f3390i;

    /* renamed from: e */
    private ImageFilterView.C0411a f3386e = new ImageFilterView.C0411a();

    /* renamed from: f */
    private float f3387f = 0.0f;

    /* renamed from: g */
    private float f3388g = 0.0f;

    /* renamed from: h */
    private float f3389h = Float.NaN;

    /* renamed from: j */
    private boolean f3391j = true;

    public ImageFilterButton(Context context) {
        super(context);
        m40742a(context, null);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40742a(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40742a(context, attributeSet);
    }

    /* renamed from: a */
    private void m40742a(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(C0416R.styleable.ImageFilterView_altSrc);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.ImageFilterView_crossfade) {
                    this.f3387f = obtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f3391j));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                this.f3384c = new Drawable[2];
                this.f3384c[0] = getDrawable();
                Drawable[] drawableArr = this.f3384c;
                drawableArr[1] = drawable;
                this.f3385d = new LayerDrawable(drawableArr);
                this.f3385d.getDrawable(1).setAlpha((int) (this.f3387f * 255.0f));
                super.setImageDrawable(this.f3385d);
            }
        }
    }

    private void setOverlay(boolean z) {
        this.f3391j = z;
    }

    public void setSaturation(float f) {
        ImageFilterView.C0411a aVar = this.f3386e;
        aVar.f3410e = f;
        aVar.m40735a(this);
    }

    public float getSaturation() {
        return this.f3386e.f3410e;
    }

    public void setContrast(float f) {
        ImageFilterView.C0411a aVar = this.f3386e;
        aVar.f3411f = f;
        aVar.m40735a(this);
    }

    public float getContrast() {
        return this.f3386e.f3411f;
    }

    public void setWarmth(float f) {
        ImageFilterView.C0411a aVar = this.f3386e;
        aVar.f3412g = f;
        aVar.m40735a(this);
    }

    public float getWarmth() {
        return this.f3386e.f3412g;
    }

    public void setCrossfade(float f) {
        this.f3387f = f;
        if (this.f3384c != null) {
            if (!this.f3391j) {
                this.f3385d.getDrawable(0).setAlpha((int) ((1.0f - this.f3387f) * 255.0f));
            }
            this.f3385d.getDrawable(1).setAlpha((int) (this.f3387f * 255.0f));
            super.setImageDrawable(this.f3385d);
        }
    }

    public float getCrossfade() {
        return this.f3387f;
    }

    public void setBrightness(float f) {
        ImageFilterView.C0411a aVar = this.f3386e;
        aVar.f3409d = f;
        aVar.m40735a(this);
    }

    @RequiresApi(21)
    public void setRoundPercent(float f) {
        boolean z = this.f3388g != f;
        this.f3388g = f;
        if (this.f3388g != 0.0f) {
            if (this.f3390i == null) {
                this.f3390i = new Path();
            }
            if (this.f3383b == null) {
                this.f3383b = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f3382a == null) {
                    this.f3382a = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.1
                        @Override // android.view.ViewOutlineProvider
                        public void getOutline(View view, Outline outline) {
                            int width = ImageFilterButton.this.getWidth();
                            int height = ImageFilterButton.this.getHeight();
                            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.f3388g) / 2.0f);
                        }
                    };
                    setOutlineProvider(this.f3382a);
                }
                setClipToOutline(true);
            }
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f3388g) / 2.0f;
            this.f3383b.set(0.0f, 0.0f, width, height);
            this.f3390i.reset();
            this.f3390i.addRoundRect(this.f3383b, min, min, Path.Direction.CW);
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
            this.f3389h = f;
            float f2 = this.f3388g;
            this.f3388g = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f3389h != f;
        this.f3389h = f;
        if (this.f3389h != 0.0f) {
            if (this.f3390i == null) {
                this.f3390i = new Path();
            }
            if (this.f3383b == null) {
                this.f3383b = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f3382a == null) {
                    this.f3382a = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.2
                        @Override // android.view.ViewOutlineProvider
                        public void getOutline(View view, Outline outline) {
                            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f3389h);
                        }
                    };
                    setOutlineProvider(this.f3382a);
                }
                setClipToOutline(true);
            }
            this.f3383b.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f3390i.reset();
            Path path = this.f3390i;
            RectF rectF = this.f3383b;
            float f3 = this.f3389h;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (z && Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public float getRoundPercent() {
        return this.f3388g;
    }

    public float getRound() {
        return this.f3389h;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21 || this.f3389h == 0.0f || this.f3390i == null) {
            z = false;
        } else {
            z = true;
            canvas.save();
            canvas.clipPath(this.f3390i);
        }
        super.draw(canvas);
        if (z) {
            canvas.restore();
        }
    }
}
