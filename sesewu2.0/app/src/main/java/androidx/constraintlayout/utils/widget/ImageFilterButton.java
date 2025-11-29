package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import tencent.p020a0.C0820f;

/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: g */
    public Path f635g;

    /* renamed from: h */
    public ViewOutlineProvider f636h;

    /* renamed from: i */
    public RectF f637i;

    /* renamed from: j */
    public Drawable[] f638j;

    /* renamed from: k */
    public LayerDrawable f639k;

    /* renamed from: c */
    public ImageFilterView.C0101c f631c = new ImageFilterView.C0101c();

    /* renamed from: d */
    public float f632d = 0.0f;

    /* renamed from: e */
    public float f633e = 0.0f;

    /* renamed from: f */
    public float f634f = Float.NaN;

    /* renamed from: l */
    public boolean f640l = true;

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterButton$a */
    /* loaded from: classes.dex */
    public class C0097a extends ViewOutlineProvider {
        public C0097a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterButton.this.getWidth();
            int height = ImageFilterButton.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.f633e) / 2.0f);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterButton$b */
    /* loaded from: classes.dex */
    public class C0098b extends ViewOutlineProvider {
        public C0098b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f634f);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        m12396a(null);
    }

    private void setOverlay(boolean z) {
        this.f640l = z;
    }

    /* renamed from: a */
    public final void m12396a(AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5260f);
            int indexCount = obtainStyledAttributes.getIndexCount();
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 3) {
                    this.f632d = obtainStyledAttributes.getFloat(index, 0.0f);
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
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f640l));
                }
            }
            obtainStyledAttributes.recycle();
            if (drawable != null) {
                Drawable[] drawableArr = new Drawable[2];
                this.f638j = drawableArr;
                drawableArr[0] = getDrawable();
                this.f638j[1] = drawable;
                LayerDrawable layerDrawable = new LayerDrawable(this.f638j);
                this.f639k = layerDrawable;
                layerDrawable.getDrawable(1).setAlpha((int) (this.f632d * 255.0f));
                super.setImageDrawable(this.f639k);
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

    public float getContrast() {
        return this.f631c.f656f;
    }

    public float getCrossfade() {
        return this.f632d;
    }

    public float getRound() {
        return this.f634f;
    }

    public float getRoundPercent() {
        return this.f633e;
    }

    public float getSaturation() {
        return this.f631c.f655e;
    }

    public float getWarmth() {
        return this.f631c.f657g;
    }

    public void setBrightness(float f) {
        ImageFilterView.C0101c cVar = this.f631c;
        cVar.f654d = f;
        cVar.m12394a(this);
    }

    public void setContrast(float f) {
        ImageFilterView.C0101c cVar = this.f631c;
        cVar.f656f = f;
        cVar.m12394a(this);
    }

    public void setCrossfade(float f) {
        this.f632d = f;
        if (this.f638j != null) {
            if (!this.f640l) {
                this.f639k.getDrawable(0).setAlpha((int) ((1.0f - this.f632d) * 255.0f));
            }
            this.f639k.getDrawable(1).setAlpha((int) (this.f632d * 255.0f));
            super.setImageDrawable(this.f639k);
        }
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f634f = f;
            float f2 = this.f633e;
            this.f633e = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f634f != f;
        this.f634f = f;
        if (f != 0.0f) {
            if (this.f635g == null) {
                this.f635g = new Path();
            }
            if (this.f637i == null) {
                this.f637i = new RectF();
            }
            if (this.f636h == null) {
                C0098b bVar = new C0098b();
                this.f636h = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f637i.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f635g.reset();
            Path path = this.f635g;
            RectF rectF = this.f637i;
            float f3 = this.f634f;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f633e != f;
        this.f633e = f;
        if (f != 0.0f) {
            if (this.f635g == null) {
                this.f635g = new Path();
            }
            if (this.f637i == null) {
                this.f637i = new RectF();
            }
            if (this.f636h == null) {
                C0097a aVar = new C0097a();
                this.f636h = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f633e) / 2.0f;
            this.f637i.set(0.0f, 0.0f, width, height);
            this.f635g.reset();
            this.f635g.addRoundRect(this.f637i, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        ImageFilterView.C0101c cVar = this.f631c;
        cVar.f655e = f;
        cVar.m12394a(this);
    }

    public void setWarmth(float f) {
        ImageFilterView.C0101c cVar = this.f631c;
        cVar.f657g = f;
        cVar.m12394a(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12396a(attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12396a(attributeSet);
    }
}
