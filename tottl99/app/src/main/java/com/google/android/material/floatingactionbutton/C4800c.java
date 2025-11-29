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
import p006b.p028g.p029d.C0999a;
import p063c.p118i.p119a.p166b.p180y.C2596m;
import p063c.p118i.p119a.p166b.p180y.C2600n;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.c */
/* loaded from: classes.dex */
public class C4800c extends Drawable {

    /* renamed from: b */
    private final Paint f18676b;

    /* renamed from: h */
    float f18682h;

    /* renamed from: i */
    private int f18683i;

    /* renamed from: j */
    private int f18684j;

    /* renamed from: k */
    private int f18685k;

    /* renamed from: l */
    private int f18686l;

    /* renamed from: m */
    private int f18687m;

    /* renamed from: o */
    private C2596m f18689o;

    /* renamed from: p */
    private ColorStateList f18690p;

    /* renamed from: a */
    private final C2600n f18675a = C2600n.m12974k();

    /* renamed from: c */
    private final Path f18677c = new Path();

    /* renamed from: d */
    private final Rect f18678d = new Rect();

    /* renamed from: e */
    private final RectF f18679e = new RectF();

    /* renamed from: f */
    private final RectF f18680f = new RectF();

    /* renamed from: g */
    private final C4802b f18681g = new C4802b();

    /* renamed from: n */
    private boolean f18688n = true;

    /* renamed from: com.google.android.material.floatingactionbutton.c$b */
    /* loaded from: classes.dex */
    private class C4802b extends Drawable.ConstantState {
        private C4802b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return C4800c.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4800c(C2596m c2596m) {
        this.f18689o = c2596m;
        Paint paint = new Paint(1);
        this.f18676b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private Shader m21421a() {
        Rect rect = this.f18678d;
        copyBounds(rect);
        float height = this.f18682h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{C0999a.m5761c(this.f18683i, this.f18687m), C0999a.m5761c(this.f18684j, this.f18687m), C0999a.m5761c(C0999a.m5763e(this.f18684j, 0), this.f18687m), C0999a.m5761c(C0999a.m5763e(this.f18686l, 0), this.f18687m), C0999a.m5761c(this.f18686l, this.f18687m), C0999a.m5761c(this.f18685k, this.f18687m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* renamed from: b */
    protected RectF mo17309b() {
        this.f18680f.set(getBounds());
        return this.f18680f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo17310c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f18687m = colorStateList.getColorForState(getState(), this.f18687m);
        }
        this.f18690p = colorStateList;
        this.f18688n = true;
        invalidateSelf();
    }

    /* renamed from: d */
    public void mo17311d(float f) {
        if (this.f18682h != f) {
            this.f18682h = f;
            this.f18676b.setStrokeWidth(f * 1.3333f);
            this.f18688n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f18688n) {
            this.f18676b.setShader(m21421a());
            this.f18688n = false;
        }
        float strokeWidth = this.f18676b.getStrokeWidth() / 2.0f;
        copyBounds(this.f18678d);
        this.f18679e.set(this.f18678d);
        float min = Math.min(this.f18689o.mo9352r().mo9276a(mo17309b()), this.f18679e.width() / 2.0f);
        if (this.f18689o.mo9355u(mo17309b())) {
            this.f18679e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f18679e, min, min, this.f18676b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo17313e(int i, int i2, int i3, int i4) {
        this.f18683i = i;
        this.f18684j = i2;
        this.f18685k = i3;
        this.f18686l = i4;
    }

    /* renamed from: f */
    public void mo17314f(C2596m c2596m) {
        this.f18689o = c2596m;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f18681g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f18682h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f18689o.mo9355u(mo17309b())) {
            outline.setRoundRect(getBounds(), this.f18689o.mo9352r().mo9276a(mo17309b()));
            return;
        }
        copyBounds(this.f18678d);
        this.f18679e.set(this.f18678d);
        this.f18675a.mo9383d(this.f18689o, 1.0f, this.f18679e, this.f18677c);
        if (!this.f18677c.isConvex()) {
            return;
        }
        outline.setConvexPath(this.f18677c);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (this.f18689o.mo9355u(mo17309b())) {
            int round = Math.round(this.f18682h);
            rect.set(round, round, round, round);
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f18690p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f18688n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f18690p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f18687m)) != this.f18687m) {
            this.f18688n = true;
            this.f18687m = colorForState;
        }
        if (this.f18688n) {
            invalidateSelf();
        }
        return this.f18688n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f18676b.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f18676b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
