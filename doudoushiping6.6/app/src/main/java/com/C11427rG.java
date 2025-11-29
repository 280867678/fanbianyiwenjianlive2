package com;

import android.annotation.TargetApi;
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

/* compiled from: ۖۖۢۢۢۢۢۖۖۖۖۖۢۖۖۖۖۖۢۖۖۢۢۖۖۖۢۖۢۢ */
@TargetApi(21)
/* renamed from: com.rG */
/* loaded from: classes6.dex */
public class C11427rG extends Drawable {

    /* renamed from: a */
    public float f39119a;

    /* renamed from: e */
    public float f39123e;

    /* renamed from: h */
    public ColorStateList f39126h;

    /* renamed from: i */
    public PorterDuffColorFilter f39127i;

    /* renamed from: j */
    public ColorStateList f39128j;

    /* renamed from: f */
    public boolean f39124f = false;

    /* renamed from: g */
    public boolean f39125g = true;

    /* renamed from: k */
    public PorterDuff.Mode f39129k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public final Paint f39120b = new Paint(5);

    /* renamed from: c */
    public final RectF f39121c = new RectF();

    /* renamed from: d */
    public final Rect f39122d = new Rect();

    public C11427rG(ColorStateList colorStateList, float f) {
        this.f39119a = f;
        m33581a(colorStateList);
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m33580a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: a */
    public final void m33581a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f39126h = colorStateList;
        this.f39120b.setColor(colorStateList.getColorForState(getState(), this.f39126h.getDefaultColor()));
    }

    /* renamed from: a */
    public final void m33579a(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f39121c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f39122d.set(rect);
        if (this.f39124f) {
            float b = C11487sN.m33447b(this.f39123e, this.f39119a, this.f39125g);
            this.f39122d.inset((int) Math.ceil(C11487sN.m33449a(this.f39123e, this.f39119a, this.f39125g)), (int) Math.ceil(b));
            this.f39121c.set(this.f39122d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f39120b;
        if (this.f39127i == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f39127i);
            z = true;
        }
        RectF rectF = this.f39121c;
        float f = this.f39119a;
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
        outline.setRoundRect(this.f39122d, this.f39119a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f39128j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f39126h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m33579a(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f39126h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f39120b.getColor();
        if (z) {
            this.f39120b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f39128j;
        if (colorStateList2 == null || (mode = this.f39129k) == null) {
            return z;
        }
        this.f39127i = m33580a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f39120b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f39120b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f39128j = colorStateList;
        this.f39127i = m33580a(colorStateList, this.f39129k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f39129k = mode;
        this.f39127i = m33580a(this.f39128j, mode);
        invalidateSelf();
    }
}
