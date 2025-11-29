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
import androidx.annotation.RequiresApi;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.core.graphics.drawable.g */
/* loaded from: classes.dex */
public class WrappedDrawableApi14 extends Drawable implements Drawable.Callback, TintAwareDrawable, WrappedDrawable {

    /* renamed from: a */
    static final PorterDuff.Mode f4793a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    WrappedDrawableState f4794b;

    /* renamed from: c */
    Drawable f4795c;

    /* renamed from: d */
    private int f4796d;

    /* renamed from: e */
    private PorterDuff.Mode f4797e;

    /* renamed from: f */
    private boolean f4798f;

    /* renamed from: g */
    private boolean f4799g;

    /* renamed from: b */
    protected boolean mo39445b() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableApi14(@NonNull WrappedDrawableState iVar, @Nullable Resources resources) {
        this.f4794b = iVar;
        m39449a(resources);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableApi14(@Nullable Drawable drawable) {
        this.f4794b = m39446c();
        mo39448a(drawable);
    }

    /* renamed from: a */
    private void m39449a(@Nullable Resources resources) {
        WrappedDrawableState iVar = this.f4794b;
        if (iVar != null && iVar.f4803b != null) {
            mo39448a(this.f4794b.f4803b.newDrawable(resources));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f4795c.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f4795c.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4795c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f4795c.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        WrappedDrawableState iVar = this.f4794b;
        return changingConfigurations | (iVar != null ? iVar.getChangingConfigurations() : 0) | this.f4795c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f4795c.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f4795c.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f4795c.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4795c.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        WrappedDrawableState iVar;
        ColorStateList colorStateList = (!mo39445b() || (iVar = this.f4794b) == null) ? null : iVar.f4804c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f4795c.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@NonNull int[] iArr) {
        return m39447a(iArr) || this.f4795c.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public int[] getState() {
        return this.f4795c.getState();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f4795c.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.f4795c.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f4795c.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f4795c.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f4795c.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f4795c.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f4795c.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f4795c.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        return this.f4795c.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public void setAutoMirrored(boolean z) {
        this.f4795c.setAutoMirrored(z);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public boolean isAutoMirrored() {
        return this.f4795c.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        WrappedDrawableState iVar = this.f4794b;
        if (iVar == null || !iVar.m39442a()) {
            return null;
        }
        this.f4794b.f4802a = getChangingConfigurations();
        return this.f4794b;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f4799g && super.mutate() == this) {
            this.f4794b = m39446c();
            Drawable drawable = this.f4795c;
            if (drawable != null) {
                drawable.mutate();
            }
            WrappedDrawableState iVar = this.f4794b;
            if (iVar != null) {
                Drawable drawable2 = this.f4795c;
                iVar.f4803b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f4799g = true;
        }
        return this;
    }

    @NonNull
    /* renamed from: c */
    private WrappedDrawableState m39446c() {
        return new WrappedDrawableState(this.f4794b);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        return this.f4795c.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4794b.f4804c = colorStateList;
        m39447a(getState());
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f4794b.f4805d = mode;
        m39447a(getState());
    }

    /* renamed from: a */
    private boolean m39447a(int[] iArr) {
        if (!mo39445b()) {
            return false;
        }
        ColorStateList colorStateList = this.f4794b.f4804c;
        PorterDuff.Mode mode = this.f4794b.f4805d;
        if (colorStateList == null || mode == null) {
            this.f4798f = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f4798f && colorForState == this.f4796d && mode == this.f4797e)) {
                setColorFilter(colorForState, mode);
                this.f4796d = colorForState;
                this.f4797e = mode;
                this.f4798f = true;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    /* renamed from: a */
    public final Drawable mo39450a() {
        return this.f4795c;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    /* renamed from: a */
    public final void mo39448a(Drawable drawable) {
        Drawable drawable2 = this.f4795c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f4795c = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            WrappedDrawableState iVar = this.f4794b;
            if (iVar != null) {
                iVar.f4803b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }
}
