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
import com.google.android.material.C3846R;
import com.google.android.material.internal.C3947l;
import com.google.android.material.p207f.MaterialResources;
import com.google.android.material.p208g.RippleUtils;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.button.b */
/* loaded from: classes.dex */
public class MaterialButtonHelper {

    /* renamed from: a */
    private static final float f21993a = 1.0E-5f;

    /* renamed from: b */
    private static final int f21994b = -1;

    /* renamed from: c */
    private static final boolean f21995c;

    /* renamed from: d */
    private final MaterialButton f21996d;

    /* renamed from: e */
    private int f21997e;

    /* renamed from: f */
    private int f21998f;

    /* renamed from: g */
    private int f21999g;

    /* renamed from: h */
    private int f22000h;

    /* renamed from: i */
    private int f22001i;

    /* renamed from: j */
    private int f22002j;
    @Nullable

    /* renamed from: k */
    private PorterDuff.Mode f22003k;
    @Nullable

    /* renamed from: l */
    private ColorStateList f22004l;
    @Nullable

    /* renamed from: m */
    private ColorStateList f22005m;
    @Nullable

    /* renamed from: n */
    private ColorStateList f22006n;
    @Nullable

    /* renamed from: r */
    private GradientDrawable f22010r;
    @Nullable

    /* renamed from: s */
    private Drawable f22011s;
    @Nullable

    /* renamed from: t */
    private GradientDrawable f22012t;
    @Nullable

    /* renamed from: u */
    private Drawable f22013u;
    @Nullable

    /* renamed from: v */
    private GradientDrawable f22014v;
    @Nullable

    /* renamed from: w */
    private GradientDrawable f22015w;
    @Nullable

    /* renamed from: x */
    private GradientDrawable f22016x;

    /* renamed from: o */
    private final Paint f22007o = new Paint(1);

    /* renamed from: p */
    private final Rect f22008p = new Rect();

    /* renamed from: q */
    private final RectF f22009q = new RectF();

    /* renamed from: y */
    private boolean f22017y = false;

    static {
        f21995c = Build.VERSION.SDK_INT >= 21;
    }

    public MaterialButtonHelper(MaterialButton materialButton) {
        this.f21996d = materialButton;
    }

    /* renamed from: a */
    public void m15240a(TypedArray typedArray) {
        int i = 0;
        this.f21997e = typedArray.getDimensionPixelOffset(C3846R.styleable.MaterialButton_android_insetLeft, 0);
        this.f21998f = typedArray.getDimensionPixelOffset(C3846R.styleable.MaterialButton_android_insetRight, 0);
        this.f21999g = typedArray.getDimensionPixelOffset(C3846R.styleable.MaterialButton_android_insetTop, 0);
        this.f22000h = typedArray.getDimensionPixelOffset(C3846R.styleable.MaterialButton_android_insetBottom, 0);
        this.f22001i = typedArray.getDimensionPixelSize(C3846R.styleable.MaterialButton_cornerRadius, 0);
        this.f22002j = typedArray.getDimensionPixelSize(C3846R.styleable.MaterialButton_strokeWidth, 0);
        this.f22003k = C3947l.m14626a(typedArray.getInt(C3846R.styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f22004l = MaterialResources.m14973a(this.f21996d.getContext(), typedArray, C3846R.styleable.MaterialButton_backgroundTint);
        this.f22005m = MaterialResources.m14973a(this.f21996d.getContext(), typedArray, C3846R.styleable.MaterialButton_strokeColor);
        this.f22006n = MaterialResources.m14973a(this.f21996d.getContext(), typedArray, C3846R.styleable.MaterialButton_rippleColor);
        this.f22007o.setStyle(Paint.Style.STROKE);
        this.f22007o.setStrokeWidth(this.f22002j);
        Paint paint = this.f22007o;
        ColorStateList colorStateList = this.f22005m;
        if (colorStateList != null) {
            i = colorStateList.getColorForState(this.f21996d.getDrawableState(), 0);
        }
        paint.setColor(i);
        int w = ViewCompat.m35179w(this.f21996d);
        int paddingTop = this.f21996d.getPaddingTop();
        int x = ViewCompat.m35178x(this.f21996d);
        int paddingBottom = this.f21996d.getPaddingBottom();
        this.f21996d.setInternalBackground(f21995c ? m15223k() : m15225i());
        ViewCompat.m35248b(this.f21996d, w + this.f21997e, paddingTop + this.f21999g, x + this.f21998f, paddingBottom + this.f22000h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15244a() {
        this.f22017y = true;
        this.f21996d.setSupportBackgroundTintList(this.f22004l);
        this.f21996d.setSupportBackgroundTintMode(this.f22003k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m15236b() {
        return this.f22017y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15239a(@Nullable Canvas canvas) {
        if (canvas != null && this.f22005m != null && this.f22002j > 0) {
            this.f22008p.set(this.f21996d.getBackground().getBounds());
            this.f22009q.set(this.f22008p.left + (this.f22002j / 2.0f) + this.f21997e, this.f22008p.top + (this.f22002j / 2.0f) + this.f21999g, (this.f22008p.right - (this.f22002j / 2.0f)) - this.f21998f, (this.f22008p.bottom - (this.f22002j / 2.0f)) - this.f22000h);
            float f = this.f22001i - (this.f22002j / 2.0f);
            canvas.drawRoundRect(this.f22009q, f, f, this.f22007o);
        }
    }

    /* renamed from: i */
    private Drawable m15225i() {
        this.f22010r = new GradientDrawable();
        this.f22010r.setCornerRadius(this.f22001i + f21993a);
        this.f22010r.setColor(-1);
        this.f22011s = DrawableCompat.m35677g(this.f22010r);
        DrawableCompat.m35688a(this.f22011s, this.f22004l);
        PorterDuff.Mode mode = this.f22003k;
        if (mode != null) {
            DrawableCompat.m35685a(this.f22011s, mode);
        }
        this.f22012t = new GradientDrawable();
        this.f22012t.setCornerRadius(this.f22001i + f21993a);
        this.f22012t.setColor(-1);
        this.f22013u = DrawableCompat.m35677g(this.f22012t);
        DrawableCompat.m35688a(this.f22013u, this.f22006n);
        return m15237a(new LayerDrawable(new Drawable[]{this.f22011s, this.f22013u}));
    }

    /* renamed from: a */
    private InsetDrawable m15237a(Drawable drawable) {
        return new InsetDrawable(drawable, this.f21997e, this.f21999g, this.f21998f, this.f22000h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15241a(@Nullable ColorStateList colorStateList) {
        if (this.f22004l != colorStateList) {
            this.f22004l = colorStateList;
            if (f21995c) {
                m15224j();
                return;
            }
            Drawable drawable = this.f22011s;
            if (drawable != null) {
                DrawableCompat.m35688a(drawable, this.f22004l);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList m15233c() {
        return this.f22004l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15238a(@Nullable PorterDuff.Mode mode) {
        PorterDuff.Mode mode2;
        if (this.f22003k != mode) {
            this.f22003k = mode;
            if (f21995c) {
                m15224j();
                return;
            }
            Drawable drawable = this.f22011s;
            if (drawable != null && (mode2 = this.f22003k) != null) {
                DrawableCompat.m35685a(drawable, mode2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode m15230d() {
        return this.f22003k;
    }

    /* renamed from: j */
    private void m15224j() {
        GradientDrawable gradientDrawable = this.f22014v;
        if (gradientDrawable != null) {
            DrawableCompat.m35688a(gradientDrawable, this.f22004l);
            PorterDuff.Mode mode = this.f22003k;
            if (mode != null) {
                DrawableCompat.m35685a(this.f22014v, mode);
            }
        }
    }

    @TargetApi(21)
    /* renamed from: k */
    private Drawable m15223k() {
        this.f22014v = new GradientDrawable();
        this.f22014v.setCornerRadius(this.f22001i + f21993a);
        this.f22014v.setColor(-1);
        m15224j();
        this.f22015w = new GradientDrawable();
        this.f22015w.setCornerRadius(this.f22001i + f21993a);
        this.f22015w.setColor(0);
        this.f22015w.setStroke(this.f22002j, this.f22005m);
        InsetDrawable a = m15237a(new LayerDrawable(new Drawable[]{this.f22014v, this.f22015w}));
        this.f22016x = new GradientDrawable();
        this.f22016x.setCornerRadius(this.f22001i + f21993a);
        this.f22016x.setColor(-1);
        return new MaterialButtonBackgroundDrawable(RippleUtils.m14863a(this.f22006n), a, this.f22016x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15242a(int i, int i2) {
        GradientDrawable gradientDrawable = this.f22016x;
        if (gradientDrawable != null) {
            gradientDrawable.setBounds(this.f21997e, this.f21999g, i2 - this.f21998f, i - this.f22000h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15243a(int i) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        if (f21995c && (gradientDrawable2 = this.f22014v) != null) {
            gradientDrawable2.setColor(i);
        } else if (!f21995c && (gradientDrawable = this.f22010r) != null) {
            gradientDrawable.setColor(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15234b(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f22006n != colorStateList) {
            this.f22006n = colorStateList;
            if (f21995c && (this.f21996d.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f21996d.getBackground()).setColor(colorStateList);
            } else if (!f21995c && (drawable = this.f22013u) != null) {
                DrawableCompat.m35688a(drawable, colorStateList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: e */
    public ColorStateList m15229e() {
        return this.f22006n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m15231c(@Nullable ColorStateList colorStateList) {
        if (this.f22005m != colorStateList) {
            this.f22005m = colorStateList;
            Paint paint = this.f22007o;
            int i = 0;
            if (colorStateList != null) {
                i = colorStateList.getColorForState(this.f21996d.getDrawableState(), 0);
            }
            paint.setColor(i);
            m15222l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: f */
    public ColorStateList m15228f() {
        return this.f22005m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15235b(int i) {
        if (this.f22002j != i) {
            this.f22002j = i;
            this.f22007o.setStrokeWidth(i);
            m15222l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m15227g() {
        return this.f22002j;
    }

    /* renamed from: l */
    private void m15222l() {
        if (f21995c && this.f22015w != null) {
            this.f21996d.setInternalBackground(m15223k());
        } else if (!f21995c) {
            this.f21996d.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m15232c(int i) {
        GradientDrawable gradientDrawable;
        if (this.f22001i != i) {
            this.f22001i = i;
            if (f21995c && this.f22014v != null && this.f22015w != null && this.f22016x != null) {
                if (Build.VERSION.SDK_INT == 21) {
                    GradientDrawable n = m15220n();
                    float f = i + f21993a;
                    n.setCornerRadius(f);
                    m15221m().setCornerRadius(f);
                }
                GradientDrawable gradientDrawable2 = this.f22014v;
                float f2 = i + f21993a;
                gradientDrawable2.setCornerRadius(f2);
                this.f22015w.setCornerRadius(f2);
                this.f22016x.setCornerRadius(f2);
            } else if (!f21995c && (gradientDrawable = this.f22010r) != null && this.f22012t != null) {
                float f3 = i + f21993a;
                gradientDrawable.setCornerRadius(f3);
                this.f22012t.setCornerRadius(f3);
                this.f21996d.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m15226h() {
        return this.f22001i;
    }

    @Nullable
    /* renamed from: m */
    private GradientDrawable m15221m() {
        if (!f21995c || this.f21996d.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ((LayerDrawable) ((InsetDrawable) ((RippleDrawable) this.f21996d.getBackground()).getDrawable(0)).getDrawable()).getDrawable(1);
    }

    @Nullable
    /* renamed from: n */
    private GradientDrawable m15220n() {
        if (!f21995c || this.f21996d.getBackground() == null) {
            return null;
        }
        return (GradientDrawable) ((LayerDrawable) ((InsetDrawable) ((RippleDrawable) this.f21996d.getBackground()).getDrawable(0)).getDrawable()).getDrawable(0);
    }
}
