package com.gg.ssp.net.x.e;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* compiled from: AsyncDrawable */
public final class a extends Drawable {
    private final WeakReference<f> a;
    private Drawable b;

    public a(f fVar, Drawable drawable) {
        if (fVar != null) {
            this.b = drawable;
            while (true) {
                Drawable drawable2 = this.b;
                if (drawable2 instanceof a) {
                    this.b = ((a) drawable2).b;
                } else {
                    this.a = new WeakReference<>(fVar);
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("imageLoader may not be null");
        }
    }

    public f a() {
        return this.a.get();
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    public void setAlpha(int i) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    public int getOpacity() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return -3;
        }
        return drawable.getOpacity();
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setBounds(i, i2, i3, i4);
        }
    }

    public void setBounds(Rect rect) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public void setChangingConfigurations(int i) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setChangingConfigurations(i);
        }
    }

    public int getChangingConfigurations() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return 0;
        }
        return drawable.getChangingConfigurations();
    }

    public void setDither(boolean z) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setDither(z);
        }
    }

    public void setFilterBitmap(boolean z) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setFilterBitmap(z);
        }
    }

    public void invalidateSelf() {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.invalidateSelf();
        }
    }

    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        }
    }

    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        }
    }

    public void setColorFilter(int i, PorterDuff.Mode mode) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setColorFilter(i, mode);
        }
    }

    public void clearColorFilter() {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.clearColorFilter();
        }
    }

    public boolean isStateful() {
        Drawable drawable = this.b;
        return drawable != null && drawable.isStateful();
    }

    public boolean setState(int[] iArr) {
        Drawable drawable = this.b;
        return drawable != null && drawable.setState(iArr);
    }

    public int[] getState() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return null;
        }
        return drawable.getState();
    }

    public Drawable getCurrent() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return null;
        }
        return drawable.getCurrent();
    }

    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.b;
        return drawable != null && drawable.setVisible(z, z2);
    }

    public Region getTransparentRegion() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return null;
        }
        return drawable.getTransparentRegion();
    }

    public int getIntrinsicWidth() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return 0;
        }
        return drawable.getIntrinsicWidth();
    }

    public int getIntrinsicHeight() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return 0;
        }
        return drawable.getIntrinsicHeight();
    }

    public int getMinimumWidth() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return 0;
        }
        return drawable.getMinimumWidth();
    }

    public int getMinimumHeight() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return 0;
        }
        return drawable.getMinimumHeight();
    }

    public boolean getPadding(Rect rect) {
        Drawable drawable = this.b;
        return drawable != null && drawable.getPadding(rect);
    }

    public Drawable mutate() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return null;
        }
        return drawable.mutate();
    }

    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return null;
        }
        return drawable.getConstantState();
    }

    /* access modifiers changed from: protected */
    @Override // java.lang.Object
    public void finalize() {
        super.finalize();
        f a2 = a();
        if (a2 != null) {
            a2.cancel();
        }
    }
}
