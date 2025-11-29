package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.recyclerview.widget.m;

/* loaded from: classes.dex */
public final class e extends Drawable implements Drawable.Callback {
    private boolean A0;
    private boolean B0;
    private boolean C0;
    private int D0;
    private int o0;
    private long p0;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private int u0;
    private boolean v0;
    private boolean w0;
    private i x0;
    private Drawable y0;
    private Drawable z0;

    public e(Drawable drawable, Drawable drawable2) {
        this(null);
        drawable = drawable == null ? g.f6158a : drawable;
        this.y0 = drawable;
        drawable.setCallback(this);
        i iVar = this.x0;
        iVar.f6161b = drawable.getChangingConfigurations() | iVar.f6161b;
        drawable2 = drawable2 == null ? g.f6158a : drawable2;
        this.z0 = drawable2;
        drawable2.setCallback(this);
        i iVar2 = this.x0;
        iVar2.f6161b = drawable2.getChangingConfigurations() | iVar2.f6161b;
    }

    private final boolean b() {
        if (!this.A0) {
            this.B0 = (this.y0.getConstantState() == null || this.z0.getConstantState() == null) ? false : true;
            this.A0 = true;
        }
        return this.B0;
    }

    public final Drawable a() {
        return this.z0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i = this.o0;
        boolean z = true;
        if (i == 1) {
            this.p0 = SystemClock.uptimeMillis();
            this.o0 = 2;
            z = false;
        } else if (i == 2 && this.p0 >= 0) {
            float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.p0)) / this.t0;
            if (uptimeMillis < 1.0f) {
                z = false;
            }
            if (z) {
                this.o0 = 0;
            }
            this.u0 = (int) ((this.r0 * Math.min(uptimeMillis, 1.0f)) + 0.0f);
        }
        int i2 = this.u0;
        boolean z2 = this.v0;
        Drawable drawable = this.y0;
        Drawable drawable2 = this.z0;
        if (z) {
            if (!z2 || i2 == 0) {
                drawable.draw(canvas);
            }
            int i3 = this.s0;
            if (i2 == i3) {
                drawable2.setAlpha(i3);
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        if (z2) {
            drawable.setAlpha(this.s0 - i2);
        }
        drawable.draw(canvas);
        if (z2) {
            drawable.setAlpha(this.s0);
        }
        if (i2 > 0) {
            drawable2.setAlpha(i2);
            drawable2.draw(canvas);
            drawable2.setAlpha(this.s0);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        i iVar = this.x0;
        return changingConfigurations | iVar.f6160a | iVar.f6161b;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!b()) {
            return null;
        }
        this.x0.f6160a = getChangingConfigurations();
        return this.x0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.y0.getIntrinsicHeight(), this.z0.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.y0.getIntrinsicWidth(), this.z0.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (!this.C0) {
            this.D0 = Drawable.resolveOpacity(this.y0.getOpacity(), this.z0.getOpacity());
            this.C0 = true;
        }
        return this.D0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.w0 && super.mutate() == this) {
            if (b()) {
                this.y0.mutate();
                this.z0.mutate();
                this.w0 = true;
            } else {
                throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
            }
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect rect) {
        this.y0.setBounds(rect);
        this.z0.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.u0 == this.s0) {
            this.u0 = i;
        }
        this.s0 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.y0.setColorFilter(colorFilter);
        this.z0.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void a(int i) {
        this.q0 = 0;
        this.r0 = this.s0;
        this.u0 = 0;
        this.t0 = m.f.f1745c;
        this.o0 = 1;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(i iVar) {
        this.o0 = 0;
        this.s0 = 255;
        this.u0 = 0;
        this.v0 = true;
        this.x0 = new i(iVar);
    }
}
