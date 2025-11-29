package com.google.android.material.button;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.a;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MaterialButtonHelper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b {
    private static final float w = 1.0E-5f;
    private static final int x = -1;
    private static final boolean y;

    /* renamed from: a  reason: collision with root package name */
    private final MaterialButton f6821a;

    /* renamed from: b  reason: collision with root package name */
    private int f6822b;

    /* renamed from: c  reason: collision with root package name */
    private int f6823c;

    /* renamed from: d  reason: collision with root package name */
    private int f6824d;
    private int e;
    private int f;
    private int g;
    @Nullable
    private PorterDuff.Mode h;
    @Nullable
    private ColorStateList i;
    @Nullable
    private ColorStateList j;
    @Nullable
    private ColorStateList k;
    @Nullable
    private GradientDrawable o;
    @Nullable
    private Drawable p;
    @Nullable
    private GradientDrawable q;
    @Nullable
    private Drawable r;
    @Nullable
    private GradientDrawable s;
    @Nullable
    private GradientDrawable t;
    @Nullable
    private GradientDrawable u;
    private final Paint l = new Paint(1);
    private final Rect m = new Rect();
    private final RectF n = new RectF();
    private boolean v = false;

    static {
        y = Build.VERSION.SDK_INT >= 21;
    }

    public b(MaterialButton materialButton) {
        this.f6821a = materialButton;
    }

    private Drawable i() {
        this.o = new GradientDrawable();
        this.o.setCornerRadius(this.f + w);
        this.o.setColor(-1);
        this.p = a.i(this.o);
        a.a(this.p, this.i);
        PorterDuff.Mode mode = this.h;
        if (mode != null) {
            a.a(this.p, mode);
        }
        this.q = new GradientDrawable();
        this.q.setCornerRadius(this.f + w);
        this.q.setColor(-1);
        this.r = a.i(this.q);
        a.a(this.r, this.k);
        return a(new LayerDrawable(new Drawable[]{this.p, this.r}));
    }

    @TargetApi(21)
    private Drawable j() {
        this.s = new GradientDrawable();
        this.s.setCornerRadius(this.f + w);
        this.s.setColor(-1);
        n();
        this.t = new GradientDrawable();
        this.t.setCornerRadius(this.f + w);
        this.t.setColor(0);
        this.t.setStroke(this.g, this.j);
        InsetDrawable a2 = a(new LayerDrawable(new Drawable[]{this.s, this.t}));
        this.u = new GradientDrawable();
        this.u.setCornerRadius(this.f + w);
        this.u.setColor(-1);
        return new a(com.google.android.material.g.a.a(this.k), a2, this.u);
    }

    @Nullable
    private GradientDrawable k() {
        if (!y || this.f6821a.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ((LayerDrawable) ((InsetDrawable) ((RippleDrawable) this.f6821a.getBackground()).getDrawable(0)).getDrawable()).getDrawable(0);
    }

    @Nullable
    private GradientDrawable l() {
        if (!y || this.f6821a.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ((LayerDrawable) ((InsetDrawable) ((RippleDrawable) this.f6821a.getBackground()).getDrawable(0)).getDrawable()).getDrawable(1);
    }

    private void m() {
        if (y && this.t != null) {
            this.f6821a.setInternalBackground(j());
        } else if (!y) {
            this.f6821a.invalidate();
        }
    }

    private void n() {
        GradientDrawable gradientDrawable = this.s;
        if (gradientDrawable != null) {
            a.a(gradientDrawable, this.i);
            PorterDuff.Mode mode = this.h;
            if (mode != null) {
                a.a(this.s, mode);
            }
        }
    }

    public void a(TypedArray typedArray) {
        int i = 0;
        this.f6822b = typedArray.getDimensionPixelOffset(R.styleable.MaterialButton_android_insetLeft, 0);
        this.f6823c = typedArray.getDimensionPixelOffset(R.styleable.MaterialButton_android_insetRight, 0);
        this.f6824d = typedArray.getDimensionPixelOffset(R.styleable.MaterialButton_android_insetTop, 0);
        this.e = typedArray.getDimensionPixelOffset(R.styleable.MaterialButton_android_insetBottom, 0);
        this.f = typedArray.getDimensionPixelSize(R.styleable.MaterialButton_cornerRadius, 0);
        this.g = typedArray.getDimensionPixelSize(R.styleable.MaterialButton_strokeWidth, 0);
        this.h = l.a(typedArray.getInt(R.styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.i = com.google.android.material.f.a.a(this.f6821a.getContext(), typedArray, R.styleable.MaterialButton_backgroundTint);
        this.j = com.google.android.material.f.a.a(this.f6821a.getContext(), typedArray, R.styleable.MaterialButton_strokeColor);
        this.k = com.google.android.material.f.a.a(this.f6821a.getContext(), typedArray, R.styleable.MaterialButton_rippleColor);
        this.l.setStyle(Paint.Style.STROKE);
        this.l.setStrokeWidth(this.g);
        Paint paint = this.l;
        ColorStateList colorStateList = this.j;
        if (colorStateList != null) {
            i = colorStateList.getColorForState(this.f6821a.getDrawableState(), 0);
        }
        paint.setColor(i);
        int J = ViewCompat.J(this.f6821a);
        int paddingTop = this.f6821a.getPaddingTop();
        int I = ViewCompat.I(this.f6821a);
        int paddingBottom = this.f6821a.getPaddingBottom();
        this.f6821a.setInternalBackground(y ? j() : i());
        ViewCompat.b(this.f6821a, J + this.f6822b, paddingTop + this.f6824d, I + this.f6823c, paddingBottom + this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public ColorStateList b() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(@Nullable ColorStateList colorStateList) {
        if (this.i != colorStateList) {
            this.i = colorStateList;
            if (y) {
                n();
                return;
            }
            Drawable drawable = this.p;
            if (drawable != null) {
                a.a(drawable, this.i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList e() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode f() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        this.v = true;
        this.f6821a.setSupportBackgroundTintList(this.i);
        this.f6821a.setSupportBackgroundTintMode(this.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(@Nullable ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            Paint paint = this.l;
            int i = 0;
            if (colorStateList != null) {
                i = colorStateList.getColorForState(this.f6821a.getDrawableState(), 0);
            }
            paint.setColor(i);
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public ColorStateList c() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i) {
        GradientDrawable gradientDrawable;
        if (this.f != i) {
            this.f = i;
            if (y && this.s != null && this.t != null && this.u != null) {
                if (Build.VERSION.SDK_INT == 21) {
                    GradientDrawable k = k();
                    float f = i + w;
                    k.setCornerRadius(f);
                    l().setCornerRadius(f);
                }
                GradientDrawable gradientDrawable2 = this.s;
                float f2 = i + w;
                gradientDrawable2.setCornerRadius(f2);
                this.t.setCornerRadius(f2);
                this.u.setCornerRadius(f2);
            } else if (!y && (gradientDrawable = this.o) != null && this.q != null) {
                float f3 = i + w;
                gradientDrawable.setCornerRadius(f3);
                this.q.setCornerRadius(f3);
                this.f6821a.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i) {
        if (this.g != i) {
            this.g = i;
            this.l.setStrokeWidth(i);
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable Canvas canvas) {
        if (canvas != null && this.j != null && this.g > 0) {
            this.m.set(this.f6821a.getBackground().getBounds());
            RectF rectF = this.n;
            Rect rect = this.m;
            int i = this.g;
            rectF.set(rect.left + (i / 2.0f) + this.f6822b, rect.top + (i / 2.0f) + this.f6824d, (rect.right - (i / 2.0f)) - this.f6823c, (rect.bottom - (i / 2.0f)) - this.e);
            float f = this.f - (this.g / 2.0f);
            canvas.drawRoundRect(this.n, f, f, this.l);
        }
    }

    private InsetDrawable a(Drawable drawable) {
        return new InsetDrawable(drawable, this.f6822b, this.f6824d, this.f6823c, this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable PorterDuff.Mode mode) {
        PorterDuff.Mode mode2;
        if (this.h != mode) {
            this.h = mode;
            if (y) {
                n();
                return;
            }
            Drawable drawable = this.p;
            if (drawable != null && (mode2 = this.h) != null) {
                a.a(drawable, mode2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, int i2) {
        GradientDrawable gradientDrawable = this.u;
        if (gradientDrawable != null) {
            gradientDrawable.setBounds(this.f6822b, this.f6824d, i2 - this.f6823c, i - this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        if (y && (gradientDrawable2 = this.s) != null) {
            gradientDrawable2.setColor(i);
        } else if (!y && (gradientDrawable = this.o) != null) {
            gradientDrawable.setColor(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        if (this.k != colorStateList) {
            this.k = colorStateList;
            if (y && (this.f6821a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f6821a.getBackground()).setColor(colorStateList);
            } else if (!y && (drawable = this.r) != null) {
                a.a(drawable, colorStateList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f;
    }
}
