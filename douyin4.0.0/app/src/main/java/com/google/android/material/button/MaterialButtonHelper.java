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
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C4209R;
import com.google.android.material.internal.C4310l;
import com.google.android.material.p227f.MaterialResources;
import com.google.android.material.p228g.RippleUtils;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.button.b */
/* loaded from: classes.dex */
public class MaterialButtonHelper {

    /* renamed from: a */
    private static final float f24019a = 1.0E-5f;

    /* renamed from: b */
    private static final int f24020b = -1;

    /* renamed from: c */
    private static final boolean f24021c;

    /* renamed from: d */
    private final MaterialButton f24022d;

    /* renamed from: e */
    private int f24023e;

    /* renamed from: f */
    private int f24024f;

    /* renamed from: g */
    private int f24025g;

    /* renamed from: h */
    private int f24026h;

    /* renamed from: i */
    private int f24027i;

    /* renamed from: j */
    private int f24028j;
    @Nullable

    /* renamed from: k */
    private PorterDuff.Mode f24029k;
    @Nullable

    /* renamed from: l */
    private ColorStateList f24030l;
    @Nullable

    /* renamed from: m */
    private ColorStateList f24031m;
    @Nullable

    /* renamed from: n */
    private ColorStateList f24032n;
    @Nullable

    /* renamed from: r */
    private GradientDrawable f24036r;
    @Nullable

    /* renamed from: s */
    private Drawable f24037s;
    @Nullable

    /* renamed from: t */
    private GradientDrawable f24038t;
    @Nullable

    /* renamed from: u */
    private Drawable f24039u;
    @Nullable

    /* renamed from: v */
    private GradientDrawable f24040v;
    @Nullable

    /* renamed from: w */
    private GradientDrawable f24041w;
    @Nullable

    /* renamed from: x */
    private GradientDrawable f24042x;

    /* renamed from: o */
    private final Paint f24033o = new Paint(1);

    /* renamed from: p */
    private final Rect f24034p = new Rect();

    /* renamed from: q */
    private final RectF f24035q = new RectF();

    /* renamed from: y */
    private boolean f24043y = false;

    static {
        f24021c = Build.VERSION.SDK_INT >= 21;
    }

    public MaterialButtonHelper(MaterialButton materialButton) {
        this.f24022d = materialButton;
    }

    /* renamed from: a */
    public void m17825a(TypedArray typedArray) {
        int i = 0;
        this.f24023e = typedArray.getDimensionPixelOffset(C4209R.styleable.MaterialButton_android_insetLeft, 0);
        this.f24024f = typedArray.getDimensionPixelOffset(C4209R.styleable.MaterialButton_android_insetRight, 0);
        this.f24025g = typedArray.getDimensionPixelOffset(C4209R.styleable.MaterialButton_android_insetTop, 0);
        this.f24026h = typedArray.getDimensionPixelOffset(C4209R.styleable.MaterialButton_android_insetBottom, 0);
        this.f24027i = typedArray.getDimensionPixelSize(C4209R.styleable.MaterialButton_cornerRadius, 0);
        this.f24028j = typedArray.getDimensionPixelSize(C4209R.styleable.MaterialButton_strokeWidth, 0);
        this.f24029k = C4310l.m17211a(typedArray.getInt(C4209R.styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f24030l = MaterialResources.m17558a(this.f24022d.getContext(), typedArray, C4209R.styleable.MaterialButton_backgroundTint);
        this.f24031m = MaterialResources.m17558a(this.f24022d.getContext(), typedArray, C4209R.styleable.MaterialButton_strokeColor);
        this.f24032n = MaterialResources.m17558a(this.f24022d.getContext(), typedArray, C4209R.styleable.MaterialButton_rippleColor);
        this.f24033o.setStyle(Paint.Style.STROKE);
        this.f24033o.setStrokeWidth(this.f24028j);
        Paint paint = this.f24033o;
        ColorStateList colorStateList = this.f24031m;
        if (colorStateList != null) {
            i = colorStateList.getColorForState(this.f24022d.getDrawableState(), 0);
        }
        paint.setColor(i);
        int w = ViewCompat.m38941w(this.f24022d);
        int paddingTop = this.f24022d.getPaddingTop();
        int x = ViewCompat.m38940x(this.f24022d);
        int paddingBottom = this.f24022d.getPaddingBottom();
        this.f24022d.setInternalBackground(f24021c ? m17808k() : m17810i());
        ViewCompat.m39010b(this.f24022d, w + this.f24023e, paddingTop + this.f24025g, x + this.f24024f, paddingBottom + this.f24026h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17829a() {
        this.f24043y = true;
        this.f24022d.setSupportBackgroundTintList(this.f24030l);
        this.f24022d.setSupportBackgroundTintMode(this.f24029k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m17821b() {
        return this.f24043y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17824a(@Nullable Canvas canvas) {
        if (canvas != null && this.f24031m != null && this.f24028j > 0) {
            this.f24034p.set(this.f24022d.getBackground().getBounds());
            this.f24035q.set(this.f24034p.left + (this.f24028j / 2.0f) + this.f24023e, this.f24034p.top + (this.f24028j / 2.0f) + this.f24025g, (this.f24034p.right - (this.f24028j / 2.0f)) - this.f24024f, (this.f24034p.bottom - (this.f24028j / 2.0f)) - this.f24026h);
            float f = this.f24027i - (this.f24028j / 2.0f);
            canvas.drawRoundRect(this.f24035q, f, f, this.f24033o);
        }
    }

    /* renamed from: i */
    private Drawable m17810i() {
        this.f24036r = new GradientDrawable();
        this.f24036r.setCornerRadius(this.f24027i + f24019a);
        this.f24036r.setColor(-1);
        this.f24037s = DrawableCompat.m39476g(this.f24036r);
        DrawableCompat.m39487a(this.f24037s, this.f24030l);
        PorterDuff.Mode mode = this.f24029k;
        if (mode != null) {
            DrawableCompat.m39484a(this.f24037s, mode);
        }
        this.f24038t = new GradientDrawable();
        this.f24038t.setCornerRadius(this.f24027i + f24019a);
        this.f24038t.setColor(-1);
        this.f24039u = DrawableCompat.m39476g(this.f24038t);
        DrawableCompat.m39487a(this.f24039u, this.f24032n);
        return m17822a(new LayerDrawable(new Drawable[]{this.f24037s, this.f24039u}));
    }

    /* renamed from: a */
    private InsetDrawable m17822a(Drawable drawable) {
        return new InsetDrawable(drawable, this.f24023e, this.f24025g, this.f24024f, this.f24026h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17826a(@Nullable ColorStateList colorStateList) {
        if (this.f24030l != colorStateList) {
            this.f24030l = colorStateList;
            if (f24021c) {
                m17809j();
                return;
            }
            Drawable drawable = this.f24037s;
            if (drawable != null) {
                DrawableCompat.m39487a(drawable, this.f24030l);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList m17818c() {
        return this.f24030l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17823a(@Nullable PorterDuff.Mode mode) {
        PorterDuff.Mode mode2;
        if (this.f24029k != mode) {
            this.f24029k = mode;
            if (f24021c) {
                m17809j();
                return;
            }
            Drawable drawable = this.f24037s;
            if (drawable != null && (mode2 = this.f24029k) != null) {
                DrawableCompat.m39484a(drawable, mode2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode m17815d() {
        return this.f24029k;
    }

    /* renamed from: j */
    private void m17809j() {
        GradientDrawable gradientDrawable = this.f24040v;
        if (gradientDrawable != null) {
            DrawableCompat.m39487a(gradientDrawable, this.f24030l);
            PorterDuff.Mode mode = this.f24029k;
            if (mode != null) {
                DrawableCompat.m39484a(this.f24040v, mode);
            }
        }
    }

    @TargetApi(21)
    /* renamed from: k */
    private Drawable m17808k() {
        this.f24040v = new GradientDrawable();
        this.f24040v.setCornerRadius(this.f24027i + f24019a);
        this.f24040v.setColor(-1);
        m17809j();
        this.f24041w = new GradientDrawable();
        this.f24041w.setCornerRadius(this.f24027i + f24019a);
        this.f24041w.setColor(0);
        this.f24041w.setStroke(this.f24028j, this.f24031m);
        InsetDrawable a = m17822a(new LayerDrawable(new Drawable[]{this.f24040v, this.f24041w}));
        this.f24042x = new GradientDrawable();
        this.f24042x.setCornerRadius(this.f24027i + f24019a);
        this.f24042x.setColor(-1);
        return new MaterialButtonBackgroundDrawable(RippleUtils.m17448a(this.f24032n), a, this.f24042x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17827a(int i, int i2) {
        GradientDrawable gradientDrawable = this.f24042x;
        if (gradientDrawable != null) {
            gradientDrawable.setBounds(this.f24023e, this.f24025g, i2 - this.f24024f, i - this.f24026h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17828a(int i) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        if (f24021c && (gradientDrawable2 = this.f24040v) != null) {
            gradientDrawable2.setColor(i);
        } else if (!f24021c && (gradientDrawable = this.f24036r) != null) {
            gradientDrawable.setColor(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m17819b(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f24032n != colorStateList) {
            this.f24032n = colorStateList;
            if (f24021c && (this.f24022d.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f24022d.getBackground()).setColor(colorStateList);
            } else if (!f24021c && (drawable = this.f24039u) != null) {
                DrawableCompat.m39487a(drawable, colorStateList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: e */
    public ColorStateList m17814e() {
        return this.f24032n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m17816c(@Nullable ColorStateList colorStateList) {
        if (this.f24031m != colorStateList) {
            this.f24031m = colorStateList;
            Paint paint = this.f24033o;
            int i = 0;
            if (colorStateList != null) {
                i = colorStateList.getColorForState(this.f24022d.getDrawableState(), 0);
            }
            paint.setColor(i);
            m17807l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: f */
    public ColorStateList m17813f() {
        return this.f24031m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m17820b(int i) {
        if (this.f24028j != i) {
            this.f24028j = i;
            this.f24033o.setStrokeWidth(i);
            m17807l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m17812g() {
        return this.f24028j;
    }

    /* renamed from: l */
    private void m17807l() {
        if (f24021c && this.f24041w != null) {
            this.f24022d.setInternalBackground(m17808k());
        } else if (!f24021c) {
            this.f24022d.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m17817c(int i) {
        GradientDrawable gradientDrawable;
        if (this.f24027i != i) {
            this.f24027i = i;
            if (f24021c && this.f24040v != null && this.f24041w != null && this.f24042x != null) {
                if (Build.VERSION.SDK_INT == 21) {
                    GradientDrawable n = m17805n();
                    float f = i + f24019a;
                    n.setCornerRadius(f);
                    m17806m().setCornerRadius(f);
                }
                GradientDrawable gradientDrawable2 = this.f24040v;
                float f2 = i + f24019a;
                gradientDrawable2.setCornerRadius(f2);
                this.f24041w.setCornerRadius(f2);
                this.f24042x.setCornerRadius(f2);
            } else if (!f24021c && (gradientDrawable = this.f24036r) != null && this.f24038t != null) {
                float f3 = i + f24019a;
                gradientDrawable.setCornerRadius(f3);
                this.f24038t.setCornerRadius(f3);
                this.f24022d.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m17811h() {
        return this.f24027i;
    }

    @Nullable
    /* renamed from: m */
    private GradientDrawable m17806m() {
        if (!f24021c || this.f24022d.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ((LayerDrawable) ((InsetDrawable) ((RippleDrawable) this.f24022d.getBackground()).getDrawable(0)).getDrawable()).getDrawable(1);
    }

    @Nullable
    /* renamed from: n */
    private GradientDrawable m17805n() {
        if (!f24021c || this.f24022d.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ((LayerDrawable) ((InsetDrawable) ((RippleDrawable) this.f24022d.getBackground()).getDrawable(0)).getDrawable()).getDrawable(0);
    }
}
