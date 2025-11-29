package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.recyclerview.widget.ItemTouchHelper;

/* renamed from: com.google.android.gms.internal.base.e */
/* loaded from: classes.dex */
public final class C3404e extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    private int f21900a;

    /* renamed from: b */
    private long f21901b;

    /* renamed from: c */
    private int f21902c;

    /* renamed from: d */
    private int f21903d;

    /* renamed from: e */
    private int f21904e;

    /* renamed from: f */
    private int f21905f;

    /* renamed from: g */
    private int f21906g;

    /* renamed from: h */
    private boolean f21907h;

    /* renamed from: i */
    private boolean f21908i;

    /* renamed from: j */
    private C3408i f21909j;

    /* renamed from: k */
    private Drawable f21910k;

    /* renamed from: l */
    private Drawable f21911l;

    /* renamed from: m */
    private boolean f21912m;

    /* renamed from: n */
    private boolean f21913n;

    /* renamed from: o */
    private boolean f21914o;

    /* renamed from: p */
    private int f21915p;

    public C3404e(Drawable drawable, Drawable drawable2) {
        this(null);
        drawable = drawable == null ? C3406g.f21916a : drawable;
        this.f21910k = drawable;
        drawable.setCallback(this);
        C3408i iVar = this.f21909j;
        iVar.f21919b = drawable.getChangingConfigurations() | iVar.f21919b;
        drawable2 = drawable2 == null ? C3406g.f21916a : drawable2;
        this.f21911l = drawable2;
        drawable2.setCallback(this);
        C3408i iVar2 = this.f21909j;
        iVar2.f21919b = drawable2.getChangingConfigurations() | iVar2.f21919b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3404e(C3408i iVar) {
        this.f21900a = 0;
        this.f21904e = 255;
        this.f21906g = 0;
        this.f21907h = true;
        this.f21909j = new C3408i(iVar);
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
        return super.getChangingConfigurations() | this.f21909j.f21918a | this.f21909j.f21919b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f21906g == this.f21904e) {
            this.f21906g = i;
        }
        this.f21904e = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f21910k.setColorFilter(colorFilter);
        this.f21911l.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f21910k.getIntrinsicWidth(), this.f21911l.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f21910k.getIntrinsicHeight(), this.f21911l.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect rect) {
        this.f21910k.setBounds(rect);
        this.f21911l.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!m20828b()) {
            return null;
        }
        this.f21909j.f21918a = getChangingConfigurations();
        return this.f21909j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (!this.f21914o) {
            this.f21915p = Drawable.resolveOpacity(this.f21910k.getOpacity(), this.f21911l.getOpacity());
            this.f21914o = true;
        }
        return this.f21915p;
    }

    /* renamed from: b */
    private final boolean m20828b() {
        if (!this.f21912m) {
            this.f21913n = (this.f21910k.getConstantState() == null || this.f21911l.getConstantState() == null) ? false : true;
            this.f21912m = true;
        }
        return this.f21913n;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f21908i && super.mutate() == this) {
            if (m20828b()) {
                this.f21910k.mutate();
                this.f21911l.mutate();
                this.f21908i = true;
            } else {
                throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
            }
        }
        return this;
    }

    /* renamed from: a */
    public final Drawable m20830a() {
        return this.f21911l;
    }

    /* renamed from: a */
    public final void m20829a(int i) {
        this.f21902c = 0;
        this.f21903d = this.f21904e;
        this.f21906g = 0;
        this.f21905f = ItemTouchHelper.AbstractC1034a.f7994b;
        this.f21900a = 1;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = true;
        switch (this.f21900a) {
            case 1:
                this.f21901b = SystemClock.uptimeMillis();
                this.f21900a = 2;
                z = false;
                break;
            case 2:
                if (this.f21901b >= 0) {
                    float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.f21901b)) / this.f21905f;
                    if (uptimeMillis < 1.0f) {
                        z = false;
                    }
                    if (z) {
                        this.f21900a = 0;
                    }
                    this.f21906g = (int) ((this.f21903d * Math.min(uptimeMillis, 1.0f)) + 0.0f);
                    break;
                }
                break;
        }
        int i = this.f21906g;
        boolean z2 = this.f21907h;
        Drawable drawable = this.f21910k;
        Drawable drawable2 = this.f21911l;
        if (z) {
            if (!z2 || i == 0) {
                drawable.draw(canvas);
            }
            int i2 = this.f21904e;
            if (i == i2) {
                drawable2.setAlpha(i2);
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        if (z2) {
            drawable.setAlpha(this.f21904e - i);
        }
        drawable.draw(canvas);
        if (z2) {
            drawable.setAlpha(this.f21904e);
        }
        if (i > 0) {
            drawable2.setAlpha(i);
            drawable2.draw(canvas);
            drawable2.setAlpha(this.f21904e);
        }
        invalidateSelf();
    }
}
