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
import androidx.cardview.C0301R;

/* renamed from: androidx.cardview.widget.g */
/* loaded from: classes.dex */
class RoundRectDrawableWithShadow extends Drawable {

    /* renamed from: a */
    static AbstractC0305a f1884a = null;

    /* renamed from: b */
    private static final double f1885b = Math.cos(Math.toRadians(45.0d));

    /* renamed from: c */
    private static final float f1886c = 1.5f;

    /* renamed from: d */
    private final int f1887d;

    /* renamed from: i */
    private float f1892i;

    /* renamed from: j */
    private Path f1893j;

    /* renamed from: k */
    private float f1894k;

    /* renamed from: l */
    private float f1895l;

    /* renamed from: m */
    private float f1896m;

    /* renamed from: n */
    private ColorStateList f1897n;

    /* renamed from: p */
    private final int f1899p;

    /* renamed from: q */
    private final int f1900q;

    /* renamed from: o */
    private boolean f1898o = true;

    /* renamed from: r */
    private boolean f1901r = true;

    /* renamed from: s */
    private boolean f1902s = false;

    /* renamed from: e */
    private Paint f1888e = new Paint(5);

    /* renamed from: f */
    private Paint f1889f = new Paint(5);

    /* renamed from: h */
    private final RectF f1891h = new RectF();

    /* renamed from: g */
    private Paint f1890g = new Paint(this.f1889f);

    /* compiled from: RoundRectDrawableWithShadow.java */
    /* renamed from: androidx.cardview.widget.g$a */
    /* loaded from: classes.dex */
    interface AbstractC0305a {
        /* renamed from: a */
        void mo42087a(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundRectDrawableWithShadow(Resources resources, ColorStateList colorStateList, float f, float f2, float f3) {
        this.f1899p = resources.getColor(C0301R.color.cardview_shadow_start_color);
        this.f1900q = resources.getColor(C0301R.color.cardview_shadow_end_color);
        this.f1887d = resources.getDimensionPixelSize(C0301R.dimen.cardview_compat_inset_shadow);
        m42096b(colorStateList);
        this.f1889f.setStyle(Paint.Style.FILL);
        this.f1892i = (int) (f + 0.5f);
        this.f1890g.setAntiAlias(false);
        m42105a(f2, f3);
    }

    /* renamed from: b */
    private void m42096b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1897n = colorStateList;
        this.f1888e.setColor(this.f1897n.getColorForState(getState(), this.f1897n.getDefaultColor()));
    }

    /* renamed from: d */
    private int m42091d(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42100a(boolean z) {
        this.f1901r = z;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1888e.setAlpha(i);
        this.f1889f.setAlpha(i);
        this.f1890g.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f1898o = true;
    }

    /* renamed from: a */
    private void m42105a(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        } else if (f2 >= 0.0f) {
            float d = m42091d(f);
            float d2 = m42091d(f2);
            if (d > d2) {
                if (!this.f1902s) {
                    this.f1902s = true;
                }
                d = d2;
            }
            if (this.f1896m != d || this.f1894k != d2) {
                this.f1896m = d;
                this.f1894k = d2;
                this.f1895l = (int) ((d * f1886c) + this.f1887d + 0.5f);
                this.f1898o = true;
                invalidateSelf();
            }
        } else {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int ceil = (int) Math.ceil(m42104a(this.f1894k, this.f1892i, this.f1901r));
        int ceil2 = (int) Math.ceil(m42097b(this.f1894k, this.f1892i, this.f1901r));
        rect.set(ceil2, ceil, ceil2, ceil);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float m42104a(float f, float f2, boolean z) {
        return z ? (float) ((f * f1886c) + ((1.0d - f1885b) * f2)) : f * f1886c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static float m42097b(float f, float f2, boolean z) {
        return z ? (float) (f + ((1.0d - f1885b) * f2)) : f;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f1897n;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f1888e.getColor() == colorForState) {
            return false;
        }
        this.f1888e.setColor(colorForState);
        this.f1898o = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f1897n;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1888e.setColorFilter(colorFilter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42106a(float f) {
        if (f >= 0.0f) {
            float f2 = (int) (f + 0.5f);
            if (this.f1892i != f2) {
                this.f1892i = f2;
                this.f1898o = true;
                invalidateSelf();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f1898o) {
            m42095b(getBounds());
            this.f1898o = false;
        }
        canvas.translate(0.0f, this.f1896m / 2.0f);
        m42102a(canvas);
        canvas.translate(0.0f, (-this.f1896m) / 2.0f);
        f1884a.mo42087a(canvas, this.f1891h, this.f1892i, this.f1888e);
    }

    /* renamed from: a */
    private void m42102a(Canvas canvas) {
        float f = this.f1892i;
        float f2 = (-f) - this.f1895l;
        float f3 = f + this.f1887d + (this.f1896m / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.f1891h.width() - f4 > 0.0f;
        boolean z2 = this.f1891h.height() - f4 > 0.0f;
        int save = canvas.save();
        canvas.translate(this.f1891h.left + f3, this.f1891h.top + f3);
        canvas.drawPath(this.f1893j, this.f1889f);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f1891h.width() - f4, -this.f1892i, this.f1890g);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        canvas.translate(this.f1891h.right - f3, this.f1891h.bottom - f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f1893j, this.f1889f);
        if (z) {
            canvas.drawRect(0.0f, f2, this.f1891h.width() - f4, (-this.f1892i) + this.f1895l, this.f1890g);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        canvas.translate(this.f1891h.left + f3, this.f1891h.bottom - f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f1893j, this.f1889f);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f1891h.height() - f4, -this.f1892i, this.f1890g);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        canvas.translate(this.f1891h.right - f3, this.f1891h.top + f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f1893j, this.f1889f);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.f1891h.height() - f4, -this.f1892i, this.f1890g);
        }
        canvas.restoreToCount(save4);
    }

    /* renamed from: g */
    private void m42088g() {
        float f = this.f1892i;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f1895l;
        rectF2.inset(-f2, -f2);
        Path path = this.f1893j;
        if (path == null) {
            this.f1893j = new Path();
        } else {
            path.reset();
        }
        this.f1893j.setFillType(Path.FillType.EVEN_ODD);
        this.f1893j.moveTo(-this.f1892i, 0.0f);
        this.f1893j.rLineTo(-this.f1895l, 0.0f);
        this.f1893j.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f1893j.arcTo(rectF, 270.0f, -90.0f, false);
        this.f1893j.close();
        float f3 = this.f1892i;
        float f4 = this.f1895l;
        Paint paint = this.f1889f;
        float f5 = f3 + f4;
        int i = this.f1899p;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.f1900q}, new float[]{0.0f, f3 / (f3 + f4), 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.f1890g;
        float f6 = this.f1892i;
        float f7 = this.f1895l;
        int i2 = this.f1899p;
        paint2.setShader(new LinearGradient(0.0f, (-f6) + f7, 0.0f, (-f6) - f7, new int[]{i2, i2, this.f1900q}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f1890g.setAntiAlias(false);
    }

    /* renamed from: b */
    private void m42095b(Rect rect) {
        float f = this.f1894k * f1886c;
        this.f1891h.set(rect.left + this.f1894k, rect.top + f, rect.right - this.f1894k, rect.bottom - f);
        m42088g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m42107a() {
        return this.f1892i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42101a(Rect rect) {
        getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m42098b(float f) {
        m42105a(f, this.f1894k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m42093c(float f) {
        m42105a(this.f1896m, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m42099b() {
        return this.f1896m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m42094c() {
        return this.f1894k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m42092d() {
        float f = this.f1894k;
        return (Math.max(f, this.f1892i + this.f1887d + (f / 2.0f)) * 2.0f) + ((this.f1894k + this.f1887d) * 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public float m42090e() {
        float f = this.f1894k;
        return (Math.max(f, this.f1892i + this.f1887d + ((f * f1886c) / 2.0f)) * 2.0f) + (((this.f1894k * f1886c) + this.f1887d) * 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42103a(@Nullable ColorStateList colorStateList) {
        m42096b(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public ColorStateList m42089f() {
        return this.f1897n;
    }
}
