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

/* loaded from: classes.dex */
public class RoundRectDrawable extends Drawable {

    /* renamed from: a */
    public float f1493a;

    /* renamed from: e */
    public float f1497e;

    /* renamed from: h */
    public ColorStateList f1500h;

    /* renamed from: i */
    public PorterDuffColorFilter f1501i;

    /* renamed from: j */
    public ColorStateList f1502j;

    /* renamed from: f */
    public boolean f1498f = false;

    /* renamed from: g */
    public boolean f1499g = true;

    /* renamed from: k */
    public PorterDuff.Mode f1503k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public final Paint f1494b = new Paint(5);

    /* renamed from: c */
    public final RectF f1495c = new RectF();

    /* renamed from: d */
    public final Rect f1496d = new Rect();

    public RoundRectDrawable(ColorStateList colorStateList, float f) {
        this.f1493a = f;
        m41513a(colorStateList);
    }

    /* renamed from: a */
    public final void m41513a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1500h = colorStateList;
        this.f1494b.setColor(this.f1500h.getColorForState(getState(), this.f1500h.getDefaultColor()));
    }

    /* renamed from: b */
    public float m41510b() {
        return this.f1497e;
    }

    /* renamed from: c */
    public float m41508c() {
        return this.f1493a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f1494b;
        if (this.f1501i == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f1501i);
            z = true;
        }
        RectF rectF = this.f1495c;
        float f = this.f1493a;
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
        outline.setRoundRect(this.f1496d, this.f1493a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f1502j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f1500h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m41511a(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f1500h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f1494b.getColor();
        if (z) {
            this.f1494b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f1502j;
        if (colorStateList2 == null || (mode = this.f1503k) == null) {
            return z;
        }
        this.f1501i = m41512a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1494b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1494b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1502j = colorStateList;
        this.f1501i = m41512a(this.f1502j, this.f1503k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1503k = mode;
        this.f1501i = m41512a(this.f1502j, this.f1503k);
        invalidateSelf();
    }

    /* renamed from: b */
    public void m41509b(@Nullable ColorStateList colorStateList) {
        m41513a(colorStateList);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m41514a(float f, boolean z, boolean z2) {
        if (f != this.f1497e || this.f1498f != z || this.f1499g != z2) {
            this.f1497e = f;
            this.f1498f = z;
            this.f1499g = z2;
            m41511a((Rect) null);
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public final void m41511a(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f1495c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f1496d.set(rect);
        if (this.f1498f) {
            float b = RoundRectDrawableWithShadow.m41497b(this.f1497e, this.f1493a, this.f1499g);
            this.f1496d.inset((int) Math.ceil(RoundRectDrawableWithShadow.m41504a(this.f1497e, this.f1493a, this.f1499g)), (int) Math.ceil(b));
            this.f1495c.set(this.f1496d);
        }
    }

    /* renamed from: a */
    public void m41515a(float f) {
        if (f != this.f1493a) {
            this.f1493a = f;
            m41511a((Rect) null);
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public ColorStateList m41516a() {
        return this.f1500h;
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m41512a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }
}
