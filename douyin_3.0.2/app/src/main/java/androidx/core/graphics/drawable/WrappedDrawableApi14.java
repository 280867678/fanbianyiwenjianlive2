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
    static final PorterDuff.Mode f3432a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    WrappedDrawableState f3433b;

    /* renamed from: c */
    Drawable f3434c;

    /* renamed from: d */
    private int f3435d;

    /* renamed from: e */
    private PorterDuff.Mode f3436e;

    /* renamed from: f */
    private boolean f3437f;

    /* renamed from: g */
    private boolean f3438g;

    /* renamed from: b */
    protected boolean mo35646b() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableApi14(@NonNull WrappedDrawableState iVar, @Nullable Resources resources) {
        this.f3433b = iVar;
        m35650a(resources);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableApi14(@Nullable Drawable drawable) {
        this.f3433b = m35647c();
        mo35649a(drawable);
    }

    /* renamed from: a */
    private void m35650a(@Nullable Resources resources) {
        WrappedDrawableState iVar = this.f3433b;
        if (iVar != null && iVar.f3442b != null) {
            mo35649a(this.f3433b.f3442b.newDrawable(resources));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f3434c.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f3434c.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3434c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f3434c.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        WrappedDrawableState iVar = this.f3433b;
        return changingConfigurations | (iVar != null ? iVar.getChangingConfigurations() : 0) | this.f3434c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f3434c.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f3434c.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f3434c.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3434c.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        WrappedDrawableState iVar;
        ColorStateList colorStateList = (!mo35646b() || (iVar = this.f3433b) == null) ? null : iVar.f3443c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f3434c.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@NonNull int[] iArr) {
        return m35648a(iArr) || this.f3434c.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public int[] getState() {
        return this.f3434c.getState();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f3434c.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.f3434c.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f3434c.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f3434c.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3434c.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3434c.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f3434c.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f3434c.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        return this.f3434c.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public void setAutoMirrored(boolean z) {
        this.f3434c.setAutoMirrored(z);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public boolean isAutoMirrored() {
        return this.f3434c.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        WrappedDrawableState iVar = this.f3433b;
        if (iVar == null || !iVar.m35643a()) {
            return null;
        }
        this.f3433b.f3441a = getChangingConfigurations();
        return this.f3433b;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f3438g && super.mutate() == this) {
            this.f3433b = m35647c();
            Drawable drawable = this.f3434c;
            if (drawable != null) {
                drawable.mutate();
            }
            WrappedDrawableState iVar = this.f3433b;
            if (iVar != null) {
                Drawable drawable2 = this.f3434c;
                iVar.f3442b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f3438g = true;
        }
        return this;
    }

    @NonNull
    /* renamed from: c */
    private WrappedDrawableState m35647c() {
        return new WrappedDrawableState(this.f3433b);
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
        return this.f3434c.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3433b.f3443c = colorStateList;
        m35648a(getState());
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f3433b.f3444d = mode;
        m35648a(getState());
    }

    /* renamed from: a */
    private boolean m35648a(int[] iArr) {
        if (!mo35646b()) {
            return false;
        }
        ColorStateList colorStateList = this.f3433b.f3443c;
        PorterDuff.Mode mode = this.f3433b.f3444d;
        if (colorStateList == null || mode == null) {
            this.f3437f = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f3437f && colorForState == this.f3435d && mode == this.f3436e)) {
                setColorFilter(colorForState, mode);
                this.f3435d = colorForState;
                this.f3436e = mode;
                this.f3437f = true;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    /* renamed from: a */
    public final Drawable mo35651a() {
        return this.f3434c;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    /* renamed from: a */
    public final void mo35649a(Drawable drawable) {
        Drawable drawable2 = this.f3434c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3434c = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            WrappedDrawableState iVar = this.f3433b;
            if (iVar != null) {
                iVar.f3442b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }
}
