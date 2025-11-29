package com.bumptech.glide.request.p148a;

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
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.request.a.i */
/* loaded from: classes.dex */
public class FixedSizeDrawable extends Drawable {

    /* renamed from: a */
    private final Matrix f12449a;

    /* renamed from: b */
    private final RectF f12450b;

    /* renamed from: c */
    private final RectF f12451c;

    /* renamed from: d */
    private Drawable f12452d;

    /* renamed from: e */
    private C1965a f12453e;

    /* renamed from: f */
    private boolean f12454f;

    public FixedSizeDrawable(Drawable drawable, int i, int i2) {
        this(new C1965a(drawable.getConstantState(), i, i2), drawable);
    }

    FixedSizeDrawable(C1965a aVar, Drawable drawable) {
        this.f12453e = (C1965a) C1995k.m24189a(aVar);
        this.f12452d = (Drawable) C1995k.m24189a(drawable);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f12449a = new Matrix();
        this.f12450b = new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.f12451c = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.f12451c.set(i, i2, i3, i4);
        m24382a();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(@NonNull Rect rect) {
        super.setBounds(rect);
        this.f12451c.set(rect);
        m24382a();
    }

    /* renamed from: a */
    private void m24382a() {
        this.f12449a.setRectToRect(this.f12450b, this.f12451c, Matrix.ScaleToFit.CENTER);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f12452d.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return this.f12452d.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public void setDither(boolean z) {
        this.f12452d.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f12452d.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return this.f12452d.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(19)
    public int getAlpha() {
        return this.f12452d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i, @NonNull PorterDuff.Mode mode) {
        this.f12452d.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f12452d.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f12452d.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return this.f12452d.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f12453e.f12455a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f12453e.f12456b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f12452d.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f12452d.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        return this.f12452d.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        this.f12452d.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(@NonNull Runnable runnable) {
        super.unscheduleSelf(runnable);
        this.f12452d.unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(@NonNull Runnable runnable, long j) {
        super.scheduleSelf(runnable, j);
        this.f12452d.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        canvas.save();
        canvas.concat(this.f12449a);
        this.f12452d.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f12452d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12452d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f12452d.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f12454f && super.mutate() == this) {
            this.f12452d = this.f12452d.mutate();
            this.f12453e = new C1965a(this.f12453e);
            this.f12454f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f12453e;
    }

    /* compiled from: FixedSizeDrawable.java */
    /* renamed from: com.bumptech.glide.request.a.i$a */
    /* loaded from: classes.dex */
    static final class C1965a extends Drawable.ConstantState {

        /* renamed from: a */
        final int f12455a;

        /* renamed from: b */
        final int f12456b;

        /* renamed from: c */
        private final Drawable.ConstantState f12457c;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        C1965a(C1965a aVar) {
            this(aVar.f12457c, aVar.f12455a, aVar.f12456b);
        }

        C1965a(Drawable.ConstantState constantState, int i, int i2) {
            this.f12457c = constantState;
            this.f12455a = i;
            this.f12456b = i2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new FixedSizeDrawable(this, this.f12457c.newDrawable());
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new FixedSizeDrawable(this, this.f12457c.newDrawable(resources));
        }
    }
}
