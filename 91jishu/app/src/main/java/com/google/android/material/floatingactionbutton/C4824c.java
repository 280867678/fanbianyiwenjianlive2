package com.google.android.material.floatingactionbutton;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import p006b.p028g.p029d.C1017a;
import p063c.p118i.p119a.p166b.p180y.C2614m;
import p063c.p118i.p119a.p166b.p180y.C2618n;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.c */
/* loaded from: classes.dex */
public class C4824c extends Drawable {

    /* renamed from: b */
    private final Paint f18689b;

    /* renamed from: h */
    float f18695h;

    /* renamed from: i */
    private int f18696i;

    /* renamed from: j */
    private int f18697j;

    /* renamed from: k */
    private int f18698k;

    /* renamed from: l */
    private int f18699l;

    /* renamed from: m */
    private int f18700m;

    /* renamed from: o */
    private C2614m f18702o;

    /* renamed from: p */
    private ColorStateList f18703p;

    /* renamed from: a */
    private final C2618n f18688a = C2618n.m16463k();

    /* renamed from: c */
    private final Path f18690c = new Path();

    /* renamed from: d */
    private final Rect f18691d = new Rect();

    /* renamed from: e */
    private final RectF f18692e = new RectF();

    /* renamed from: f */
    private final RectF f18693f = new RectF();

    /* renamed from: g */
    private final C4826b f18694g = new C4826b();

    /* renamed from: n */
    private boolean f18701n = true;

    /* renamed from: com.google.android.material.floatingactionbutton.c$b */
    /* loaded from: classes.dex */
    private class C4826b extends Drawable.ConstantState {
        private C4826b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return C4824c.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4824c(C2614m c2614m) {
        this.f18702o = c2614m;
        Paint paint = new Paint(1);
        this.f18689b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private Shader m9578a() {
        Rect rect = this.f18691d;
        copyBounds(rect);
        float height = this.f18695h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{C1017a.m22024c(this.f18696i, this.f18700m), C1017a.m22024c(this.f18697j, this.f18700m), C1017a.m22024c(C1017a.m22022e(this.f18697j, 0), this.f18700m), C1017a.m22024c(C1017a.m22022e(this.f18699l, 0), this.f18700m), C1017a.m22024c(this.f18699l, this.f18700m), C1017a.m22024c(this.f18698k, this.f18700m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* renamed from: b */
    protected RectF m9577b() {
        this.f18693f.set(getBounds());
        return this.f18693f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m9576c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f18700m = colorStateList.getColorForState(getState(), this.f18700m);
        }
        this.f18703p = colorStateList;
        this.f18701n = true;
        invalidateSelf();
    }

    /* renamed from: d */
    public void m9575d(float f) {
        if (this.f18695h != f) {
            this.f18695h = f;
            this.f18689b.setStrokeWidth(f * 1.3333f);
            this.f18701n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f18701n) {
            this.f18689b.setShader(m9578a());
            this.f18701n = false;
        }
        float strokeWidth = this.f18689b.getStrokeWidth() / 2.0f;
        copyBounds(this.f18691d);
        this.f18692e.set(this.f18691d);
        float min = Math.min(this.f18702o.m16518r().mo16537a(m9577b()), this.f18692e.width() / 2.0f);
        if (this.f18702o.m16515u(m9577b())) {
            this.f18692e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f18692e, min, min, this.f18689b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m9574e(int i, int i2, int i3, int i4) {
        this.f18696i = i;
        this.f18697j = i2;
        this.f18698k = i3;
        this.f18699l = i4;
    }

    /* renamed from: f */
    public void m9573f(C2614m c2614m) {
        this.f18702o = c2614m;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f18694g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f18695h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f18702o.m16515u(m9577b())) {
            outline.setRoundRect(getBounds(), this.f18702o.m16518r().mo16537a(m9577b()));
            return;
        }
        copyBounds(this.f18691d);
        this.f18692e.set(this.f18691d);
        this.f18688a.m16470d(this.f18702o, 1.0f, this.f18692e, this.f18690c);
        if (!this.f18690c.isConvex()) {
            return;
        }
        outline.setConvexPath(this.f18690c);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (this.f18702o.m16515u(m9577b())) {
            int round = Math.round(this.f18695h);
            rect.set(round, round, round, round);
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f18703p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f18701n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f18703p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f18700m)) != this.f18700m) {
            this.f18701n = true;
            this.f18700m = colorForState;
        }
        if (this.f18701n) {
            invalidateSelf();
        }
        return this.f18701n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f18689b.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f18689b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
