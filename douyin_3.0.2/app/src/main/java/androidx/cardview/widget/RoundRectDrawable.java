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
    private float f1881a;

    /* renamed from: e */
    private float f1885e;

    /* renamed from: h */
    private ColorStateList f1888h;

    /* renamed from: i */
    private PorterDuffColorFilter f1889i;

    /* renamed from: j */
    private ColorStateList f1890j;

    /* renamed from: f */
    private boolean f1886f = false;

    /* renamed from: g */
    private boolean f1887g = true;

    /* renamed from: k */
    private PorterDuff.Mode f1891k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private final Paint f1882b = new Paint(5);

    /* renamed from: c */
    private final RectF f1883c = new RectF();

    /* renamed from: d */
    private final Rect f1884d = new Rect();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundRectDrawable(ColorStateList colorStateList, float f) {
        this.f1881a = f;
        m37187b(colorStateList);
    }

    /* renamed from: b */
    private void m37187b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1888h = colorStateList;
        this.f1882b.setColor(this.f1888h.getColorForState(getState(), this.f1888h.getDefaultColor()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37192a(float f, boolean z, boolean z2) {
        if (f != this.f1885e || this.f1886f != z || this.f1887g != z2) {
            this.f1885e = f;
            this.f1886f = z;
            this.f1887g = z2;
            m37189a((Rect) null);
            invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m37194a() {
        return this.f1885e;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f1882b;
        if (this.f1889i == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f1889i);
            z = true;
        }
        RectF rectF = this.f1883c;
        float f = this.f1881a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    /* renamed from: a */
    private void m37189a(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f1883c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f1884d.set(rect);
        if (this.f1886f) {
            float a = RoundRectDrawableWithShadow.m37182a(this.f1885e, this.f1881a, this.f1887g);
            this.f1884d.inset((int) Math.ceil(RoundRectDrawableWithShadow.m37175b(this.f1885e, this.f1881a, this.f1887g)), (int) Math.ceil(a));
            this.f1883c.set(this.f1884d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m37189a(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f1884d, this.f1881a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37193a(float f) {
        if (f != this.f1881a) {
            this.f1881a = f;
            m37189a((Rect) null);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1882b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1882b.setColorFilter(colorFilter);
    }

    /* renamed from: b */
    public float m37188b() {
        return this.f1881a;
    }

    /* renamed from: a */
    public void m37191a(@Nullable ColorStateList colorStateList) {
        m37187b(colorStateList);
        invalidateSelf();
    }

    /* renamed from: c */
    public ColorStateList m37186c() {
        return this.f1888h;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1890j = colorStateList;
        this.f1889i = m37190a(this.f1890j, this.f1891k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1891k = mode;
        this.f1889i = m37190a(this.f1890j, this.f1891k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f1888h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f1882b.getColor();
        if (z) {
            this.f1882b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f1890j;
        if (colorStateList2 == null || (mode = this.f1891k) == null) {
            return z;
        }
        this.f1889i = m37190a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f1890j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f1888h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* renamed from: a */
    private PorterDuffColorFilter m37190a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }
}
