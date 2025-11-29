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
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;

/* renamed from: com.blankj.utilcode.util.aw */
/* loaded from: classes.dex */
public class ShadowUtils {

    /* renamed from: a */
    private static final int f12664a = -16;

    /* renamed from: a */
    public static void m30356a(View... viewArr) {
        if (viewArr != null) {
            for (View view : viewArr) {
                m30357a(view, new C1931a());
            }
        }
    }

    /* renamed from: a */
    public static void m30357a(View view, C1931a aVar) {
        if (view != null && aVar != null) {
            Drawable background = view.getBackground();
            Object tag = view.getTag(f12664a);
            if (tag instanceof Drawable) {
                ViewCompat.m39067a(view, (Drawable) tag);
                return;
            }
            Drawable a = aVar.m30351a(background);
            ViewCompat.m39067a(view, a);
            view.setTag(f12664a, a);
        }
    }

    /* compiled from: ShadowUtils.java */
    /* renamed from: com.blankj.utilcode.util.aw$a */
    /* loaded from: classes.dex */
    public static class C1931a {

        /* renamed from: a */
        private static final int f12665a = 1140850688;

        /* renamed from: b */
        private static final int f12666b = UtilsBridge.m29951a(8.0f);

        /* renamed from: c */
        private float f12667c = -1.0f;

        /* renamed from: d */
        private float f12668d = -1.0f;

        /* renamed from: e */
        private float f12669e = -1.0f;

        /* renamed from: f */
        private float f12670f = -1.0f;

        /* renamed from: g */
        private float f12671g = -1.0f;

        /* renamed from: h */
        private int f12672h = f12665a;

        /* renamed from: i */
        private int f12673i = f12665a;

        /* renamed from: j */
        private boolean f12674j = false;

        /* renamed from: a */
        public C1931a m30354a(float f) {
            this.f12667c = f;
            if (!this.f12674j) {
                return this;
            }
            throw new IllegalArgumentException("Set circle needn't set radius.");
        }

        /* renamed from: a */
        public C1931a m30355a() {
            this.f12674j = true;
            if (this.f12667c == -1.0f) {
                return this;
            }
            throw new IllegalArgumentException("Set circle needn't set radius.");
        }

        /* renamed from: a */
        public C1931a m30353a(int i) {
            return m30352a(i, i);
        }

        /* renamed from: a */
        public C1931a m30352a(int i, int i2) {
            this.f12668d = i;
            this.f12669e = i2;
            return this;
        }

        /* renamed from: b */
        public C1931a m30349b(int i) {
            return m30348b(i, i);
        }

        /* renamed from: b */
        public C1931a m30348b(int i, int i2) {
            this.f12670f = i;
            this.f12671g = i2;
            return this;
        }

        /* renamed from: c */
        public C1931a m30346c(int i) {
            return m30345c(i, i);
        }

        /* renamed from: c */
        public C1931a m30345c(int i, int i2) {
            this.f12672h = i;
            this.f12673i = i2;
            return this;
        }

        /* renamed from: a */
        Drawable m30351a(Drawable drawable) {
            if (drawable == null) {
                drawable = new ColorDrawable(0);
            }
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{16842919}, new C1933c(drawable, m30350b(), m30347c(), m30343e(), this.f12673i, this.f12674j));
            stateListDrawable.addState(StateSet.WILD_CARD, new C1933c(drawable, m30350b(), m30344d(), m30342f(), this.f12672h, this.f12674j));
            return stateListDrawable;
        }

        /* renamed from: b */
        private float m30350b() {
            if (this.f12667c < 0.0f) {
                this.f12667c = 0.0f;
            }
            return this.f12667c;
        }

        /* renamed from: c */
        private float m30347c() {
            if (this.f12668d == -1.0f) {
                this.f12668d = f12666b;
            }
            return this.f12668d;
        }

        /* renamed from: d */
        private float m30344d() {
            if (this.f12669e == -1.0f) {
                this.f12669e = m30347c();
            }
            return this.f12669e;
        }

        /* renamed from: e */
        private float m30343e() {
            if (this.f12670f == -1.0f) {
                this.f12670f = m30347c();
            }
            return this.f12670f;
        }

        /* renamed from: f */
        private float m30342f() {
            if (this.f12671g == -1.0f) {
                this.f12671g = m30344d();
            }
            return this.f12671g;
        }
    }

    /* compiled from: ShadowUtils.java */
    /* renamed from: com.blankj.utilcode.util.aw$c */
    /* loaded from: classes.dex */
    public static class C1933c extends C1932b {

        /* renamed from: a */
        private static final double f12676a = Math.cos(Math.toRadians(45.0d));

        /* renamed from: b */
        private float f12677b;

        /* renamed from: c */
        private float f12678c;

        /* renamed from: d */
        private float f12679d;

        /* renamed from: e */
        private float f12680e;

        /* renamed from: f */
        private Paint f12681f;

        /* renamed from: g */
        private Paint f12682g;

        /* renamed from: h */
        private RectF f12683h;

        /* renamed from: i */
        private float f12684i;

        /* renamed from: j */
        private Path f12685j;

        /* renamed from: k */
        private float f12686k;

        /* renamed from: l */
        private float f12687l;

        /* renamed from: m */
        private float f12688m;

        /* renamed from: n */
        private float f12689n;

        /* renamed from: p */
        private final int f12691p;

        /* renamed from: q */
        private final int f12692q;

        /* renamed from: s */
        private float f12694s;

        /* renamed from: t */
        private boolean f12695t;

        /* renamed from: o */
        private boolean f12690o = true;

        /* renamed from: r */
        private boolean f12693r = false;

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Drawable mo30341a() {
            return super.mo30341a();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo30335a(Drawable drawable) {
            super.mo30335a(drawable);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getChangingConfigurations() {
            return super.getChangingConfigurations();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ Drawable getCurrent() {
            return super.getCurrent();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
            return super.getIntrinsicHeight();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
            return super.getIntrinsicWidth();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getMinimumHeight() {
            return super.getMinimumHeight();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int getMinimumWidth() {
            return super.getMinimumWidth();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ int[] getState() {
            return super.getState();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ Region getTransparentRegion() {
            return super.getTransparentRegion();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
            super.invalidateDrawable(drawable);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
            return super.isAutoMirrored();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean isStateful() {
            return super.isStateful();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void jumpToCurrentState() {
            super.jumpToCurrentState();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            super.scheduleDrawable(drawable, runnable, j);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
            super.setAutoMirrored(z);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
            super.setChangingConfigurations(i);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
            super.setColorFilter(colorFilter);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setDither(boolean z) {
            super.setDither(z);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
            super.setFilterBitmap(z);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
            super.setHotspot(f, f2);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
            super.setHotspotBounds(i, i2, i3, i4);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
            return super.setState(iArr);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTint(int i) {
            super.setTint(i);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
            super.setTintList(colorStateList);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
            super.setTintMode(mode);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
            return super.setVisible(z, z2);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable.Callback
        public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            super.unscheduleDrawable(drawable, runnable);
        }

        public C1933c(Drawable drawable, float f, float f2, float f3, int i, boolean z) {
            super(drawable);
            this.f12677b = 1.0f;
            this.f12678c = 1.0f;
            this.f12679d = 1.0f;
            this.f12680e = 1.0f;
            this.f12691p = i;
            this.f12692q = this.f12691p & ViewCompat.f5178r;
            this.f12695t = z;
            if (z) {
                this.f12677b = 1.0f;
                this.f12678c = 1.0f;
                this.f12679d = 1.0f;
                this.f12680e = 1.0f;
            }
            this.f12681f = new Paint(5);
            this.f12681f.setStyle(Paint.Style.FILL);
            this.f12684i = Math.round(f);
            this.f12683h = new RectF();
            this.f12682g = new Paint(this.f12681f);
            this.f12682g.setAntiAlias(false);
            m30339a(f2, f3);
        }

        /* renamed from: e */
        private static int m30325e(float f) {
            int round = Math.round(f);
            return round % 2 == 1 ? round - 1 : round;
        }

        /* renamed from: a */
        public void m30334a(boolean z) {
            this.f12693r = z;
            invalidateSelf();
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            super.setAlpha(i);
            this.f12681f.setAlpha(i);
            this.f12682g.setAlpha(i);
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            this.f12690o = true;
        }

        /* renamed from: a */
        void m30339a(float f, float f2) {
            if (f < 0.0f || f2 < 0.0f) {
                throw new IllegalArgumentException("invalid shadow size");
            }
            float e = m30325e(f);
            float e2 = m30325e(f2);
            if (e > e2) {
                e = e2;
            }
            if (this.f12689n != e || this.f12687l != e2) {
                this.f12689n = e;
                this.f12687l = e2;
                this.f12688m = Math.round(e * this.f12677b);
                this.f12686k = e2;
                this.f12690o = true;
                invalidateSelf();
            }
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            int ceil = (int) Math.ceil(m30338a(this.f12687l, this.f12684i, this.f12693r));
            int ceil2 = (int) Math.ceil(m30331b(this.f12687l, this.f12684i, this.f12693r));
            rect.set(ceil2, ceil, ceil2, ceil);
            return true;
        }

        /* renamed from: a */
        private float m30338a(float f, float f2, boolean z) {
            if (z) {
                return (float) ((f * this.f12677b) + ((1.0d - f12676a) * f2));
            }
            return f * this.f12677b;
        }

        /* renamed from: b */
        private static float m30331b(float f, float f2, boolean z) {
            return z ? (float) (f + ((1.0d - f12676a) * f2)) : f;
        }

        /* renamed from: a */
        public void m30340a(float f) {
            float round = Math.round(f);
            if (this.f12684i != round) {
                this.f12684i = round;
                this.f12690o = true;
                invalidateSelf();
            }
        }

        @Override // com.blankj.utilcode.util.ShadowUtils.C1932b, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f12690o) {
                m30336a(getBounds());
                this.f12690o = false;
            }
            m30337a(canvas);
            super.draw(canvas);
        }

        /* renamed from: b */
        final void m30332b(float f) {
            if (this.f12694s != f) {
                this.f12694s = f;
                invalidateSelf();
            }
        }

        /* renamed from: a */
        private void m30337a(Canvas canvas) {
            float f;
            int i;
            int i2;
            float f2;
            float f3;
            float f4;
            if (this.f12695t) {
                int save = canvas.save();
                canvas.translate(this.f12683h.centerX(), this.f12683h.centerY());
                canvas.drawPath(this.f12685j, this.f12681f);
                canvas.restoreToCount(save);
                return;
            }
            int save2 = canvas.save();
            canvas.rotate(this.f12694s, this.f12683h.centerX(), this.f12683h.centerY());
            float f5 = this.f12684i;
            float f6 = (-f5) - this.f12688m;
            float f7 = f5 * 2.0f;
            boolean z = this.f12683h.width() - f7 > 0.0f;
            boolean z2 = this.f12683h.height() - f7 > 0.0f;
            float f8 = this.f12689n;
            float f9 = f8 - (this.f12678c * f8);
            float f10 = f8 - (this.f12679d * f8);
            float f11 = f8 - (this.f12680e * f8);
            int i3 = (f5 > 0.0f ? 1 : (f5 == 0.0f ? 0 : -1));
            float f12 = i3 == 0 ? 1.0f : f5 / (f10 + f5);
            float f13 = i3 == 0 ? 1.0f : f5 / (f9 + f5);
            float f14 = i3 == 0 ? 1.0f : f5 / (f11 + f5);
            int save3 = canvas.save();
            canvas.translate(this.f12683h.left + f5, this.f12683h.top + f5);
            canvas.scale(f12, f13);
            canvas.drawPath(this.f12685j, this.f12681f);
            if (z) {
                canvas.scale(1.0f / f12, 1.0f);
                i2 = save3;
                f = f14;
                i = save2;
                f2 = f13;
                canvas.drawRect(0.0f, f6, this.f12683h.width() - f7, -this.f12684i, this.f12682g);
            } else {
                i2 = save3;
                f = f14;
                i = save2;
                f2 = f13;
            }
            canvas.restoreToCount(i2);
            int save4 = canvas.save();
            canvas.translate(this.f12683h.right - f5, this.f12683h.bottom - f5);
            canvas.scale(f12, f);
            canvas.rotate(180.0f);
            canvas.drawPath(this.f12685j, this.f12681f);
            if (z) {
                canvas.scale(1.0f / f12, 1.0f);
                f3 = f2;
                f4 = f;
                canvas.drawRect(0.0f, f6, this.f12683h.width() - f7, -this.f12684i, this.f12682g);
            } else {
                f3 = f2;
                f4 = f;
            }
            canvas.restoreToCount(save4);
            int save5 = canvas.save();
            canvas.translate(this.f12683h.left + f5, this.f12683h.bottom - f5);
            canvas.scale(f12, f4);
            canvas.rotate(270.0f);
            canvas.drawPath(this.f12685j, this.f12681f);
            if (z2) {
                canvas.scale(1.0f / f4, 1.0f);
                canvas.drawRect(0.0f, f6, this.f12683h.height() - f7, -this.f12684i, this.f12682g);
            }
            canvas.restoreToCount(save5);
            int save6 = canvas.save();
            canvas.translate(this.f12683h.right - f5, this.f12683h.top + f5);
            canvas.scale(f12, f3);
            canvas.rotate(90.0f);
            canvas.drawPath(this.f12685j, this.f12681f);
            if (z2) {
                canvas.scale(1.0f / f3, 1.0f);
                canvas.drawRect(0.0f, f6, this.f12683h.height() - f7, -this.f12684i, this.f12682g);
            }
            canvas.restoreToCount(save6);
            canvas.restoreToCount(i);
        }

        /* renamed from: g */
        private void m30323g() {
            if (this.f12695t) {
                float width = (this.f12683h.width() / 2.0f) - 1.0f;
                float f = -width;
                RectF rectF = new RectF(f, f, width, width);
                RectF rectF2 = new RectF(rectF);
                float f2 = this.f12688m;
                rectF2.inset(-f2, -f2);
                Path path = this.f12685j;
                if (path == null) {
                    this.f12685j = new Path();
                } else {
                    path.reset();
                }
                this.f12685j.setFillType(Path.FillType.EVEN_ODD);
                this.f12685j.moveTo(f, 0.0f);
                this.f12685j.rLineTo(-this.f12688m, 0.0f);
                this.f12685j.arcTo(rectF2, 180.0f, 180.0f, false);
                this.f12685j.arcTo(rectF2, 0.0f, 180.0f, false);
                this.f12685j.arcTo(rectF, 180.0f, 180.0f, false);
                this.f12685j.arcTo(rectF, 0.0f, 180.0f, false);
                this.f12685j.close();
                float f3 = -rectF2.top;
                if (f3 > 0.0f) {
                    this.f12681f.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.f12691p, this.f12692q}, new float[]{0.0f, width / f3, 1.0f}, Shader.TileMode.CLAMP));
                    return;
                }
                return;
            }
            float f4 = this.f12684i;
            RectF rectF3 = new RectF(-f4, -f4, f4, f4);
            RectF rectF4 = new RectF(rectF3);
            float f5 = this.f12688m;
            rectF4.inset(-f5, -f5);
            Path path2 = this.f12685j;
            if (path2 == null) {
                this.f12685j = new Path();
            } else {
                path2.reset();
            }
            this.f12685j.setFillType(Path.FillType.EVEN_ODD);
            this.f12685j.moveTo(-this.f12684i, 0.0f);
            this.f12685j.rLineTo(-this.f12688m, 0.0f);
            this.f12685j.arcTo(rectF4, 180.0f, 90.0f, false);
            this.f12685j.arcTo(rectF3, 270.0f, -90.0f, false);
            this.f12685j.close();
            float f6 = -rectF4.top;
            if (f6 > 0.0f) {
                this.f12681f.setShader(new RadialGradient(0.0f, 0.0f, f6, new int[]{0, this.f12691p, this.f12692q}, new float[]{0.0f, this.f12684i / f6, 1.0f}, Shader.TileMode.CLAMP));
            }
            this.f12682g.setShader(new LinearGradient(0.0f, rectF3.top, 0.0f, rectF4.top, this.f12691p, this.f12692q, Shader.TileMode.CLAMP));
            this.f12682g.setAntiAlias(false);
        }

        /* renamed from: a */
        private void m30336a(Rect rect) {
            if (this.f12695t) {
                this.f12684i = rect.width() / 2;
            }
            float f = this.f12687l * this.f12677b;
            this.f12683h.set(rect.left + this.f12687l, rect.top + f, rect.right - this.f12687l, rect.bottom - f);
            mo30341a().setBounds((int) this.f12683h.left, (int) this.f12683h.top, (int) this.f12683h.right, (int) this.f12683h.bottom);
            m30323g();
        }

        /* renamed from: b */
        public float m30333b() {
            return this.f12684i;
        }

        /* renamed from: c */
        public void m30329c(float f) {
            m30339a(f, this.f12687l);
        }

        /* renamed from: d */
        public void m30327d(float f) {
            m30339a(this.f12689n, f);
        }

        /* renamed from: c */
        public float m30330c() {
            return this.f12689n;
        }

        /* renamed from: d */
        public float m30328d() {
            return this.f12687l;
        }

        /* renamed from: e */
        public float m30326e() {
            float f = this.f12687l;
            return (Math.max(f, this.f12684i + (f / 2.0f)) * 2.0f) + (this.f12687l * 2.0f);
        }

        /* renamed from: f */
        public float m30324f() {
            float f = this.f12687l;
            return (Math.max(f, this.f12684i + ((this.f12677b * f) / 2.0f)) * 2.0f) + (this.f12687l * this.f12677b * 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShadowUtils.java */
    /* renamed from: com.blankj.utilcode.util.aw$b */
    /* loaded from: classes.dex */
    public static class C1932b extends Drawable implements Drawable.Callback {

        /* renamed from: a */
        private Drawable f12675a;

        public C1932b(Drawable drawable) {
            mo30335a(drawable);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            this.f12675a.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            this.f12675a.setBounds(rect);
        }

        @Override // android.graphics.drawable.Drawable
        public void setChangingConfigurations(int i) {
            this.f12675a.setChangingConfigurations(i);
        }

        @Override // android.graphics.drawable.Drawable
        public int getChangingConfigurations() {
            return this.f12675a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable
        public void setDither(boolean z) {
            this.f12675a.setDither(z);
        }

        @Override // android.graphics.drawable.Drawable
        public void setFilterBitmap(boolean z) {
            this.f12675a.setFilterBitmap(z);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.f12675a.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.f12675a.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return this.f12675a.isStateful();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            return this.f12675a.setState(iArr);
        }

        @Override // android.graphics.drawable.Drawable
        public int[] getState() {
            return this.f12675a.getState();
        }

        @Override // android.graphics.drawable.Drawable
        public void jumpToCurrentState() {
            DrawableCompat.m39491a(this.f12675a);
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable getCurrent() {
            return this.f12675a.getCurrent();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            return super.setVisible(z, z2) || this.f12675a.setVisible(z, z2);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return this.f12675a.getOpacity();
        }

        @Override // android.graphics.drawable.Drawable
        public Region getTransparentRegion() {
            return this.f12675a.getTransparentRegion();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.f12675a.getIntrinsicWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.f12675a.getIntrinsicHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return this.f12675a.getMinimumWidth();
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return this.f12675a.getMinimumHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return this.f12675a.getPadding(rect);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            unscheduleSelf(runnable);
        }

        @Override // android.graphics.drawable.Drawable
        protected boolean onLevelChange(int i) {
            return this.f12675a.setLevel(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAutoMirrored(boolean z) {
            DrawableCompat.m39483a(this.f12675a, z);
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isAutoMirrored() {
            return DrawableCompat.m39482b(this.f12675a);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTint(int i) {
            DrawableCompat.m39489a(this.f12675a, i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintList(ColorStateList colorStateList) {
            DrawableCompat.m39487a(this.f12675a, colorStateList);
        }

        @Override // android.graphics.drawable.Drawable
        public void setTintMode(PorterDuff.Mode mode) {
            DrawableCompat.m39484a(this.f12675a, mode);
        }

        @Override // android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            DrawableCompat.m39490a(this.f12675a, f, f2);
        }

        @Override // android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            DrawableCompat.m39488a(this.f12675a, i, i2, i3, i4);
        }

        /* renamed from: a */
        public Drawable mo30341a() {
            return this.f12675a;
        }

        /* renamed from: a */
        public void mo30335a(Drawable drawable) {
            Drawable drawable2 = this.f12675a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f12675a = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
        }
    }
}
