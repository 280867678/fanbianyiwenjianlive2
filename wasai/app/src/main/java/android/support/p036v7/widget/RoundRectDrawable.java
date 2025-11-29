package android.support.p036v7.widget;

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

/* renamed from: android.support.v7.widget.bd */
/* loaded from: classes.dex */
class RoundRectDrawable extends Drawable {

    /* renamed from: a */
    private float f4028a;

    /* renamed from: e */
    private float f4032e;

    /* renamed from: h */
    private ColorStateList f4035h;

    /* renamed from: i */
    private PorterDuffColorFilter f4036i;

    /* renamed from: j */
    private ColorStateList f4037j;

    /* renamed from: f */
    private boolean f4033f = false;

    /* renamed from: g */
    private boolean f4034g = true;

    /* renamed from: k */
    private PorterDuff.Mode f4038k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private final Paint f4029b = new Paint(5);

    /* renamed from: c */
    private final RectF f4030c = new RectF();

    /* renamed from: d */
    private final Rect f4031d = new Rect();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RoundRectDrawable(ColorStateList colorStateList, float f) {
        this.f4028a = f;
        m22120b(colorStateList);
    }

    /* renamed from: b */
    private void m22120b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f4035h = colorStateList;
        this.f4029b.setColor(this.f4035h.getColorForState(getState(), this.f4035h.getDefaultColor()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22125a(float f, boolean z, boolean z2) {
        if (f != this.f4032e || this.f4033f != z || this.f4034g != z2) {
            this.f4032e = f;
            this.f4033f = z;
            this.f4034g = z2;
            m22122a((Rect) null);
            invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m22127a() {
        return this.f4032e;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f4029b;
        if (this.f4036i == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f4036i);
            z = true;
        }
        RectF rectF = this.f4030c;
        float f = this.f4028a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    /* renamed from: a */
    private void m22122a(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f4030c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f4031d.set(rect);
        if (this.f4033f) {
            float a = RoundRectDrawableWithShadow.m22115a(this.f4032e, this.f4028a, this.f4034g);
            this.f4031d.inset((int) Math.ceil(RoundRectDrawableWithShadow.m22108b(this.f4032e, this.f4028a, this.f4034g)), (int) Math.ceil(a));
            this.f4030c.set(this.f4031d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m22122a(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f4031d, this.f4028a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22126a(float f) {
        if (f != this.f4028a) {
            this.f4028a = f;
            m22122a((Rect) null);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f4029b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4029b.setColorFilter(colorFilter);
    }

    /* renamed from: b */
    public float m22121b() {
        return this.f4028a;
    }

    /* renamed from: a */
    public void m22124a(ColorStateList colorStateList) {
        m22120b(colorStateList);
        invalidateSelf();
    }

    /* renamed from: c */
    public ColorStateList m22119c() {
        return this.f4035h;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4037j = colorStateList;
        this.f4036i = m22123a(this.f4037j, this.f4038k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f4038k = mode;
        this.f4036i = m22123a(this.f4037j, this.f4038k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f4035h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f4029b.getColor();
        if (z) {
            this.f4029b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f4037j;
        if (colorStateList2 == null || (mode = this.f4038k) == null) {
            return z;
        }
        this.f4036i = m22123a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f4037j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f4035h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* renamed from: a */
    private PorterDuffColorFilter m22123a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }
}
