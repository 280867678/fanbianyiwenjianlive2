package tencent.p612t;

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

/* renamed from: tencent.t.d */
/* loaded from: classes.dex */
public class RoundRectDrawable extends Drawable {

    /* renamed from: a */
    public float f20415a;

    /* renamed from: e */
    public float f20419e;

    /* renamed from: h */
    public ColorStateList f20422h;

    /* renamed from: i */
    public PorterDuffColorFilter f20423i;

    /* renamed from: j */
    public ColorStateList f20424j;

    /* renamed from: f */
    public boolean f20420f = false;

    /* renamed from: g */
    public boolean f20421g = true;

    /* renamed from: k */
    public PorterDuff.Mode f20425k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public final Paint f20416b = new Paint(5);

    /* renamed from: c */
    public final RectF f20417c = new RectF();

    /* renamed from: d */
    public final Rect f20418d = new Rect();

    public RoundRectDrawable(ColorStateList colorStateList, float f) {
        this.f20415a = f;
        m3428b(colorStateList);
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m3429a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: b */
    public final void m3428b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f20422h = colorStateList;
        this.f20416b.setColor(colorStateList.getColorForState(getState(), this.f20422h.getDefaultColor()));
    }

    /* renamed from: c */
    public final void m3427c(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f20417c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f20418d.set(rect);
        if (this.f20420f) {
            float b = RoundRectDrawableWithShadow.m3425b(this.f20419e, this.f20415a, this.f20421g);
            this.f20418d.inset((int) Math.ceil(RoundRectDrawableWithShadow.m3426a(this.f20419e, this.f20415a, this.f20421g)), (int) Math.ceil(b));
            this.f20417c.set(this.f20418d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f20416b;
        if (this.f20423i == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f20423i);
            z = true;
        }
        RectF rectF = this.f20417c;
        float f = this.f20415a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f20418d, this.f20415a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f20424j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f20422h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m3427c(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f20422h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f20416b.getColor();
        if (z) {
            this.f20416b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f20424j;
        if (colorStateList2 == null || (mode = this.f20425k) == null) {
            return z;
        }
        this.f20423i = m3429a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f20416b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f20416b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f20424j = colorStateList;
        this.f20423i = m3429a(colorStateList, this.f20425k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f20425k = mode;
        this.f20423i = m3429a(this.f20424j, mode);
        invalidateSelf();
    }
}
