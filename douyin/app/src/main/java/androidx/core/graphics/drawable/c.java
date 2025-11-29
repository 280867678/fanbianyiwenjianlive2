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

/* compiled from: RoundedBitmapDrawable.java */
/* loaded from: classes.dex */
public abstract class c extends Drawable {
    private static final int n = 3;

    /* renamed from: a  reason: collision with root package name */
    final Bitmap f893a;

    /* renamed from: b  reason: collision with root package name */
    private int f894b;
    private final BitmapShader e;
    private float g;
    private boolean k;
    private int l;
    private int m;

    /* renamed from: c  reason: collision with root package name */
    private int f895c = 119;

    /* renamed from: d  reason: collision with root package name */
    private final Paint f896d = new Paint(3);
    private final Matrix f = new Matrix();
    final Rect h = new Rect();
    private final RectF i = new RectF();
    private boolean j = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Resources resources, Bitmap bitmap) {
        this.f894b = 160;
        if (resources != null) {
            this.f894b = resources.getDisplayMetrics().densityDpi;
        }
        this.f893a = bitmap;
        if (this.f893a != null) {
            i();
            Bitmap bitmap2 = this.f893a;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.e = new BitmapShader(bitmap2, tileMode, tileMode);
            return;
        }
        this.m = -1;
        this.l = -1;
        this.e = null;
    }

    private static boolean b(float f) {
        return f > 0.05f;
    }

    private void i() {
        this.l = this.f893a.getScaledWidth(this.f894b);
        this.m = this.f893a.getScaledHeight(this.f894b);
    }

    private void j() {
        this.g = Math.min(this.m, this.l) / 2;
    }

    @Nullable
    public final Bitmap a() {
        return this.f893a;
    }

    public void b(int i) {
        if (this.f894b != i) {
            if (i == 0) {
                i = 160;
            }
            this.f894b = i;
            if (this.f893a != null) {
                i();
            }
            invalidateSelf();
        }
    }

    public int c() {
        return this.f895c;
    }

    @NonNull
    public final Paint d() {
        return this.f896d;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f893a;
        if (bitmap != null) {
            h();
            if (this.f896d.getShader() == null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.h, this.f896d);
                return;
            }
            RectF rectF = this.i;
            float f = this.g;
            canvas.drawRoundRect(rectF, f, f, this.f896d);
        }
    }

    public boolean e() {
        return this.f896d.isAntiAlias();
    }

    public boolean f() {
        throw new UnsupportedOperationException();
    }

    public boolean g() {
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f896d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f896d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f895c != 119 || this.k || (bitmap = this.f893a) == null || bitmap.hasAlpha() || this.f896d.getAlpha() < 255 || b(this.g)) ? -3 : -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        if (this.j) {
            if (this.k) {
                int min = Math.min(this.l, this.m);
                a(this.f895c, min, min, getBounds(), this.h);
                int min2 = Math.min(this.h.width(), this.h.height());
                this.h.inset(Math.max(0, (this.h.width() - min2) / 2), Math.max(0, (this.h.height() - min2) / 2));
                this.g = min2 * 0.5f;
            } else {
                a(this.f895c, this.l, this.m, getBounds(), this.h);
            }
            this.i.set(this.h);
            if (this.e != null) {
                Matrix matrix = this.f;
                RectF rectF = this.i;
                matrix.setTranslate(rectF.left, rectF.top);
                this.f.preScale(this.i.width() / this.f893a.getWidth(), this.i.height() / this.f893a.getHeight());
                this.e.setLocalMatrix(this.f);
                this.f896d.setShader(this.e);
            }
            this.j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.k) {
            j();
        }
        this.j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f896d.getAlpha()) {
            this.f896d.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f896d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f896d.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f896d.setFilterBitmap(z);
        invalidateSelf();
    }

    public void a(@NonNull Canvas canvas) {
        b(canvas.getDensity());
    }

    public void c(boolean z) {
        throw new UnsupportedOperationException();
    }

    public void a(@NonNull DisplayMetrics displayMetrics) {
        b(displayMetrics.densityDpi);
    }

    public void a(int i) {
        if (this.f895c != i) {
            this.f895c = i;
            this.j = true;
            invalidateSelf();
        }
    }

    public void b(boolean z) {
        this.k = z;
        this.j = true;
        if (z) {
            j();
            this.f896d.setShader(this.e);
            invalidateSelf();
            return;
        }
        a(0.0f);
    }

    public void a(boolean z) {
        this.f896d.setAntiAlias(z);
        invalidateSelf();
    }

    void a(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    public void a(float f) {
        if (this.g != f) {
            this.k = false;
            if (b(f)) {
                this.f896d.setShader(this.e);
            } else {
                this.f896d.setShader(null);
            }
            this.g = f;
            invalidateSelf();
        }
    }

    public float b() {
        return this.g;
    }
}
