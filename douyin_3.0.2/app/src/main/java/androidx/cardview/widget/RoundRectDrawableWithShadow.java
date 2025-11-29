package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.cardview.C0296R;

/* renamed from: androidx.cardview.widget.g */
/* loaded from: classes.dex */
class RoundRectDrawableWithShadow extends Drawable {

    /* renamed from: a */
    static AbstractC0300a f1892a = null;

    /* renamed from: b */
    private static final double f1893b = Math.cos(Math.toRadians(45.0d));

    /* renamed from: c */
    private static final float f1894c = 1.5f;

    /* renamed from: d */
    private final int f1895d;

    /* renamed from: i */
    private float f1900i;

    /* renamed from: j */
    private Path f1901j;

    /* renamed from: k */
    private float f1902k;

    /* renamed from: l */
    private float f1903l;

    /* renamed from: m */
    private float f1904m;

    /* renamed from: n */
    private ColorStateList f1905n;

    /* renamed from: p */
    private final int f1907p;

    /* renamed from: q */
    private final int f1908q;

    /* renamed from: o */
    private boolean f1906o = true;

    /* renamed from: r */
    private boolean f1909r = true;

    /* renamed from: s */
    private boolean f1910s = false;

    /* renamed from: e */
    private Paint f1896e = new Paint(5);

    /* renamed from: f */
    private Paint f1897f = new Paint(5);

    /* renamed from: h */
    private final RectF f1899h = new RectF();

    /* renamed from: g */
    private Paint f1898g = new Paint(this.f1897f);

    /* compiled from: RoundRectDrawableWithShadow.java */
    /* renamed from: androidx.cardview.widget.g$a */
    /* loaded from: classes.dex */
    interface AbstractC0300a {
        /* renamed from: a */
        void mo37165a(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundRectDrawableWithShadow(Resources resources, ColorStateList colorStateList, float f, float f2, float f3) {
        this.f1907p = resources.getColor(C0296R.color.cardview_shadow_start_color);
        this.f1908q = resources.getColor(C0296R.color.cardview_shadow_end_color);
        this.f1895d = resources.getDimensionPixelSize(C0296R.dimen.cardview_compat_inset_shadow);
        m37174b(colorStateList);
        this.f1897f.setStyle(Paint.Style.FILL);
        this.f1900i = (int) (f + 0.5f);
        this.f1898g.setAntiAlias(false);
        m37183a(f2, f3);
    }

    /* renamed from: b */
    private void m37174b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1905n = colorStateList;
        this.f1896e.setColor(this.f1905n.getColorForState(getState(), this.f1905n.getDefaultColor()));
    }

    /* renamed from: d */
    private int m37169d(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37178a(boolean z) {
        this.f1909r = z;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1896e.setAlpha(i);
        this.f1897f.setAlpha(i);
        this.f1898g.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f1906o = true;
    }

    /* renamed from: a */
    private void m37183a(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        } else if (f2 >= 0.0f) {
            float d = m37169d(f);
            float d2 = m37169d(f2);
            if (d > d2) {
                if (!this.f1910s) {
                    this.f1910s = true;
                }
                d = d2;
            }
            if (this.f1904m != d || this.f1902k != d2) {
                this.f1904m = d;
                this.f1902k = d2;
                this.f1903l = (int) ((d * f1894c) + this.f1895d + 0.5f);
                this.f1906o = true;
                invalidateSelf();
            }
        } else {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m37182a(this.f1902k, this.f1900i, this.f1909r));
        int ceil2 = (int) Math.ceil(m37175b(this.f1902k, this.f1900i, this.f1909r));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float m37182a(float f, float f2, boolean z) {
        return z ? (float) ((f * f1894c) + ((1.0d - f1893b) * f2)) : f * f1894c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static float m37175b(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f1893b) * f2)) : f;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f1905n;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f1896e.getColor() == colorForState) {
            return false;
        }
        this.f1896e.setColor(colorForState);
        this.f1906o = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1905n;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1896e.setColorFilter(colorFilter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37184a(float f) {
        if (f >= 0.0f) {
            float f2 = (int) (f + 0.5f);
            if (this.f1900i != f2) {
                this.f1900i = f2;
                this.f1906o = true;
                invalidateSelf();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1906o) {
            m37173b(getBounds());
            this.f1906o = false;
        }
        canvas.translate(0.0f, this.f1904m / 2.0f);
        m37180a(canvas);
        canvas.translate(0.0f, (-this.f1904m) / 2.0f);
        f1892a.mo37165a(canvas, this.f1899h, this.f1900i, this.f1896e);
    }

    /* renamed from: a */
    private void m37180a(Canvas canvas) {
        float f = this.f1900i;
        float f2 = (-f) - this.f1903l;
        float f3 = f + this.f1895d + (this.f1904m / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.f1899h.width() - f4 > 0.0f;
        boolean z2 = this.f1899h.height() - f4 > 0.0f;
        int save = canvas.save();
        canvas.translate(this.f1899h.left + f3, this.f1899h.top + f3);
        canvas.drawPath(this.f1901j, this.f1897f);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f1899h.width() - f4, -this.f1900i, this.f1898g);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        canvas.translate(this.f1899h.right - f3, this.f1899h.bottom - f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f1901j, this.f1897f);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f1899h.width() - f4, (-this.f1900i) + this.f1903l, this.f1898g);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        canvas.translate(this.f1899h.left + f3, this.f1899h.bottom - f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f1901j, this.f1897f);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f1899h.height() - f4, -this.f1900i, this.f1898g);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        canvas.translate(this.f1899h.right - f3, this.f1899h.top + f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f1901j, this.f1897f);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f1899h.height() - f4, -this.f1900i, this.f1898g);
        }
        canvas.restoreToCount(save4);
    }

    /* renamed from: g */
    private void m37166g() {
        float f = this.f1900i;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f1903l;
        rectF2.inset(-f2, -f2);
        Path path = this.f1901j;
        if (path == null) {
            this.f1901j = new Path();
        } else {
            path.reset();
        }
        this.f1901j.setFillType(Path.FillType.EVEN_ODD);
        this.f1901j.moveTo(-this.f1900i, 0.0f);
        this.f1901j.rLineTo(-this.f1903l, 0.0f);
        this.f1901j.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f1901j.arcTo(rectF, 270.0f, -90.0f, false);
        this.f1901j.close();
        float f3 = this.f1900i;
        float f4 = this.f1903l;
        Paint paint = this.f1897f;
        float f5 = f3 + f4;
        int i = this.f1907p;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.f1908q}, new float[]{0.0f, f3 / (f3 + f4), 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.f1898g;
        float f6 = this.f1900i;
        float f7 = this.f1903l;
        int i2 = this.f1907p;
        paint2.setShader(new LinearGradient(0.0f, (-f6) + f7, 0.0f, (-f6) - f7, new int[]{i2, i2, this.f1908q}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f1898g.setAntiAlias(false);
    }

    /* renamed from: b */
    private void m37173b(Rect rect) {
        float f = this.f1902k * f1894c;
        this.f1899h.set(rect.left + this.f1902k, rect.top + f, rect.right - this.f1902k, rect.bottom - f);
        m37166g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m37185a() {
        return this.f1900i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37179a(Rect rect) {
        getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m37176b(float f) {
        m37183a(f, this.f1902k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m37171c(float f) {
        m37183a(this.f1904m, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m37177b() {
        return this.f1904m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m37172c() {
        return this.f1902k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m37170d() {
        float f = this.f1902k;
        return (Math.max(f, this.f1900i + this.f1895d + (f / 2.0f)) * 2.0f) + ((this.f1902k + this.f1895d) * 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float m37168e() {
        float f = this.f1902k;
        return (Math.max(f, this.f1900i + this.f1895d + ((f * f1894c) / 2.0f)) * 2.0f) + (((this.f1902k * f1894c) + this.f1895d) * 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37181a(@Nullable ColorStateList colorStateList) {
        m37174b(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public ColorStateList m37167f() {
        return this.f1905n;
    }
}
