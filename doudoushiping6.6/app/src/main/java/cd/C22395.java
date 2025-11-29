package cd;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̖̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22395 extends Drawable.ConstantState {
    int mChangingConfigurations;
    ColorStateList mTint;
    PorterDuff.Mode mTintMode;

    /* renamed from: ̖̖̗̙̗̖  reason: not valid java name and contains not printable characters */
    Paint f68023;

    /* renamed from: ̖̙̗̖̙̖  reason: not valid java name and contains not printable characters */
    boolean f68024;

    /* renamed from: ̖̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    boolean f68025;

    /* renamed from: ̖̙̗̖̙̙  reason: not valid java name and contains not printable characters */
    boolean f68026;

    /* renamed from: ̖̙̗̙̙̗  reason: not valid java name and contains not printable characters */
    PorterDuff.Mode f68027;

    /* renamed from: ̖̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    int[] f68028;

    /* renamed from: ̙̙̗̖̖̖  reason: not valid java name and contains not printable characters */
    ColorStateList f68029;

    /* renamed from: ̙̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    C22399 f68030;

    /* renamed from: ̙̙̗̙̖̖  reason: not valid java name and contains not printable characters */
    Bitmap f68031;

    /* renamed from: ̙̙̗̙̗̙  reason: not valid java name and contains not printable characters */
    int f68032;

    public C22395(C22395 r4) {
        this.mTint = null;
        this.mTintMode = C22369.DEFAULT_TINT_MODE;
        if (r4 != null) {
            this.mChangingConfigurations = r4.mChangingConfigurations;
            this.f68030 = new C22399(r4.f68030);
            if (C22399.m69563(r4.f68030) != null) {
                C22399.m69562(this.f68030, new Paint(C22399.m69563(r4.f68030)));
            }
            if (C22399.m69569(r4.f68030) != null) {
                C22399.m69568(this.f68030, new Paint(C22399.m69569(r4.f68030)));
            }
            this.mTint = r4.mTint;
            this.mTintMode = r4.mTintMode;
            this.f68026 = r4.f68026;
        }
    }

    /* renamed from: ̗ */
    public void m69573(Canvas canvas, ColorFilter colorFilter, Rect rect) {
        canvas.drawBitmap(this.f68031, (Rect) null, rect, m69572(colorFilter));
    }

    /* renamed from: ̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    public boolean m72717() {
        return this.f68030.getRootAlpha() < 255;
    }

    /* renamed from: ̗ */
    public Paint m69572(ColorFilter colorFilter) {
        if (!m72717() && colorFilter == null) {
            return null;
        }
        if (this.f68023 == null) {
            this.f68023 = new Paint();
            this.f68023.setFilterBitmap(true);
        }
        this.f68023.setAlpha(this.f68030.getRootAlpha());
        this.f68023.setColorFilter(colorFilter);
        return this.f68023;
    }

    /* renamed from: ̖̙̖  reason: not valid java name and contains not printable characters */
    public void m72714(int i, int i2) {
        this.f68031.eraseColor(0);
        this.f68030.m69567(new Canvas(this.f68031), i, i2, null);
    }

    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    public void m72716(int i, int i2) {
        if (this.f68031 == null || !m72718(i, i2)) {
            this.f68031 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.f68024 = true;
        }
    }

    /* renamed from: ̙̗̙  reason: not valid java name and contains not printable characters */
    public boolean m72718(int i, int i2) {
        return i == this.f68031.getWidth() && i2 == this.f68031.getHeight();
    }

    /* renamed from: ̖̙̖̗̙  reason: not valid java name and contains not printable characters */
    public boolean m72715() {
        return !this.f68024 && this.f68029 == this.mTint && this.f68027 == this.mTintMode && this.f68025 == this.f68026 && this.f68032 == this.f68030.getRootAlpha();
    }

    /* renamed from: ̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    public void m72713() {
        this.f68029 = this.mTint;
        this.f68027 = this.mTintMode;
        this.f68032 = this.f68030.getRootAlpha();
        this.f68025 = this.f68026;
        this.f68024 = false;
    }

    public C22395() {
        this.mTint = null;
        this.mTintMode = C22369.DEFAULT_TINT_MODE;
        this.f68030 = new C22399();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new C22369(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new C22369(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.mChangingConfigurations;
    }
}
