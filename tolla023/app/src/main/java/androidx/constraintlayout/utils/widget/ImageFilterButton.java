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
import androidx.constraintlayout.widget.C0416f;

/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: g */
    private Path f1823g;

    /* renamed from: h */
    ViewOutlineProvider f1824h;

    /* renamed from: i */
    RectF f1825i;

    /* renamed from: j */
    Drawable[] f1826j;

    /* renamed from: k */
    LayerDrawable f1827k;

    /* renamed from: c */
    private ImageFilterView.C0396c f1819c = new ImageFilterView.C0396c();

    /* renamed from: d */
    private float f1820d = 0.0f;

    /* renamed from: e */
    private float f1821e = 0.0f;

    /* renamed from: f */
    private float f1822f = Float.NaN;

    /* renamed from: l */
    private boolean f1828l = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterButton$a */
    /* loaded from: classes.dex */
    public class C0392a extends ViewOutlineProvider {
        C0392a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterButton.this.getWidth();
            int height = ImageFilterButton.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.f1821e) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterButton$b */
    /* loaded from: classes.dex */
    public class C0393b extends ViewOutlineProvider {
        C0393b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f1822f);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        m25994c(context, null);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25994c(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m25994c(context, attributeSet);
    }

    /* renamed from: c */
    private void m25994c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2540s3);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(C0416f.f2549t3);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2567v3) {
                    this.f1820d = obtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f1828l));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable == null) {
                return;
            }
            Drawable[] drawableArr = new Drawable[2];
            this.f1826j = drawableArr;
            drawableArr[0] = getDrawable();
            this.f1826j[1] = drawable;
            LayerDrawable layerDrawable = new LayerDrawable(this.f1826j);
            this.f1827k = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f1820d * 255.0f));
            super.setImageDrawable(this.f1827k);
        }
    }

    private void setOverlay(boolean z) {
        this.f1828l = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21 || this.f1822f == 0.0f || this.f1823g == null) {
            z = false;
        } else {
            z = true;
            canvas.save();
            canvas.clipPath(this.f1823g);
        }
        super.draw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    public float getContrast() {
        return this.f1819c.f1848f;
    }

    public float getCrossfade() {
        return this.f1820d;
    }

    public float getRound() {
        return this.f1822f;
    }

    public float getRoundPercent() {
        return this.f1821e;
    }

    public float getSaturation() {
        return this.f1819c.f1847e;
    }

    public float getWarmth() {
        return this.f1819c.f1849g;
    }

    public void setBrightness(float f) {
        ImageFilterView.C0396c c0396c = this.f1819c;
        c0396c.f1846d = f;
        c0396c.m25988c(this);
    }

    public void setContrast(float f) {
        ImageFilterView.C0396c c0396c = this.f1819c;
        c0396c.f1848f = f;
        c0396c.m25988c(this);
    }

    public void setCrossfade(float f) {
        this.f1820d = f;
        if (this.f1826j != null) {
            if (!this.f1828l) {
                this.f1827k.getDrawable(0).setAlpha((int) ((1.0f - this.f1820d) * 255.0f));
            }
            this.f1827k.getDrawable(1).setAlpha((int) (this.f1820d * 255.0f));
            super.setImageDrawable(this.f1827k);
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f1822f = f;
            float f2 = this.f1821e;
            this.f1821e = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f1822f != f;
        this.f1822f = f;
        if (f != 0.0f) {
            if (this.f1823g == null) {
                this.f1823g = new Path();
            }
            if (this.f1825i == null) {
                this.f1825i = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f1824h == null) {
                    C0393b c0393b = new C0393b();
                    this.f1824h = c0393b;
                    setOutlineProvider(c0393b);
                }
                setClipToOutline(true);
            }
            this.f1825i.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1823g.reset();
            Path path = this.f1823g;
            RectF rectF = this.f1825i;
            float f3 = this.f1822f;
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
        boolean z = this.f1821e != f;
        this.f1821e = f;
        if (f != 0.0f) {
            if (this.f1823g == null) {
                this.f1823g = new Path();
            }
            if (this.f1825i == null) {
                this.f1825i = new RectF();
            }
            if (Build.VERSION.SDK_INT >= 21) {
                if (this.f1824h == null) {
                    C0392a c0392a = new C0392a();
                    this.f1824h = c0392a;
                    setOutlineProvider(c0392a);
                }
                setClipToOutline(true);
            }
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f1821e) / 2.0f;
            this.f1825i.set(0.0f, 0.0f, width, height);
            this.f1823g.reset();
            this.f1823g.addRoundRect(this.f1825i, min, min, Path.Direction.CW);
        } else if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(false);
        }
        if (!z || Build.VERSION.SDK_INT < 21) {
            return;
        }
        invalidateOutline();
    }

    public void setSaturation(float f) {
        ImageFilterView.C0396c c0396c = this.f1819c;
        c0396c.f1847e = f;
        c0396c.m25988c(this);
    }

    public void setWarmth(float f) {
        ImageFilterView.C0396c c0396c = this.f1819c;
        c0396c.f1849g = f;
        c0396c.m25988c(this);
    }
}
