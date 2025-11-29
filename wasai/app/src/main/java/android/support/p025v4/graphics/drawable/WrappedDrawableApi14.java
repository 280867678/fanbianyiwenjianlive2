package android.support.p025v4.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.graphics.drawable.g */
/* loaded from: classes.dex */
public class WrappedDrawableApi14 extends Drawable implements Drawable.Callback, TintAwareDrawable, WrappedDrawable {

    /* renamed from: a */
    static final PorterDuff.Mode f2131a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    AbstractC0364a f2132b;

    /* renamed from: c */
    Drawable f2133c;

    /* renamed from: d */
    private int f2134d;

    /* renamed from: e */
    private PorterDuff.Mode f2135e;

    /* renamed from: f */
    private boolean f2136f;

    /* renamed from: g */
    private boolean f2137g;

    /* renamed from: c */
    protected boolean mo24171c() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableApi14(AbstractC0364a aVar, Resources resources) {
        this.f2132b = aVar;
        m24176a(resources);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableApi14(Drawable drawable) {
        this.f2132b = mo24172b();
        mo24175a(drawable);
    }

    /* renamed from: a */
    private void m24176a(Resources resources) {
        AbstractC0364a aVar = this.f2132b;
        if (aVar != null && aVar.f2139b != null) {
            mo24175a(this.f2132b.f2139b.newDrawable(resources));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f2133c.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f2133c.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2133c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f2133c.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        AbstractC0364a aVar = this.f2132b;
        return changingConfigurations | (aVar != null ? aVar.getChangingConfigurations() : 0) | this.f2133c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f2133c.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f2133c.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f2133c.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2133c.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        AbstractC0364a aVar;
        ColorStateList colorStateList = (!mo24171c() || (aVar = this.f2132b) == null) ? null : aVar.f2140c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f2133c.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return m24174a(iArr) || this.f2133c.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f2133c.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f2133c.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.f2133c.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f2133c.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f2133c.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2133c.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2133c.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f2133c.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f2133c.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f2133c.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        this.f2133c.setAutoMirrored(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f2133c.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        AbstractC0364a aVar = this.f2132b;
        if (aVar == null || !aVar.m24173a()) {
            return null;
        }
        this.f2132b.f2138a = getChangingConfigurations();
        return this.f2132b;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2137g && super.mutate() == this) {
            this.f2132b = mo24172b();
            Drawable drawable = this.f2133c;
            if (drawable != null) {
                drawable.mutate();
            }
            AbstractC0364a aVar = this.f2132b;
            if (aVar != null) {
                Drawable drawable2 = this.f2133c;
                aVar.f2139b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f2137g = true;
        }
        return this;
    }

    /* renamed from: b */
    AbstractC0364a mo24172b() {
        return new C0365b(this.f2132b, null);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        return this.f2133c.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f2132b.f2140c = colorStateList;
        m24174a(getState());
    }

    @Override // android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2132b.f2141d = mode;
        m24174a(getState());
    }

    /* renamed from: a */
    private boolean m24174a(int[] iArr) {
        if (!mo24171c()) {
            return false;
        }
        ColorStateList colorStateList = this.f2132b.f2140c;
        PorterDuff.Mode mode = this.f2132b.f2141d;
        if (colorStateList == null || mode == null) {
            this.f2136f = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f2136f && colorForState == this.f2134d && mode == this.f2135e)) {
                setColorFilter(colorForState, mode);
                this.f2134d = colorForState;
                this.f2135e = mode;
                this.f2136f = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.support.p025v4.graphics.drawable.WrappedDrawable
    /* renamed from: a */
    public final Drawable mo24177a() {
        return this.f2133c;
    }

    @Override // android.support.p025v4.graphics.drawable.WrappedDrawable
    /* renamed from: a */
    public final void mo24175a(Drawable drawable) {
        Drawable drawable2 = this.f2133c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2133c = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            AbstractC0364a aVar = this.f2132b;
            if (aVar != null) {
                aVar.f2139b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: WrappedDrawableApi14.java */
    /* renamed from: android.support.v4.graphics.drawable.g$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0364a extends Drawable.ConstantState {

        /* renamed from: a */
        int f2138a;

        /* renamed from: b */
        Drawable.ConstantState f2139b;

        /* renamed from: c */
        ColorStateList f2140c;

        /* renamed from: d */
        PorterDuff.Mode f2141d;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public abstract Drawable newDrawable(Resources resources);

        /* JADX INFO: Access modifiers changed from: package-private */
        public AbstractC0364a(AbstractC0364a aVar, Resources resources) {
            this.f2140c = null;
            this.f2141d = WrappedDrawableApi14.f2131a;
            if (aVar != null) {
                this.f2138a = aVar.f2138a;
                this.f2139b = aVar.f2139b;
                this.f2140c = aVar.f2140c;
                this.f2141d = aVar.f2141d;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return newDrawable(null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            int i = this.f2138a;
            Drawable.ConstantState constantState = this.f2139b;
            return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
        }

        /* renamed from: a */
        boolean m24173a() {
            return this.f2139b != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WrappedDrawableApi14.java */
    /* renamed from: android.support.v4.graphics.drawable.g$b */
    /* loaded from: classes.dex */
    public static class C0365b extends AbstractC0364a {
        C0365b(AbstractC0364a aVar, Resources resources) {
            super(aVar, resources);
        }

        @Override // android.support.p025v4.graphics.drawable.WrappedDrawableApi14.AbstractC0364a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new WrappedDrawableApi14(this, resources);
        }
    }
}
