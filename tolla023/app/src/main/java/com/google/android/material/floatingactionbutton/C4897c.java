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
import p006b.p028g.p029d.C1025a;
import p063c.p120j.p121a.p168b.p182y.C2638m;
import p063c.p120j.p121a.p168b.p182y.C2642n;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.c */
/* loaded from: classes.dex */
public class C4897c extends Drawable {

    /* renamed from: b */
    private final Paint f18862b;

    /* renamed from: h */
    float f18868h;

    /* renamed from: i */
    private int f18869i;

    /* renamed from: j */
    private int f18870j;

    /* renamed from: k */
    private int f18871k;

    /* renamed from: l */
    private int f18872l;

    /* renamed from: m */
    private int f18873m;

    /* renamed from: o */
    private C2638m f18875o;

    /* renamed from: p */
    private ColorStateList f18876p;

    /* renamed from: a */
    private final C2642n f18861a = C2642n.m17470k();

    /* renamed from: c */
    private final Path f18863c = new Path();

    /* renamed from: d */
    private final Rect f18864d = new Rect();

    /* renamed from: e */
    private final RectF f18865e = new RectF();

    /* renamed from: f */
    private final RectF f18866f = new RectF();

    /* renamed from: g */
    private final C4899b f18867g = new C4899b();

    /* renamed from: n */
    private boolean f18874n = true;

    /* renamed from: com.google.android.material.floatingactionbutton.c$b */
    /* loaded from: classes.dex */
    private class C4899b extends Drawable.ConstantState {
        private C4899b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return C4897c.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4897c(C2638m c2638m) {
        this.f18875o = c2638m;
        Paint paint = new Paint(1);
        this.f18862b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private Shader m10488a() {
        Rect rect = this.f18864d;
        copyBounds(rect);
        float height = this.f18868h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{C1025a.m23069c(this.f18869i, this.f18873m), C1025a.m23069c(this.f18870j, this.f18873m), C1025a.m23069c(C1025a.m23067e(this.f18870j, 0), this.f18873m), C1025a.m23069c(C1025a.m23067e(this.f18872l, 0), this.f18873m), C1025a.m23069c(this.f18872l, this.f18873m), C1025a.m23069c(this.f18871k, this.f18873m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* renamed from: b */
    protected RectF m10487b() {
        this.f18866f.set(getBounds());
        return this.f18866f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m10486c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f18873m = colorStateList.getColorForState(getState(), this.f18873m);
        }
        this.f18876p = colorStateList;
        this.f18874n = true;
        invalidateSelf();
    }

    /* renamed from: d */
    public void m10485d(float f) {
        if (this.f18868h != f) {
            this.f18868h = f;
            this.f18862b.setStrokeWidth(f * 1.3333f);
            this.f18874n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f18874n) {
            this.f18862b.setShader(m10488a());
            this.f18874n = false;
        }
        float strokeWidth = this.f18862b.getStrokeWidth() / 2.0f;
        copyBounds(this.f18864d);
        this.f18865e.set(this.f18864d);
        float min = Math.min(this.f18875o.m17525r().mo17544a(m10487b()), this.f18865e.width() / 2.0f);
        if (this.f18875o.m17522u(m10487b())) {
            this.f18865e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f18865e, min, min, this.f18862b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m10484e(int i, int i2, int i3, int i4) {
        this.f18869i = i;
        this.f18870j = i2;
        this.f18871k = i3;
        this.f18872l = i4;
    }

    /* renamed from: f */
    public void m10483f(C2638m c2638m) {
        this.f18875o = c2638m;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f18867g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f18868h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f18875o.m17522u(m10487b())) {
            outline.setRoundRect(getBounds(), this.f18875o.m17525r().mo17544a(m10487b()));
            return;
        }
        copyBounds(this.f18864d);
        this.f18865e.set(this.f18864d);
        this.f18861a.m17477d(this.f18875o, 1.0f, this.f18865e, this.f18863c);
        if (!this.f18863c.isConvex()) {
            return;
        }
        outline.setConvexPath(this.f18863c);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (this.f18875o.m17522u(m10487b())) {
            int round = Math.round(this.f18868h);
            rect.set(round, round, round, round);
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f18876p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f18874n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f18876p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f18873m)) != this.f18873m) {
            this.f18874n = true;
            this.f18873m = colorForState;
        }
        if (this.f18874n) {
            invalidateSelf();
        }
        return this.f18874n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f18862b.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f18862b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
