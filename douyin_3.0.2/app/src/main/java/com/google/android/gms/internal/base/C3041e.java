package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.recyclerview.widget.ItemTouchHelper;

/* renamed from: com.google.android.gms.internal.base.e */
/* loaded from: classes.dex */
public final class C3041e extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    private int f19874a;

    /* renamed from: b */
    private long f19875b;

    /* renamed from: c */
    private int f19876c;

    /* renamed from: d */
    private int f19877d;

    /* renamed from: e */
    private int f19878e;

    /* renamed from: f */
    private int f19879f;

    /* renamed from: g */
    private int f19880g;

    /* renamed from: h */
    private boolean f19881h;

    /* renamed from: i */
    private boolean f19882i;

    /* renamed from: j */
    private C3045i f19883j;

    /* renamed from: k */
    private Drawable f19884k;

    /* renamed from: l */
    private Drawable f19885l;

    /* renamed from: m */
    private boolean f19886m;

    /* renamed from: n */
    private boolean f19887n;

    /* renamed from: o */
    private boolean f19888o;

    /* renamed from: p */
    private int f19889p;

    public C3041e(Drawable drawable, Drawable drawable2) {
        this(null);
        drawable = drawable == null ? C3043g.f19890a : drawable;
        this.f19884k = drawable;
        drawable.setCallback(this);
        C3045i iVar = this.f19883j;
        iVar.f19893b = drawable.getChangingConfigurations() | iVar.f19893b;
        drawable2 = drawable2 == null ? C3043g.f19890a : drawable2;
        this.f19885l = drawable2;
        drawable2.setCallback(this);
        C3045i iVar2 = this.f19883j;
        iVar2.f19893b = drawable2.getChangingConfigurations() | iVar2.f19893b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3041e(C3045i iVar) {
        this.f19874a = 0;
        this.f19878e = 255;
        this.f19880g = 0;
        this.f19881h = true;
        this.f19883j = new C3045i(iVar);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f19883j.f19892a | this.f19883j.f19893b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f19880g == this.f19878e) {
            this.f19880g = i;
        }
        this.f19878e = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f19884k.setColorFilter(colorFilter);
        this.f19885l.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f19884k.getIntrinsicWidth(), this.f19885l.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f19884k.getIntrinsicHeight(), this.f19885l.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect rect) {
        this.f19884k.setBounds(rect);
        this.f19885l.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!m18243b()) {
            return null;
        }
        this.f19883j.f19892a = getChangingConfigurations();
        return this.f19883j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (!this.f19888o) {
            this.f19889p = Drawable.resolveOpacity(this.f19884k.getOpacity(), this.f19885l.getOpacity());
            this.f19888o = true;
        }
        return this.f19889p;
    }

    /* renamed from: b */
    private final boolean m18243b() {
        if (!this.f19886m) {
            this.f19887n = (this.f19884k.getConstantState() == null || this.f19885l.getConstantState() == null) ? false : true;
            this.f19886m = true;
        }
        return this.f19887n;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f19882i && super.mutate() == this) {
            if (m18243b()) {
                this.f19884k.mutate();
                this.f19885l.mutate();
                this.f19882i = true;
            } else {
                throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
            }
        }
        return this;
    }

    /* renamed from: a */
    public final Drawable m18245a() {
        return this.f19885l;
    }

    /* renamed from: a */
    public final void m18244a(int i) {
        this.f19876c = 0;
        this.f19877d = this.f19878e;
        this.f19880g = 0;
        this.f19879f = ItemTouchHelper.AbstractC0891a.f6705b;
        this.f19874a = 1;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = true;
        switch (this.f19874a) {
            case 1:
                this.f19875b = SystemClock.uptimeMillis();
                this.f19874a = 2;
                z = false;
                break;
            case 2:
                if (this.f19875b >= 0) {
                    float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.f19875b)) / this.f19879f;
                    if (uptimeMillis < 1.0f) {
                        z = false;
                    }
                    if (z) {
                        this.f19874a = 0;
                    }
                    this.f19880g = (int) ((this.f19877d * Math.min(uptimeMillis, 1.0f)) + 0.0f);
                    break;
                }
                break;
        }
        int i = this.f19880g;
        boolean z2 = this.f19881h;
        Drawable drawable = this.f19884k;
        Drawable drawable2 = this.f19885l;
        if (z) {
            if (!z2 || i == 0) {
                drawable.draw(canvas);
            }
            int i2 = this.f19878e;
            if (i == i2) {
                drawable2.setAlpha(i2);
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        if (z2) {
            drawable.setAlpha(this.f19878e - i);
        }
        drawable.draw(canvas);
        if (z2) {
            drawable.setAlpha(this.f19878e);
        }
        if (i > 0) {
            drawable2.setAlpha(i);
            drawable2.draw(canvas);
            drawable2.setAlpha(this.f19878e);
        }
        invalidateSelf();
    }
}
