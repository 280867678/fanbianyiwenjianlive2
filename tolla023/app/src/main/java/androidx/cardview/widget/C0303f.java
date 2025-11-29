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

/* renamed from: androidx.cardview.widget.f */
/* loaded from: classes.dex */
class C0303f extends Drawable {

    /* renamed from: a */
    private float f1355a;

    /* renamed from: e */
    private float f1359e;

    /* renamed from: h */
    private ColorStateList f1362h;

    /* renamed from: i */
    private PorterDuffColorFilter f1363i;

    /* renamed from: j */
    private ColorStateList f1364j;

    /* renamed from: f */
    private boolean f1360f = false;

    /* renamed from: g */
    private boolean f1361g = true;

    /* renamed from: k */
    private PorterDuff.Mode f1365k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private final Paint f1356b = new Paint(5);

    /* renamed from: c */
    private final RectF f1357c = new RectF();

    /* renamed from: d */
    private final Rect f1358d = new Rect();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0303f(ColorStateList colorStateList, float f) {
        this.f1355a = f;
        m26440e(colorStateList);
    }

    /* renamed from: a */
    private PorterDuffColorFilter m26444a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: e */
    private void m26440e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f1362h = colorStateList;
        this.f1356b.setColor(colorStateList.getColorForState(getState(), this.f1362h.getDefaultColor()));
    }

    /* renamed from: i */
    private void m26436i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f1357c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f1358d.set(rect);
        if (this.f1360f) {
            float m26432d = C0304g.m26432d(this.f1359e, this.f1355a, this.f1361g);
            this.f1358d.inset((int) Math.ceil(C0304g.m26433c(this.f1359e, this.f1355a, this.f1361g)), (int) Math.ceil(m26432d));
            this.f1357c.set(this.f1358d);
        }
    }

    /* renamed from: b */
    public ColorStateList m26443b() {
        return this.f1362h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m26442c() {
        return this.f1359e;
    }

    /* renamed from: d */
    public float m26441d() {
        return this.f1355a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.f1356b;
        if (this.f1363i == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f1363i);
            z = true;
        }
        RectF rectF = this.f1357c;
        float f = this.f1355a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    /* renamed from: f */
    public void m26439f(ColorStateList colorStateList) {
        m26440e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m26438g(float f, boolean z, boolean z2) {
        if (f == this.f1359e && this.f1360f == z && this.f1361g == z2) {
            return;
        }
        this.f1359e = f;
        this.f1360f = z;
        this.f1361g = z2;
        m26436i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f1358d, this.f1355a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m26437h(float f) {
        if (f == this.f1355a) {
            return;
        }
        this.f1355a = f;
        m26436i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f1364j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f1362h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m26436i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f1362h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.f1356b.getColor();
        if (z) {
            this.f1356b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f1364j;
        if (colorStateList2 == null || (mode = this.f1365k) == null) {
            return z;
        }
        this.f1363i = m26444a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1356b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1356b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1364j = colorStateList;
        this.f1363i = m26444a(colorStateList, this.f1365k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f1365k = mode;
        this.f1363i = m26444a(this.f1364j, mode);
        invalidateSelf();
    }
}
