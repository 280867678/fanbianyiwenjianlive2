package com.bumptech.glide.request.p155a;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.request.a.i */
/* loaded from: classes.dex */
public class FixedSizeDrawable extends Drawable {

    /* renamed from: a */
    private final Matrix f14193a;

    /* renamed from: b */
    private final RectF f14194b;

    /* renamed from: c */
    private final RectF f14195c;

    /* renamed from: d */
    private Drawable f14196d;

    /* renamed from: e */
    private C2250a f14197e;

    /* renamed from: f */
    private boolean f14198f;

    public FixedSizeDrawable(Drawable drawable, int i, int i2) {
        this(new C2250a(drawable.getConstantState(), i, i2), drawable);
    }

    FixedSizeDrawable(C2250a aVar, Drawable drawable) {
        this.f14197e = (C2250a) C2280k.m27322a(aVar);
        this.f14196d = (Drawable) C2280k.m27322a(drawable);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f14193a = new Matrix();
        this.f14194b = new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f14195c = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.f14195c.set(i, i2, i3, i4);
        m27515a();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(@NonNull Rect rect) {
        super.setBounds(rect);
        this.f14195c.set(rect);
        m27515a();
    }

    /* renamed from: a */
    private void m27515a() {
        this.f14193a.setRectToRect(this.f14194b, this.f14195c, Matrix.ScaleToFit.CENTER);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f14196d.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return this.f14196d.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public void setDither(boolean z) {
        this.f14196d.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f14196d.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return this.f14196d.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public int getAlpha() {
        return this.f14196d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i, @NonNull PorterDuff.Mode mode) {
        this.f14196d.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f14196d.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f14196d.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return this.f14196d.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14197e.f14199a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14197e.f14200b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f14196d.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f14196d.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        return this.f14196d.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        this.f14196d.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(@NonNull Runnable runnable) {
        super.unscheduleSelf(runnable);
        this.f14196d.unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(@NonNull Runnable runnable, long j) {
        super.scheduleSelf(runnable, j);
        this.f14196d.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        canvas.save();
        canvas.concat(this.f14193a);
        this.f14196d.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f14196d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f14196d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f14196d.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f14198f && super.mutate() == this) {
            this.f14196d = this.f14196d.mutate();
            this.f14197e = new C2250a(this.f14197e);
            this.f14198f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f14197e;
    }

    /* compiled from: FixedSizeDrawable.java */
    /* renamed from: com.bumptech.glide.request.a.i$a */
    /* loaded from: classes.dex */
    static final class C2250a extends Drawable.ConstantState {

        /* renamed from: a */
        final int f14199a;

        /* renamed from: b */
        final int f14200b;

        /* renamed from: c */
        private final Drawable.ConstantState f14201c;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        C2250a(C2250a aVar) {
            this(aVar.f14201c, aVar.f14199a, aVar.f14200b);
        }

        C2250a(Drawable.ConstantState constantState, int i, int i2) {
            this.f14201c = constantState;
            this.f14199a = i;
            this.f14200b = i2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new FixedSizeDrawable(this, this.f14201c.newDrawable());
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new FixedSizeDrawable(this, this.f14201c.newDrawable(resources));
        }
    }
}
