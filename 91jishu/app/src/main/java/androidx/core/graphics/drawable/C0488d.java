package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.core.graphics.drawable.d */
/* loaded from: classes.dex */
public class C0488d extends Drawable implements Drawable.Callback, AbstractC0487c, AbstractC0486b {

    /* renamed from: a */
    static final PorterDuff.Mode f2825a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private int f2826b;

    /* renamed from: c */
    private PorterDuff.Mode f2827c;

    /* renamed from: d */
    private boolean f2828d;

    /* renamed from: e */
    C0490f f2829e;

    /* renamed from: f */
    private boolean f2830f;

    /* renamed from: g */
    Drawable f2831g;

    public C0488d(Drawable drawable) {
        this.f2829e = m24534d();
        mo24536a(drawable);
    }

    public C0488d(C0490f c0490f, Resources resources) {
        this.f2829e = c0490f;
        m24533e(resources);
    }

    /* renamed from: d */
    private C0490f m24534d() {
        return new C0490f(this.f2829e);
    }

    /* renamed from: e */
    private void m24533e(Resources resources) {
        Drawable.ConstantState constantState;
        C0490f c0490f = this.f2829e;
        if (c0490f == null || (constantState = c0490f.f2834b) == null) {
            return;
        }
        mo24536a(constantState.newDrawable(resources));
    }

    /* renamed from: f */
    private boolean m24532f(int[] iArr) {
        if (!mo24531c()) {
            return false;
        }
        C0490f c0490f = this.f2829e;
        ColorStateList colorStateList = c0490f.f2835c;
        PorterDuff.Mode mode = c0490f.f2836d;
        if (colorStateList == null || mode == null) {
            this.f2828d = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f2828d || colorForState != this.f2826b || mode != this.f2827c) {
                setColorFilter(colorForState, mode);
                this.f2826b = colorForState;
                this.f2827c = mode;
                this.f2828d = true;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.graphics.drawable.AbstractC0487c
    /* renamed from: a */
    public final void mo24536a(Drawable drawable) {
        Drawable drawable2 = this.f2831g;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2831g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            C0490f c0490f = this.f2829e;
            if (c0490f != null) {
                c0490f.f2834b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // androidx.core.graphics.drawable.AbstractC0487c
    /* renamed from: b */
    public final Drawable mo24535b() {
        return this.f2831g;
    }

    /* renamed from: c */
    protected boolean mo24531c() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f2831g.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        C0490f c0490f = this.f2829e;
        return changingConfigurations | (c0490f != null ? c0490f.getChangingConfigurations() : 0) | this.f2831g.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        C0490f c0490f = this.f2829e;
        if (c0490f == null || !c0490f.m24529a()) {
            return null;
        }
        this.f2829e.f2833a = getChangingConfigurations();
        return this.f2829e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f2831g.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2831g.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2831g.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f2831g.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f2831g.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f2831g.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f2831g.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f2831g.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f2831g.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f2831g.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0490f c0490f;
        ColorStateList colorStateList = (!mo24531c() || (c0490f = this.f2829e) == null) ? null : c0490f.f2835c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f2831g.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f2831g.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2830f && super.mutate() == this) {
            this.f2829e = m24534d();
            Drawable drawable = this.f2831g;
            if (drawable != null) {
                drawable.mutate();
            }
            C0490f c0490f = this.f2829e;
            if (c0490f != null) {
                Drawable drawable2 = this.f2831g;
                c0490f.f2834b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f2830f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2831g;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        return this.f2831g.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f2831g.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        this.f2831g.setAutoMirrored(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f2831g.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2831g.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f2831g.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f2831g.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return m24532f(iArr) || this.f2831g.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        this.f2829e.f2835c = colorStateList;
        m24532f(getState());
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2829e.f2836d = mode;
        m24532f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.f2831g.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
