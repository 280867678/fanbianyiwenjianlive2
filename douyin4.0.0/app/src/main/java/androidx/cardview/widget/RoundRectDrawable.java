package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* renamed from: androidx.cardview.widget.f */
/* loaded from: classes.dex */
class RoundRectDrawable extends Drawable {

    /* renamed from: a */
    private float f1873a;

    /* renamed from: e */
    private float f1877e;

    /* renamed from: h */
    private ColorStateList f1880h;

    /* renamed from: i */
    private PorterDuffColorFilter f1881i;

    /* renamed from: j */
    private ColorStateList f1882j;

    /* renamed from: f */
    private boolean f1878f = false;

    /* renamed from: g */
    private boolean f1879g = true;

    /* renamed from: k */
    private PorterDuff.Mode f1883k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private final Paint f1874b = new Paint(5);

    /* renamed from: c */
    private final RectF f1875c = new RectF();

    /* renamed from: d */
    private final Rect f1876d = new Rect();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundRectDrawable(ColorStateList colorStateList, float f) {
        this.f1873a = f;
        m42109b(colorStateList);
    }

    /* renamed from: b */
    private void m42109b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1880h = colorStateList;
        this.f1874b.setColor(this.f1880h.getColorForState(getState(), this.f1880h.getDefaultColor()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42114a(float f, boolean z, boolean z2) {
        if (f != this.f1877e || this.f1878f != z || this.f1879g != z2) {
            this.f1877e = f;
            this.f1878f = z;
            this.f1879g = z2;
            m42111a((Rect) null);
            invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m42116a() {
        return this.f1877e;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f1874b;
        if (this.f1881i == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f1881i);
            z = true;
        }
        RectF rectF = this.f1875c;
        float f = this.f1873a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    /* renamed from: a */
    private void m42111a(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f1875c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f1876d.set(rect);
        if (this.f1878f) {
            float a = RoundRectDrawableWithShadow.m42104a(this.f1877e, this.f1873a, this.f1879g);
            this.f1876d.inset((int) Math.ceil(RoundRectDrawableWithShadow.m42097b(this.f1877e, this.f1873a, this.f1879g)), (int) Math.ceil(a));
            this.f1875c.set(this.f1876d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m42111a(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f1876d, this.f1873a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42115a(float f) {
        if (f != this.f1873a) {
            this.f1873a = f;
            m42111a((Rect) null);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1874b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1874b.setColorFilter(colorFilter);
    }

    /* renamed from: b */
    public float m42110b() {
        return this.f1873a;
    }

    /* renamed from: a */
    public void m42113a(@Nullable ColorStateList colorStateList) {
        m42109b(colorStateList);
        invalidateSelf();
    }

    /* renamed from: c */
    public ColorStateList m42108c() {
        return this.f1880h;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1882j = colorStateList;
        this.f1881i = m42112a(this.f1882j, this.f1883k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1883k = mode;
        this.f1881i = m42112a(this.f1882j, this.f1883k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f1880h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f1874b.getColor();
        if (z) {
            this.f1874b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f1882j;
        if (colorStateList2 == null || (mode = this.f1883k) == null) {
            return z;
        }
        this.f1881i = m42112a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f1882j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f1880h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* renamed from: a */
    private PorterDuffColorFilter m42112a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }
}
