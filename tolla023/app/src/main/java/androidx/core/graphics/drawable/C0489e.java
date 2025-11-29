package androidx.core.graphics.drawable;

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
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.core.graphics.drawable.e */
/* loaded from: classes.dex */
public class C0489e extends C0488d {

    /* renamed from: h */
    private static Method f2832h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0489e(Drawable drawable) {
        super(drawable);
        m25565g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0489e(C0490f c0490f, Resources resources) {
        super(c0490f, resources);
        m25565g();
    }

    /* renamed from: g */
    private void m25565g() {
        if (f2832h == null) {
            try {
                f2832h = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e);
            }
        }
    }

    @Override // androidx.core.graphics.drawable.C0488d
    /* renamed from: c */
    protected boolean mo25566c() {
        if (Build.VERSION.SDK_INT == 21) {
            Drawable drawable = this.f2831g;
            return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.f2831g.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f2831g.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        Drawable drawable = this.f2831g;
        if (drawable != null && (method = f2832h) != null) {
            try {
                return ((Boolean) method.invoke(drawable, new Object[0])).booleanValue();
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e);
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        this.f2831g.setHotspot(f, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.f2831g.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.core.graphics.drawable.C0488d, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (super.setState(iArr)) {
            invalidateSelf();
            return true;
        }
        return false;
    }

    @Override // androidx.core.graphics.drawable.C0488d, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        if (mo25566c()) {
            super.setTint(i);
        } else {
            this.f2831g.setTint(i);
        }
    }

    @Override // androidx.core.graphics.drawable.C0488d, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        if (mo25566c()) {
            super.setTintList(colorStateList);
        } else {
            this.f2831g.setTintList(colorStateList);
        }
    }

    @Override // androidx.core.graphics.drawable.C0488d, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        if (mo25566c()) {
            super.setTintMode(mode);
        } else {
            this.f2831g.setTintMode(mode);
        }
    }
}
