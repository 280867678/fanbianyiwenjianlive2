package androidx.core.graphics.drawable;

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
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.graphics.drawable.b */
/* loaded from: classes.dex */
public abstract class RoundedBitmapDrawable extends Drawable {

    /* renamed from: c */
    private static final int f4778c = 3;

    /* renamed from: a */
    final Bitmap f4779a;

    /* renamed from: d */
    private int f4781d;

    /* renamed from: g */
    private final BitmapShader f4784g;

    /* renamed from: i */
    private float f4786i;

    /* renamed from: l */
    private boolean f4789l;

    /* renamed from: m */
    private int f4790m;

    /* renamed from: n */
    private int f4791n;

    /* renamed from: e */
    private int f4782e = 119;

    /* renamed from: f */
    private final Paint f4783f = new Paint(3);

    /* renamed from: h */
    private final Matrix f4785h = new Matrix();

    /* renamed from: b */
    final Rect f4780b = new Rect();

    /* renamed from: j */
    private final RectF f4787j = new RectF();

    /* renamed from: k */
    private boolean f4788k = true;

    /* renamed from: b */
    private static boolean m39467b(float f) {
        return f > 0.05f;
    }

    @NonNull
    /* renamed from: a */
    public final Paint m39473a() {
        return this.f4783f;
    }

    @Nullable
    /* renamed from: b */
    public final Bitmap m39468b() {
        return this.f4779a;
    }

    /* renamed from: i */
    private void m39458i() {
        this.f4790m = this.f4779a.getScaledWidth(this.f4781d);
        this.f4791n = this.f4779a.getScaledHeight(this.f4781d);
    }

    /* renamed from: a */
    public void m39470a(@NonNull Canvas canvas) {
        m39471a(canvas.getDensity());
    }

    /* renamed from: a */
    public void m39469a(@NonNull DisplayMetrics displayMetrics) {
        m39471a(displayMetrics.densityDpi);
    }

    /* renamed from: a */
    public void m39471a(int i) {
        if (this.f4781d != i) {
            if (i == 0) {
                i = 160;
            }
            this.f4781d = i;
            if (this.f4779a != null) {
                m39458i();
            }
            invalidateSelf();
        }
    }

    /* renamed from: c */
    public int m39464c() {
        return this.f4782e;
    }

    /* renamed from: b */
    public void m39466b(int i) {
        if (this.f4782e != i) {
            this.f4782e = i;
            this.f4788k = true;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void mo39452a(boolean z) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: d */
    public boolean mo39451d() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public void m39465b(boolean z) {
        this.f4783f.setAntiAlias(z);
        invalidateSelf();
    }

    /* renamed from: e */
    public boolean m39462e() {
        return this.f4783f.isAntiAlias();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f4783f.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f4783f.setDither(z);
        invalidateSelf();
    }

    /* renamed from: a */
    void mo39453a(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m39461f() {
        if (this.f4788k) {
            if (this.f4789l) {
                int min = Math.min(this.f4790m, this.f4791n);
                mo39453a(this.f4782e, min, min, getBounds(), this.f4780b);
                int min2 = Math.min(this.f4780b.width(), this.f4780b.height());
                this.f4780b.inset(Math.max(0, (this.f4780b.width() - min2) / 2), Math.max(0, (this.f4780b.height() - min2) / 2));
                this.f4786i = min2 * 0.5f;
            } else {
                mo39453a(this.f4782e, this.f4790m, this.f4791n, getBounds(), this.f4780b);
            }
            this.f4787j.set(this.f4780b);
            if (this.f4784g != null) {
                this.f4785h.setTranslate(this.f4787j.left, this.f4787j.top);
                this.f4785h.preScale(this.f4787j.width() / this.f4779a.getWidth(), this.f4787j.height() / this.f4779a.getHeight());
                this.f4784g.setLocalMatrix(this.f4785h);
                this.f4783f.setShader(this.f4784g);
            }
            this.f4788k = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f4779a;
        if (bitmap != null) {
            m39461f();
            if (this.f4783f.getShader() == null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.f4780b, this.f4783f);
                return;
            }
            RectF rectF = this.f4787j;
            float f = this.f4786i;
            canvas.drawRoundRect(rectF, f, f, this.f4783f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f4783f.getAlpha()) {
            this.f4783f.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4783f.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4783f.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f4783f.getColorFilter();
    }

    /* renamed from: c */
    public void m39463c(boolean z) {
        this.f4789l = z;
        this.f4788k = true;
        if (z) {
            m39457j();
            this.f4783f.setShader(this.f4784g);
            invalidateSelf();
            return;
        }
        m39472a(0.0f);
    }

    /* renamed from: j */
    private void m39457j() {
        this.f4786i = Math.min(this.f4791n, this.f4790m) / 2;
    }

    /* renamed from: g */
    public boolean m39460g() {
        return this.f4789l;
    }

    /* renamed from: a */
    public void m39472a(float f) {
        if (this.f4786i != f) {
            this.f4789l = false;
            if (m39467b(f)) {
                this.f4783f.setShader(this.f4784g);
            } else {
                this.f4783f.setShader(null);
            }
            this.f4786i = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f4789l) {
            m39457j();
        }
        this.f4788k = true;
    }

    /* renamed from: h */
    public float m39459h() {
        return this.f4786i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f4790m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f4791n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f4782e != 119 || this.f4789l || (bitmap = this.f4779a) == null || bitmap.hasAlpha() || this.f4783f.getAlpha() < 255 || m39467b(this.f4786i)) ? -3 : -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundedBitmapDrawable(Resources resources, Bitmap bitmap) {
        this.f4781d = 160;
        if (resources != null) {
            this.f4781d = resources.getDisplayMetrics().densityDpi;
        }
        this.f4779a = bitmap;
        if (this.f4779a != null) {
            m39458i();
            this.f4784g = new BitmapShader(this.f4779a, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            return;
        }
        this.f4791n = -1;
        this.f4790m = -1;
        this.f4784g = null;
    }
}
