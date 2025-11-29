package com;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import arm.p7;
import arm.z6;

/* compiled from: ۢۢۖۖۢۖۖۢۖۢۖۖۖۖۖۢۢۢۖۖۖۢۖۢۖۖۢۢۢۖ */
/* renamed from: com.dF */
/* loaded from: classes6.dex */
public class C4366dF extends Drawable implements AbstractC4364dD, Animatable, AbstractC4365dE {

    /* renamed from: a */
    public final C4363dC f12802a;

    /* renamed from: b */
    public boolean f12803b;

    /* renamed from: c */
    public boolean f12804c;

    /* renamed from: d */
    public boolean f12805d;

    /* renamed from: f */
    public int f12807f;

    /* renamed from: h */
    public boolean f12809h;

    /* renamed from: i */
    public Paint f12810i;

    /* renamed from: j */
    public Rect f12811j;

    /* renamed from: e */
    public boolean f12806e = true;

    /* renamed from: g */
    public int f12808g = -1;

    public C4366dF(Context context, z6 z6Var, p7<Bitmap> p7Var, int i, int i2, Bitmap bitmap) {
        C4363dC dCVar = new C4363dC(new C5172gC(ComponentCallbacks2C7966jp.m43692a(context), z6Var, i, i2, p7Var, bitmap));
        C11458rl.m33503a(dCVar, "Argument must not be null");
        this.f12802a = dCVar;
    }

    @Override // com.AbstractC4364dD
    /* renamed from: a */
    public void mo56006a() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        C5170gA gAVar = this.f12802a.f12801a.f15394j;
        if ((gAVar != null ? gAVar.f15381e : -1) == this.f12802a.f12801a.f15385a.mo57241b() - 1) {
            this.f12807f++;
        }
        int i = this.f12808g;
        if (i != -1 && this.f12807f >= i) {
            stop();
        }
    }

    /* renamed from: b */
    public Bitmap m56005b() {
        return this.f12802a.f12801a.f15397m;
    }

    /* renamed from: c */
    public final Paint m56004c() {
        if (this.f12810i == null) {
            this.f12810i = new Paint(2);
        }
        return this.f12810i;
    }

    /* renamed from: d */
    public final void m56003d() {
        C11458rl.m33497a(!this.f12805d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f12802a.f12801a.f15385a.mo57241b() != 1) {
            if (!this.f12803b) {
                this.f12803b = true;
                C5172gC gCVar = this.f12802a.f12801a;
                if (gCVar.f15395k) {
                    throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
                } else if (!gCVar.f15387c.contains(this)) {
                    boolean isEmpty = gCVar.f15387c.isEmpty();
                    gCVar.f15387c.add(this);
                    if (isEmpty && !gCVar.f15390f) {
                        gCVar.f15390f = true;
                        gCVar.f15395k = false;
                        gCVar.m52390a();
                    }
                } else {
                    throw new IllegalStateException("Cannot subscribe twice in a row");
                }
            } else {
                return;
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!this.f12805d) {
            if (this.f12809h) {
                int intrinsicWidth = getIntrinsicWidth();
                int intrinsicHeight = getIntrinsicHeight();
                Rect bounds = getBounds();
                if (this.f12811j == null) {
                    this.f12811j = new Rect();
                }
                Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f12811j);
                this.f12809h = false;
            }
            C5172gC gCVar = this.f12802a.f12801a;
            C5170gA gAVar = gCVar.f15394j;
            if (gAVar != null) {
                bitmap = gAVar.f15383g;
            } else {
                bitmap = gCVar.f15397m;
            }
            if (this.f12811j == null) {
                this.f12811j = new Rect();
            }
            canvas.drawBitmap(bitmap, (Rect) null, this.f12811j, m56004c());
        }
    }

    /* renamed from: e */
    public final void m56002e() {
        this.f12803b = false;
        C5172gC gCVar = this.f12802a.f12801a;
        gCVar.f15387c.remove(this);
        if (gCVar.f15387c.isEmpty()) {
            gCVar.f15390f = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f12802a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f12802a.f12801a.f15401q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f12802a.f12801a.f15400p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f12803b;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f12809h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m56004c().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m56004c().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C11458rl.m33497a(!this.f12805d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f12806e = z;
        if (!z) {
            m56002e();
        } else if (this.f12804c) {
            m56003d();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f12804c = true;
        this.f12807f = 0;
        if (this.f12806e) {
            m56003d();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f12804c = false;
        m56002e();
    }

    public C4366dF(C4363dC dCVar) {
        C11458rl.m33503a(dCVar, "Argument must not be null");
        this.f12802a = dCVar;
    }
}
