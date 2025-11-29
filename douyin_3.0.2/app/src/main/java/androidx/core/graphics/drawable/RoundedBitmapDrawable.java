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
    private static final int f3417c = 3;

    /* renamed from: a */
    final Bitmap f3418a;

    /* renamed from: d */
    private int f3420d;

    /* renamed from: g */
    private final BitmapShader f3423g;

    /* renamed from: i */
    private float f3425i;

    /* renamed from: l */
    private boolean f3428l;

    /* renamed from: m */
    private int f3429m;

    /* renamed from: n */
    private int f3430n;

    /* renamed from: e */
    private int f3421e = 119;

    /* renamed from: f */
    private final Paint f3422f = new Paint(3);

    /* renamed from: h */
    private final Matrix f3424h = new Matrix();

    /* renamed from: b */
    final Rect f3419b = new Rect();

    /* renamed from: j */
    private final RectF f3426j = new RectF();

    /* renamed from: k */
    private boolean f3427k = true;

    /* renamed from: b */
    private static boolean m35668b(float f) {
        return f > 0.05f;
    }

    @NonNull
    /* renamed from: a */
    public final Paint m35674a() {
        return this.f3422f;
    }

    @Nullable
    /* renamed from: b */
    public final Bitmap m35669b() {
        return this.f3418a;
    }

    /* renamed from: i */
    private void m35659i() {
        this.f3429m = this.f3418a.getScaledWidth(this.f3420d);
        this.f3430n = this.f3418a.getScaledHeight(this.f3420d);
    }

    /* renamed from: a */
    public void m35671a(@NonNull Canvas canvas) {
        m35672a(canvas.getDensity());
    }

    /* renamed from: a */
    public void m35670a(@NonNull DisplayMetrics displayMetrics) {
        m35672a(displayMetrics.densityDpi);
    }

    /* renamed from: a */
    public void m35672a(int i) {
        if (this.f3420d != i) {
            if (i == 0) {
                i = 160;
            }
            this.f3420d = i;
            if (this.f3418a != null) {
                m35659i();
            }
            invalidateSelf();
        }
    }

    /* renamed from: c */
    public int m35665c() {
        return this.f3421e;
    }

    /* renamed from: b */
    public void m35667b(int i) {
        if (this.f3421e != i) {
            this.f3421e = i;
            this.f3427k = true;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void mo35653a(boolean z) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: d */
    public boolean mo35652d() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public void m35666b(boolean z) {
        this.f3422f.setAntiAlias(z);
        invalidateSelf();
    }

    /* renamed from: e */
    public boolean m35663e() {
        return this.f3422f.isAntiAlias();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f3422f.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f3422f.setDither(z);
        invalidateSelf();
    }

    /* renamed from: a */
    void mo35654a(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m35662f() {
        if (this.f3427k) {
            if (this.f3428l) {
                int min = Math.min(this.f3429m, this.f3430n);
                mo35654a(this.f3421e, min, min, getBounds(), this.f3419b);
                int min2 = Math.min(this.f3419b.width(), this.f3419b.height());
                this.f3419b.inset(Math.max(0, (this.f3419b.width() - min2) / 2), Math.max(0, (this.f3419b.height() - min2) / 2));
                this.f3425i = min2 * 0.5f;
            } else {
                mo35654a(this.f3421e, this.f3429m, this.f3430n, getBounds(), this.f3419b);
            }
            this.f3426j.set(this.f3419b);
            if (this.f3423g != null) {
                this.f3424h.setTranslate(this.f3426j.left, this.f3426j.top);
                this.f3424h.preScale(this.f3426j.width() / this.f3418a.getWidth(), this.f3426j.height() / this.f3418a.getHeight());
                this.f3423g.setLocalMatrix(this.f3424h);
                this.f3422f.setShader(this.f3423g);
            }
            this.f3427k = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f3418a;
        if (bitmap != null) {
            m35662f();
            if (this.f3422f.getShader() == null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.f3419b, this.f3422f);
                return;
            }
            RectF rectF = this.f3426j;
            float f = this.f3425i;
            canvas.drawRoundRect(rectF, f, f, this.f3422f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f3422f.getAlpha()) {
            this.f3422f.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3422f.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3422f.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f3422f.getColorFilter();
    }

    /* renamed from: c */
    public void m35664c(boolean z) {
        this.f3428l = z;
        this.f3427k = true;
        if (z) {
            m35658j();
            this.f3422f.setShader(this.f3423g);
            invalidateSelf();
            return;
        }
        m35673a(0.0f);
    }

    /* renamed from: j */
    private void m35658j() {
        this.f3425i = Math.min(this.f3430n, this.f3429m) / 2;
    }

    /* renamed from: g */
    public boolean m35661g() {
        return this.f3428l;
    }

    /* renamed from: a */
    public void m35673a(float f) {
        if (this.f3425i != f) {
            this.f3428l = false;
            if (m35668b(f)) {
                this.f3422f.setShader(this.f3423g);
            } else {
                this.f3422f.setShader(null);
            }
            this.f3425i = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f3428l) {
            m35658j();
        }
        this.f3427k = true;
    }

    /* renamed from: h */
    public float m35660h() {
        return this.f3425i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3429m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3430n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f3421e != 119 || this.f3428l || (bitmap = this.f3418a) == null || bitmap.hasAlpha() || this.f3422f.getAlpha() < 255 || m35668b(this.f3425i)) ? -3 : -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundedBitmapDrawable(Resources resources, Bitmap bitmap) {
        this.f3420d = 160;
        if (resources != null) {
            this.f3420d = resources.getDisplayMetrics().densityDpi;
        }
        this.f3418a = bitmap;
        if (this.f3418a != null) {
            m35659i();
            this.f3423g = new BitmapShader(this.f3418a, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            return;
        }
        this.f3430n = -1;
        this.f3429m = -1;
        this.f3423g = null;
    }
}
