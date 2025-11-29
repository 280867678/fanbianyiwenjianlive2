package com.blankj.utilcode.util;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import android.view.View;
import androidx.core.view.ViewCompat;

/* compiled from: ShadowUtils.java */
/* loaded from: classes.dex */
public class x0 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f3646a = -16;

    /* compiled from: ShadowUtils.java */
    /* loaded from: classes.dex */
    public static class a {
        private static final int i = 1140850688;
        private static final int j = i1.a(8.0f);

        /* renamed from: a  reason: collision with root package name */
        private float f3647a = -1.0f;

        /* renamed from: b  reason: collision with root package name */
        private float f3648b = -1.0f;

        /* renamed from: c  reason: collision with root package name */
        private float f3649c = -1.0f;

        /* renamed from: d  reason: collision with root package name */
        private float f3650d = -1.0f;
        private float e = -1.0f;
        private int f = i;
        private int g = i;
        private boolean h = false;

        private float d() {
            if (this.f3647a < 0.0f) {
                this.f3647a = 0.0f;
            }
            return this.f3647a;
        }

        private float e() {
            if (this.f3648b == -1.0f) {
                this.f3648b = j;
            }
            return this.f3648b;
        }

        private float f() {
            if (this.f3649c == -1.0f) {
                this.f3649c = e();
            }
            return this.f3649c;
        }

        public a a(float f) {
            this.f3647a = f;
            if (!this.h) {
                return this;
            }
            throw new IllegalArgumentException("Set circle needn't set radius.");
        }

        public a b(int i2) {
            return b(i2, i2);
        }

        public a c(int i2) {
            return c(i2, i2);
        }

        public a b(int i2, int i3) {
            this.f3650d = i2;
            this.e = i3;
            return this;
        }

        public a c(int i2, int i3) {
            this.f3648b = i2;
            this.f3649c = i3;
            return this;
        }

        private float b() {
            if (this.f3650d == -1.0f) {
                this.f3650d = e();
            }
            return this.f3650d;
        }

        private float c() {
            if (this.e == -1.0f) {
                this.e = f();
            }
            return this.e;
        }

        public a a() {
            this.h = true;
            if (this.f3647a == -1.0f) {
                return this;
            }
            throw new IllegalArgumentException("Set circle needn't set radius.");
        }

        public a a(int i2) {
            return a(i2, i2);
        }

        public a a(int i2, int i3) {
            this.f = i2;
            this.g = i3;
            return this;
        }

        Drawable a(Drawable drawable) {
            if (drawable == null) {
                drawable = new ColorDrawable(0);
            }
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{16842919}, new c(drawable, d(), e(), b(), this.g, this.h));
            stateListDrawable.addState(StateSet.WILD_CARD, new c(drawable, d(), f(), c(), this.f, this.h));
            return stateListDrawable;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShadowUtils.java */
    /* loaded from: classes.dex */
    public static class b extends Drawable implements Drawable.Callback {
        private Drawable o0;

        public b(Drawable drawable) {
            a(drawable);
        }

        public Drawable a() {
            return this.o0;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            this.o0.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getChangingConfigurations() {
            return this.o0.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable getCurrent() {
            return this.o0.getCurrent();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.o0.getIntrinsicHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.o0.getIntrinsicWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return this.o0.getMinimumHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return this.o0.getMinimumWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return this.o0.getOpacity();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return this.o0.getPadding(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public int[] getState() {
            return this.o0.getState();
        }

        @Override // android.graphics.drawable.Drawable
        public Region getTransparentRegion() {
            return this.o0.getTransparentRegion();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isAutoMirrored() {
            return androidx.core.graphics.drawable.a.f(this.o0);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return this.o0.isStateful();
        }

        @Override // android.graphics.drawable.Drawable
        public void jumpToCurrentState() {
            androidx.core.graphics.drawable.a.g(this.o0);
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            this.o0.setBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        protected boolean onLevelChange(int i) {
            return this.o0.setLevel(i);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.o0.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAutoMirrored(boolean z) {
            androidx.core.graphics.drawable.a.a(this.o0, z);
        }

        @Override // android.graphics.drawable.Drawable
        public void setChangingConfigurations(int i) {
            this.o0.setChangingConfigurations(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.o0.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean z) {
            this.o0.setDither(z);
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean z) {
            this.o0.setFilterBitmap(z);
        }

        @Override // android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            androidx.core.graphics.drawable.a.a(this.o0, f, f2);
        }

        @Override // android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            androidx.core.graphics.drawable.a.a(this.o0, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            return this.o0.setState(iArr);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTint(int i) {
            androidx.core.graphics.drawable.a.b(this.o0, i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintList(ColorStateList colorStateList) {
            androidx.core.graphics.drawable.a.a(this.o0, colorStateList);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintMode(PorterDuff.Mode mode) {
            androidx.core.graphics.drawable.a.a(this.o0, mode);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            return super.setVisible(z, z2) || this.o0.setVisible(z, z2);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            unscheduleSelf(runnable);
        }

        public void a(Drawable drawable) {
            Drawable drawable2 = this.o0;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.o0 = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
        }
    }

    /* compiled from: ShadowUtils.java */
    /* loaded from: classes.dex */
    public static class c extends b {
        private static final double I0 = Math.cos(Math.toRadians(45.0d));
        private float A0;
        private float B0;
        private final int D0;
        private final int E0;
        private float G0;
        private boolean H0;
        private float p0;
        private float q0;
        private float r0;
        private float s0;
        private Paint t0;
        private Paint u0;
        private RectF v0;
        private float w0;
        private Path x0;
        private float y0;
        private float z0;
        private boolean C0 = true;
        private boolean F0 = false;

        public c(Drawable drawable, float f, float f2, float f3, int i, boolean z) {
            super(drawable);
            this.p0 = 1.0f;
            this.q0 = 1.0f;
            this.r0 = 1.0f;
            this.s0 = 1.0f;
            this.D0 = i;
            this.E0 = this.D0 & ViewCompat.s;
            this.H0 = z;
            if (z) {
                this.p0 = 1.0f;
                this.q0 = 1.0f;
                this.r0 = 1.0f;
                this.s0 = 1.0f;
            }
            this.t0 = new Paint(5);
            this.t0.setStyle(Paint.Style.FILL);
            this.w0 = Math.round(f);
            this.v0 = new RectF();
            this.u0 = new Paint(this.t0);
            this.u0.setAntiAlias(false);
            a(f2, f3);
        }

        private float b(float f, float f2, boolean z) {
            if (z) {
                return (float) ((f * this.p0) + ((1.0d - I0) * f2));
            }
            return f * this.p0;
        }

        private static int e(float f) {
            int round = Math.round(f);
            return round % 2 == 1 ? round - 1 : round;
        }

        private void g() {
            if (this.H0) {
                float width = (this.v0.width() / 2.0f) - 1.0f;
                float f = -width;
                RectF rectF = new RectF(f, f, width, width);
                RectF rectF2 = new RectF(rectF);
                float f2 = this.A0;
                rectF2.inset(-f2, -f2);
                Path path = this.x0;
                if (path == null) {
                    this.x0 = new Path();
                } else {
                    path.reset();
                }
                this.x0.setFillType(Path.FillType.EVEN_ODD);
                this.x0.moveTo(f, 0.0f);
                this.x0.rLineTo(-this.A0, 0.0f);
                this.x0.arcTo(rectF2, 180.0f, 180.0f, false);
                this.x0.arcTo(rectF2, 0.0f, 180.0f, false);
                this.x0.arcTo(rectF, 180.0f, 180.0f, false);
                this.x0.arcTo(rectF, 0.0f, 180.0f, false);
                this.x0.close();
                float f3 = -rectF2.top;
                if (f3 > 0.0f) {
                    this.t0.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.D0, this.E0}, new float[]{0.0f, width / f3, 1.0f}, Shader.TileMode.CLAMP));
                    return;
                }
                return;
            }
            float f4 = this.w0;
            RectF rectF3 = new RectF(-f4, -f4, f4, f4);
            RectF rectF4 = new RectF(rectF3);
            float f5 = this.A0;
            rectF4.inset(-f5, -f5);
            Path path2 = this.x0;
            if (path2 == null) {
                this.x0 = new Path();
            } else {
                path2.reset();
            }
            this.x0.setFillType(Path.FillType.EVEN_ODD);
            this.x0.moveTo(-this.w0, 0.0f);
            this.x0.rLineTo(-this.A0, 0.0f);
            this.x0.arcTo(rectF4, 180.0f, 90.0f, false);
            this.x0.arcTo(rectF3, 270.0f, -90.0f, false);
            this.x0.close();
            float f6 = -rectF4.top;
            if (f6 > 0.0f) {
                this.t0.setShader(new RadialGradient(0.0f, 0.0f, f6, new int[]{0, this.D0, this.E0}, new float[]{0.0f, this.w0 / f6, 1.0f}, Shader.TileMode.CLAMP));
            }
            this.u0.setShader(new LinearGradient(0.0f, rectF3.top, 0.0f, rectF4.top, this.D0, this.E0, Shader.TileMode.CLAMP));
            this.u0.setAntiAlias(false);
        }

        @Override // com.blankj.utilcode.util.x0.b
        public /* bridge */ /* synthetic */ Drawable a() {
            return super.a();
        }

        final void c(float f) {
            if (this.G0 != f) {
                this.G0 = f;
                invalidateSelf();
            }
        }

        public void d(float f) {
            a(f, this.z0);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.C0) {
                a(getBounds());
                this.C0 = false;
            }
            a(canvas);
            super.draw(canvas);
        }

        public float f() {
            return this.B0;
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getChangingConfigurations() {
            return super.getChangingConfigurations();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ Drawable getCurrent() {
            return super.getCurrent();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
            return super.getIntrinsicHeight();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
            return super.getIntrinsicWidth();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getMinimumHeight() {
            return super.getMinimumHeight();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getMinimumWidth() {
            return super.getMinimumWidth();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            int ceil = (int) Math.ceil(b(this.z0, this.w0, this.F0));
            int ceil2 = (int) Math.ceil(a(this.z0, this.w0, this.F0));
            rect.set(ceil2, ceil, ceil2, ceil);
            return true;
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int[] getState() {
            return super.getState();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ Region getTransparentRegion() {
            return super.getTransparentRegion();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
            super.invalidateDrawable(drawable);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
            return super.isAutoMirrored();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean isStateful() {
            return super.isStateful();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void jumpToCurrentState() {
            super.jumpToCurrentState();
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            this.C0 = true;
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            super.scheduleDrawable(drawable, runnable, j);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            super.setAlpha(i);
            this.t0.setAlpha(i);
            this.u0.setAlpha(i);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
            super.setAutoMirrored(z);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
            super.setChangingConfigurations(i);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
            super.setColorFilter(colorFilter);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setDither(boolean z) {
            super.setDither(z);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
            super.setFilterBitmap(z);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
            super.setHotspot(f, f2);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
            super.setHotspotBounds(i, i2, i3, i4);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
            return super.setState(iArr);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTint(int i) {
            super.setTint(i);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
            super.setTintList(colorStateList);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
            super.setTintMode(mode);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
            return super.setVisible(z, z2);
        }

        @Override // com.blankj.utilcode.util.x0.b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            super.unscheduleDrawable(drawable, runnable);
        }

        @Override // com.blankj.utilcode.util.x0.b
        public /* bridge */ /* synthetic */ void a(Drawable drawable) {
            super.a(drawable);
        }

        public float d() {
            float f = this.z0;
            return (Math.max(f, this.w0 + ((this.p0 * f) / 2.0f)) * 2.0f) + (this.z0 * this.p0 * 2.0f);
        }

        public void a(boolean z) {
            this.F0 = z;
            invalidateSelf();
        }

        public float b() {
            return this.w0;
        }

        public float e() {
            float f = this.z0;
            return (Math.max(f, this.w0 + (f / 2.0f)) * 2.0f) + (this.z0 * 2.0f);
        }

        public void b(float f) {
            a(this.B0, f);
        }

        public float c() {
            return this.z0;
        }

        void a(float f, float f2) {
            if (f < 0.0f || f2 < 0.0f) {
                throw new IllegalArgumentException("invalid shadow size");
            }
            float e = e(f);
            float e2 = e(f2);
            if (e > e2) {
                e = e2;
            }
            if (this.B0 != e || this.z0 != e2) {
                this.B0 = e;
                this.z0 = e2;
                this.A0 = Math.round(e * this.p0);
                this.y0 = e2;
                this.C0 = true;
                invalidateSelf();
            }
        }

        private static float a(float f, float f2, boolean z) {
            return z ? (float) (f + ((1.0d - I0) * f2)) : f;
        }

        public void a(float f) {
            float round = Math.round(f);
            if (this.w0 != round) {
                this.w0 = round;
                this.C0 = true;
                invalidateSelf();
            }
        }

        private void a(Canvas canvas) {
            float f;
            int i;
            int i2;
            float f2;
            float f3;
            float f4;
            if (this.H0) {
                int save = canvas.save();
                canvas.translate(this.v0.centerX(), this.v0.centerY());
                canvas.drawPath(this.x0, this.t0);
                canvas.restoreToCount(save);
                return;
            }
            int save2 = canvas.save();
            canvas.rotate(this.G0, this.v0.centerX(), this.v0.centerY());
            float f5 = this.w0;
            float f6 = (-f5) - this.A0;
            float f7 = f5 * 2.0f;
            boolean z = this.v0.width() - f7 > 0.0f;
            boolean z2 = this.v0.height() - f7 > 0.0f;
            float f8 = this.B0;
            float f9 = f8 - (this.q0 * f8);
            float f10 = f8 - (this.r0 * f8);
            float f11 = f8 - (this.s0 * f8);
            int i3 = (f5 > 0.0f ? 1 : (f5 == 0.0f ? 0 : -1));
            float f12 = i3 == 0 ? 1.0f : f5 / (f10 + f5);
            float f13 = i3 == 0 ? 1.0f : f5 / (f9 + f5);
            float f14 = i3 == 0 ? 1.0f : f5 / (f11 + f5);
            int save3 = canvas.save();
            RectF rectF = this.v0;
            canvas.translate(rectF.left + f5, rectF.top + f5);
            canvas.scale(f12, f13);
            canvas.drawPath(this.x0, this.t0);
            if (z) {
                canvas.scale(1.0f / f12, 1.0f);
                i2 = save3;
                f = f14;
                i = save2;
                f2 = f13;
                canvas.drawRect(0.0f, f6, this.v0.width() - f7, -this.w0, this.u0);
            } else {
                i2 = save3;
                f = f14;
                i = save2;
                f2 = f13;
            }
            canvas.restoreToCount(i2);
            int save4 = canvas.save();
            RectF rectF2 = this.v0;
            canvas.translate(rectF2.right - f5, rectF2.bottom - f5);
            canvas.scale(f12, f);
            canvas.rotate(180.0f);
            canvas.drawPath(this.x0, this.t0);
            if (z) {
                canvas.scale(1.0f / f12, 1.0f);
                f3 = f2;
                f4 = f;
                canvas.drawRect(0.0f, f6, this.v0.width() - f7, -this.w0, this.u0);
            } else {
                f3 = f2;
                f4 = f;
            }
            canvas.restoreToCount(save4);
            int save5 = canvas.save();
            RectF rectF3 = this.v0;
            canvas.translate(rectF3.left + f5, rectF3.bottom - f5);
            canvas.scale(f12, f4);
            canvas.rotate(270.0f);
            canvas.drawPath(this.x0, this.t0);
            if (z2) {
                canvas.scale(1.0f / f4, 1.0f);
                canvas.drawRect(0.0f, f6, this.v0.height() - f7, -this.w0, this.u0);
            }
            canvas.restoreToCount(save5);
            int save6 = canvas.save();
            RectF rectF4 = this.v0;
            canvas.translate(rectF4.right - f5, rectF4.top + f5);
            canvas.scale(f12, f3);
            canvas.rotate(90.0f);
            canvas.drawPath(this.x0, this.t0);
            if (z2) {
                canvas.scale(1.0f / f3, 1.0f);
                canvas.drawRect(0.0f, f6, this.v0.height() - f7, -this.w0, this.u0);
            }
            canvas.restoreToCount(save6);
            canvas.restoreToCount(i);
        }

        private void a(Rect rect) {
            if (this.H0) {
                this.w0 = rect.width() / 2;
            }
            float f = this.z0;
            float f2 = this.p0 * f;
            this.v0.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
            Drawable a2 = a();
            RectF rectF = this.v0;
            a2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            g();
        }
    }

    public static void a(View... viewArr) {
        if (viewArr != null) {
            for (View view : viewArr) {
                a(view, new a());
            }
        }
    }

    public static void a(View view, a aVar) {
        if (view != null && aVar != null) {
            Drawable background = view.getBackground();
            Object tag = view.getTag(f3646a);
            if (tag instanceof Drawable) {
                ViewCompat.a(view, (Drawable) tag);
                return;
            }
            Drawable a2 = aVar.a(background);
            ViewCompat.a(view, a2);
            view.setTag(f3646a, a2);
        }
    }
}
