package android.support.p025v4.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.p025v4.graphics.drawable.WrappedDrawableApi14;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.graphics.drawable.h */
/* loaded from: classes.dex */
public class WrappedDrawableApi21 extends WrappedDrawableApi14 {

    /* renamed from: d */
    private static Method f2142d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableApi21(Drawable drawable) {
        super(drawable);
        m24170d();
    }

    WrappedDrawableApi21(WrappedDrawableApi14.AbstractC0364a aVar, Resources resources) {
        super(aVar, resources);
        m24170d();
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        this.f2133c.setHotspot(f, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.f2133c.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f2133c.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.f2133c.getDirtyBounds();
    }

    @Override // android.support.p025v4.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (mo24171c()) {
            super.setTintList(colorStateList);
        } else {
            this.f2133c.setTintList(colorStateList);
        }
    }

    @Override // android.support.p025v4.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (mo24171c()) {
            super.setTint(i);
        } else {
            this.f2133c.setTint(i);
        }
    }

    @Override // android.support.p025v4.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable, android.support.p025v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (mo24171c()) {
            super.setTintMode(mode);
        } else {
            this.f2133c.setTintMode(mode);
        }
    }

    @Override // android.support.p025v4.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.support.p025v4.graphics.drawable.WrappedDrawableApi14
    /* renamed from: c */
    protected boolean mo24171c() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f2133c;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        if (!(this.f2133c == null || (method = f2142d) == null)) {
            try {
                return ((Boolean) method.invoke(this.f2133c, new Object[0])).booleanValue();
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e);
            }
        }
        return false;
    }

    @Override // android.support.p025v4.graphics.drawable.WrappedDrawableApi14
    /* renamed from: b */
    WrappedDrawableApi14.AbstractC0364a mo24172b() {
        return new C0366a(this.f2132b, null);
    }

    /* compiled from: WrappedDrawableApi21.java */
    /* renamed from: android.support.v4.graphics.drawable.h$a */
    /* loaded from: classes.dex */
    private static class C0366a extends WrappedDrawableApi14.AbstractC0364a {
        C0366a(WrappedDrawableApi14.AbstractC0364a aVar, Resources resources) {
            super(aVar, resources);
        }

        @Override // android.support.p025v4.graphics.drawable.WrappedDrawableApi14.AbstractC0364a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new WrappedDrawableApi21(this, resources);
        }
    }

    /* renamed from: d */
    private void m24170d() {
        if (f2142d == null) {
            try {
                f2142d = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e);
            }
        }
    }
}
