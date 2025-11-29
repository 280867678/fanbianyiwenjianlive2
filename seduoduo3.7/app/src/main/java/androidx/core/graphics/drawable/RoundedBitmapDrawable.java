package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public abstract class RoundedBitmapDrawable extends Drawable {

    /* renamed from: a */
    public final Bitmap f3311a;

    /* renamed from: b */
    public int f3312b;

    /* renamed from: c */
    public final Paint f3313c;

    /* renamed from: d */
    public final BitmapShader f3314d;

    /* renamed from: e */
    public final Matrix f3315e;

    /* renamed from: f */
    public float f3316f;

    /* renamed from: g */
    public final Rect f3317g;

    /* renamed from: h */
    public final RectF f3318h;

    /* renamed from: i */
    public boolean f3319i;

    /* renamed from: j */
    public boolean f3320j;

    /* renamed from: k */
    public int f3321k;

    /* renamed from: l */
    public int f3322l;

    /* renamed from: a */
    public static boolean m39928a(float f) {
        return f > 0.05f;
    }

    /* renamed from: a */
    public void mo39925a(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public final void m39927b() {
        this.f3316f = Math.min(this.f3322l, this.f3321k) / 2;
    }

    /* renamed from: c */
    public void m39926c() {
        if (this.f3319i) {
            if (this.f3320j) {
                int min = Math.min(this.f3321k, this.f3322l);
                mo39925a(this.f3312b, min, min, getBounds(), this.f3317g);
                int min2 = Math.min(this.f3317g.width(), this.f3317g.height());
                this.f3317g.inset(Math.max(0, (this.f3317g.width() - min2) / 2), Math.max(0, (this.f3317g.height() - min2) / 2));
                this.f3316f = min2 * 0.5f;
            } else {
                mo39925a(this.f3312b, this.f3321k, this.f3322l, getBounds(), this.f3317g);
            }
            this.f3318h.set(this.f3317g);
            if (this.f3314d != null) {
                Matrix matrix = this.f3315e;
                RectF rectF = this.f3318h;
                matrix.setTranslate(rectF.left, rectF.top);
                this.f3315e.preScale(this.f3318h.width() / this.f3311a.getWidth(), this.f3318h.height() / this.f3311a.getHeight());
                this.f3314d.setLocalMatrix(this.f3315e);
                this.f3313c.setShader(this.f3314d);
            }
            this.f3319i = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f3311a;
        if (bitmap != null) {
            m39926c();
            if (this.f3313c.getShader() == null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.f3317g, this.f3313c);
                return;
            }
            RectF rectF = this.f3318h;
            float f = this.f3316f;
            canvas.drawRoundRect(rectF, f, f, this.f3313c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3313c.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f3313c.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3322l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3321k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f3312b != 119 || this.f3320j || (bitmap = this.f3311a) == null || bitmap.hasAlpha() || this.f3313c.getAlpha() < 255 || m39928a(this.f3316f)) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f3320j) {
            m39927b();
        }
        this.f3319i = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f3313c.getAlpha()) {
            this.f3313c.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3313c.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f3313c.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f3313c.setFilterBitmap(z);
        invalidateSelf();
    }

    /* renamed from: a */
    public float m39929a() {
        return this.f3316f;
    }
}
