package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class WrappedDrawableApi14 extends Drawable implements Drawable.Callback, WrappedDrawable, TintAwareDrawable {

    /* renamed from: a */
    public static final PorterDuff.Mode f3323a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public int f3324b;

    /* renamed from: c */
    public PorterDuff.Mode f3325c;

    /* renamed from: d */
    public boolean f3326d;

    /* renamed from: e */
    public WrappedDrawableState f3327e;

    /* renamed from: f */
    public boolean f3328f;

    /* renamed from: g */
    public Drawable f3329g;

    public WrappedDrawableApi14(@NonNull WrappedDrawableState wrappedDrawableState, @Nullable Resources resources) {
        this.f3327e = wrappedDrawableState;
        m39923a(resources);
    }

    /* renamed from: a */
    public final void m39923a(@Nullable Resources resources) {
        Drawable.ConstantState constantState;
        WrappedDrawableState wrappedDrawableState = this.f3327e;
        if (wrappedDrawableState != null && (constantState = wrappedDrawableState.f3332b) != null) {
            mo39922a(constantState.newDrawable(resources));
        }
    }

    /* renamed from: b */
    public boolean mo39919b() {
        return true;
    }

    @NonNull
    /* renamed from: c */
    public final WrappedDrawableState m39920c() {
        return new WrappedDrawableState(this.f3327e);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f3329g.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        WrappedDrawableState wrappedDrawableState = this.f3327e;
        return changingConfigurations | (wrappedDrawableState != null ? wrappedDrawableState.getChangingConfigurations() : 0) | this.f3329g.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        WrappedDrawableState wrappedDrawableState = this.f3327e;
        if (wrappedDrawableState == null || !wrappedDrawableState.m39917a()) {
            return null;
        }
        this.f3327e.f3331a = getChangingConfigurations();
        return this.f3327e;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f3329g.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3329g.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3329g.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return DrawableCompat.m39957e(this.f3329g);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f3329g.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f3329g.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f3329g.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        return this.f3329g.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public int[] getState() {
        return this.f3329g.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f3329g.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return DrawableCompat.m39956f(this.f3329g);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        WrappedDrawableState wrappedDrawableState;
        ColorStateList colorStateList = (!mo39919b() || (wrappedDrawableState = this.f3327e) == null) ? null : wrappedDrawableState.f3333c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f3329g.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f3329g.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f3328f && super.mutate() == this) {
            this.f3327e = m39920c();
            Drawable drawable = this.f3329g;
            if (drawable != null) {
                drawable.mutate();
            }
            WrappedDrawableState wrappedDrawableState = this.f3327e;
            if (wrappedDrawableState != null) {
                Drawable drawable2 = this.f3329g;
                wrappedDrawableState.f3332b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f3328f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3329g;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return DrawableCompat.m39968a(this.f3329g, i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        return this.f3329g.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f3329g.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        DrawableCompat.m39962a(this.f3329g, z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f3329g.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3329g.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f3329g.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f3329g.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@NonNull int[] iArr) {
        return m39921a(iArr) || this.f3329g.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3327e.f3333c = colorStateList;
        m39921a(getState());
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f3327e.f3334d = mode;
        m39921a(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.f3329g.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        unscheduleSelf(runnable);
    }

    /* renamed from: a */
    public final boolean m39921a(int[] iArr) {
        if (!mo39919b()) {
            return false;
        }
        WrappedDrawableState wrappedDrawableState = this.f3327e;
        ColorStateList colorStateList = wrappedDrawableState.f3333c;
        PorterDuff.Mode mode = wrappedDrawableState.f3334d;
        if (colorStateList == null || mode == null) {
            this.f3326d = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f3326d && colorForState == this.f3324b && mode == this.f3325c)) {
                setColorFilter(colorForState, mode);
                this.f3324b = colorForState;
                this.f3325c = mode;
                this.f3326d = true;
                return true;
            }
        }
        return false;
    }

    public WrappedDrawableApi14(@Nullable Drawable drawable) {
        this.f3327e = m39920c();
        mo39922a(drawable);
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    /* renamed from: a */
    public final Drawable mo39924a() {
        return this.f3329g;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    /* renamed from: a */
    public final void mo39922a(Drawable drawable) {
        Drawable drawable2 = this.f3329g;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3329g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            WrappedDrawableState wrappedDrawableState = this.f3327e;
            if (wrappedDrawableState != null) {
                wrappedDrawableState.f3332b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }
}
