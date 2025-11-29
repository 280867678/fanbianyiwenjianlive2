package android.support.p025v4.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: android.support.v4.graphics.drawable.b */
/* loaded from: classes.dex */
public abstract class RoundedBitmapDrawable extends Drawable {

    /* renamed from: a */
    final Bitmap f2118a;

    /* renamed from: c */
    private int f2120c;

    /* renamed from: f */
    private final BitmapShader f2123f;

    /* renamed from: h */
    private float f2125h;

    /* renamed from: k */
    private boolean f2128k;

    /* renamed from: l */
    private int f2129l;

    /* renamed from: m */
    private int f2130m;

    /* renamed from: d */
    private int f2121d = 119;

    /* renamed from: e */
    private final Paint f2122e = new Paint(3);

    /* renamed from: g */
    private final Matrix f2124g = new Matrix();

    /* renamed from: b */
    final Rect f2119b = new Rect();

    /* renamed from: i */
    private final RectF f2126i = new RectF();

    /* renamed from: j */
    private boolean f2127j = true;

    /* renamed from: b */
    private static boolean m24182b(float f) {
        return f > 0.05f;
    }

    /* renamed from: c */
    private void m24181c() {
        this.f2129l = this.f2118a.getScaledWidth(this.f2120c);
        this.f2130m = this.f2118a.getScaledHeight(this.f2120c);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f2122e.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f2122e.setDither(z);
        invalidateSelf();
    }

    /* renamed from: a */
    void mo24178a(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24186a() {
        if (this.f2127j) {
            if (this.f2128k) {
                int min = Math.min(this.f2129l, this.f2130m);
                mo24178a(this.f2121d, min, min, getBounds(), this.f2119b);
                int min2 = Math.min(this.f2119b.width(), this.f2119b.height());
                this.f2119b.inset(Math.max(0, (this.f2119b.width() - min2) / 2), Math.max(0, (this.f2119b.height() - min2) / 2));
                this.f2125h = min2 * 0.5f;
            } else {
                mo24178a(this.f2121d, this.f2129l, this.f2130m, getBounds(), this.f2119b);
            }
            this.f2126i.set(this.f2119b);
            if (this.f2123f != null) {
                this.f2124g.setTranslate(this.f2126i.left, this.f2126i.top);
                this.f2124g.preScale(this.f2126i.width() / this.f2118a.getWidth(), this.f2126i.height() / this.f2118a.getHeight());
                this.f2123f.setLocalMatrix(this.f2124g);
                this.f2122e.setShader(this.f2123f);
            }
            this.f2127j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f2118a;
        if (bitmap != null) {
            m24186a();
            if (this.f2122e.getShader() == null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.f2119b, this.f2122e);
                return;
            }
            RectF rectF = this.f2126i;
            float f = this.f2125h;
            canvas.drawRoundRect(rectF, f, f, this.f2122e);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f2122e.getAlpha()) {
            this.f2122e.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2122e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2122e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f2122e.getColorFilter();
    }

    /* renamed from: a */
    public void m24184a(boolean z) {
        this.f2128k = z;
        this.f2127j = true;
        if (z) {
            m24180d();
            this.f2122e.setShader(this.f2123f);
            invalidateSelf();
            return;
        }
        m24185a(0.0f);
    }

    /* renamed from: d */
    private void m24180d() {
        this.f2125h = Math.min(this.f2130m, this.f2129l) / 2;
    }

    /* renamed from: a */
    public void m24185a(float f) {
        if (this.f2125h != f) {
            this.f2128k = false;
            if (m24182b(f)) {
                this.f2122e.setShader(this.f2123f);
            } else {
                this.f2122e.setShader(null);
            }
            this.f2125h = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f2128k) {
            m24180d();
        }
        this.f2127j = true;
    }

    /* renamed from: b */
    public float m24183b() {
        return this.f2125h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2129l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2130m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f2121d != 119 || this.f2128k || (bitmap = this.f2118a) == null || bitmap.hasAlpha() || this.f2122e.getAlpha() < 255 || m24182b(this.f2125h)) ? -3 : -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundedBitmapDrawable(Resources resources, Bitmap bitmap) {
        this.f2120c = 160;
        if (resources != null) {
            this.f2120c = resources.getDisplayMetrics().densityDpi;
        }
        this.f2118a = bitmap;
        if (this.f2118a != null) {
            m24181c();
            this.f2123f = new BitmapShader(this.f2118a, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            return;
        }
        this.f2130m = -1;
        this.f2129l = -1;
        this.f2123f = null;
    }
}
