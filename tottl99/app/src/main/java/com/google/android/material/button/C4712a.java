package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.core.graphics.drawable.C0474a;
import com.google.android.material.internal.C4865s;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p178w.C2575a;
import p063c.p118i.p119a.p166b.p178w.C2578b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2612p;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.button.a */
/* loaded from: classes.dex */
public class C4712a {

    /* renamed from: a */
    private static final boolean f18301a;

    /* renamed from: b */
    private final MaterialButton f18302b;

    /* renamed from: c */
    private C2596m f18303c;

    /* renamed from: d */
    private int f18304d;

    /* renamed from: e */
    private int f18305e;

    /* renamed from: f */
    private int f18306f;

    /* renamed from: g */
    private int f18307g;

    /* renamed from: h */
    private int f18308h;

    /* renamed from: i */
    private int f18309i;

    /* renamed from: j */
    private PorterDuff.Mode f18310j;

    /* renamed from: k */
    private ColorStateList f18311k;

    /* renamed from: l */
    private ColorStateList f18312l;

    /* renamed from: m */
    private ColorStateList f18313m;

    /* renamed from: n */
    private Drawable f18314n;

    /* renamed from: o */
    private boolean f18315o = false;

    /* renamed from: p */
    private boolean f18316p = false;

    /* renamed from: q */
    private boolean f18317q = false;

    /* renamed from: r */
    private boolean f18318r;

    /* renamed from: s */
    private LayerDrawable f18319s;

    /* renamed from: t */
    private int f18320t;

    static {
        f18301a = Build.VERSION.SDK_INT >= 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4712a(MaterialButton materialButton, C2596m c2596m) {
        this.f18302b = materialButton;
        this.f18303c = c2596m;
    }

    /* renamed from: E */
    private void m20796E(int i, int i2) {
        int m6259G = C1132w.m6259G(this.f18302b);
        int paddingTop = this.f18302b.getPaddingTop();
        int m6257F = C1132w.m6257F(this.f18302b);
        int paddingBottom = this.f18302b.getPaddingBottom();
        int i3 = this.f18306f;
        int i4 = this.f18307g;
        this.f18307g = i2;
        this.f18306f = i;
        if (!this.f18316p) {
            m20797F();
        }
        C1132w.m6252C0(this.f18302b, m6259G, (paddingTop + i) - i3, m6257F, (paddingBottom + i2) - i4);
    }

    /* renamed from: F */
    private void m20797F() {
        this.f18302b.setInternalBackground(m20801a());
        C2588h mo16590f = mo16590f();
        if (mo16590f != null) {
            mo16590f.mo9302Z(this.f18320t);
        }
    }

    /* renamed from: G */
    private void m20798G(C2596m c2596m) {
        if (mo16590f() != null) {
            mo16590f().setShapeAppearanceModel(c2596m);
        }
        if (m20803n() != null) {
            m20803n().setShapeAppearanceModel(c2596m);
        }
        if (mo16589e() != null) {
            mo16589e().setShapeAppearanceModel(c2596m);
        }
    }

    /* renamed from: I */
    private void m20799I() {
        C2588h mo16590f = mo16590f();
        C2588h m20803n = m20803n();
        if (mo16590f != null) {
            mo16590f.mo9321k0(this.f18309i, this.f18312l);
            if (m20803n == null) {
                return;
            }
            m20803n.mo9320j0(this.f18309i, this.f18315o ? C2559a.m12741d(this.f18302b, C2531b.f10907s) : 0);
        }
    }

    /* renamed from: J */
    private InsetDrawable m20800J(Drawable drawable) {
        return new InsetDrawable(drawable, this.f18304d, this.f18306f, this.f18305e, this.f18307g);
    }

    /* renamed from: a */
    private Drawable m20801a() {
        C2588h c2588h = new C2588h(this.f18303c);
        c2588h.mo9296P(this.f18302b.getContext());
        C0474a.m2575o(c2588h, this.f18311k);
        PorterDuff.Mode mode = this.f18310j;
        if (mode != null) {
            C0474a.m2576p(c2588h, mode);
        }
        c2588h.mo9321k0(this.f18309i, this.f18312l);
        C2588h c2588h2 = new C2588h(this.f18303c);
        c2588h2.setTint(0);
        c2588h2.mo9320j0(this.f18309i, this.f18315o ? C2559a.m12741d(this.f18302b, C2531b.f10907s) : 0);
        if (f18301a) {
            C2588h c2588h3 = new C2588h(this.f18303c);
            this.f18314n = c2588h3;
            C0474a.m2574n(c2588h3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C2578b.m12805d(this.f18313m), m20800J(new LayerDrawable(new Drawable[]{c2588h2, c2588h})), this.f18314n);
            this.f18319s = rippleDrawable;
            return rippleDrawable;
        }
        C2575a c2575a = new C2575a(this.f18303c);
        this.f18314n = c2575a;
        C0474a.m2575o(c2575a, C2578b.m12805d(this.f18313m));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c2588h2, c2588h, this.f18314n});
        this.f18319s = layerDrawable;
        return m20800J(layerDrawable);
    }

    /* renamed from: g */
    private C2588h m20802g(boolean z) {
        LayerDrawable layerDrawable = this.f18319s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C2588h) (f18301a ? (LayerDrawable) ((InsetDrawable) this.f18319s.getDrawable(0)).getDrawable() : this.f18319s).getDrawable(!z ? 1 : 0);
    }

    /* renamed from: n */
    private C2588h m20803n() {
        return m20802g(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: A */
    public void mo16581A(ColorStateList colorStateList) {
        if (this.f18312l != colorStateList) {
            this.f18312l = colorStateList;
            m20799I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public void mo16582B(int i) {
        if (this.f18309i != i) {
            this.f18309i = i;
            m20799I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public void mo16583C(ColorStateList colorStateList) {
        if (this.f18311k != colorStateList) {
            this.f18311k = colorStateList;
            if (mo16590f() == null) {
                return;
            }
            C0474a.m2575o(mo16590f(), this.f18311k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public void mo16584D(PorterDuff.Mode mode) {
        if (this.f18310j != mode) {
            this.f18310j = mode;
            if (mo16590f() == null || this.f18310j == null) {
                return;
            }
            C0474a.m2576p(mo16590f(), this.f18310j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public void mo16585H(int i, int i2) {
        Drawable drawable = this.f18314n;
        if (drawable != null) {
            drawable.setBounds(this.f18304d, this.f18306f, i2 - this.f18305e, i - this.f18307g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo16586b() {
        return this.f18308h;
    }

    /* renamed from: c */
    public int mo16587c() {
        return this.f18307g;
    }

    /* renamed from: d */
    public int mo16588d() {
        return this.f18306f;
    }

    /* renamed from: e */
    public AbstractC2612p mo16589e() {
        LayerDrawable layerDrawable = this.f18319s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (AbstractC2612p) (this.f18319s.getNumberOfLayers() > 2 ? this.f18319s.getDrawable(2) : this.f18319s.getDrawable(1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C2588h mo16590f() {
        return m20802g(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public ColorStateList mo16591h() {
        return this.f18313m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C2596m mo16592i() {
        return this.f18303c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public ColorStateList mo16593j() {
        return this.f18312l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int mo16594k() {
        return this.f18309i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public ColorStateList mo16595l() {
        return this.f18311k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public PorterDuff.Mode mo16596m() {
        return this.f18310j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean mo16597o() {
        return this.f18316p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public boolean mo16598p() {
        return this.f18318r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void mo16599q(TypedArray typedArray) {
        this.f18304d = typedArray.getDimensionPixelOffset(C2541l.f11232F3, 0);
        this.f18305e = typedArray.getDimensionPixelOffset(C2541l.f11242G3, 0);
        this.f18306f = typedArray.getDimensionPixelOffset(C2541l.f11252H3, 0);
        this.f18307g = typedArray.getDimensionPixelOffset(C2541l.f11262I3, 0);
        int i = C2541l.f11302M3;
        if (typedArray.hasValue(i)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i, -1);
            this.f18308h = dimensionPixelSize;
            mo16607y(this.f18303c.mo9357w(dimensionPixelSize));
            this.f18317q = true;
        }
        this.f18309i = typedArray.getDimensionPixelSize(C2541l.f11402W3, 0);
        this.f18310j = C4865s.m21739i(typedArray.getInt(C2541l.f11292L3, -1), PorterDuff.Mode.SRC_IN);
        this.f18311k = C2569c.m12773a(this.f18302b.getContext(), typedArray, C2541l.f11282K3);
        this.f18312l = C2569c.m12773a(this.f18302b.getContext(), typedArray, C2541l.f11392V3);
        this.f18313m = C2569c.m12773a(this.f18302b.getContext(), typedArray, C2541l.f11382U3);
        this.f18318r = typedArray.getBoolean(C2541l.f11272J3, false);
        this.f18320t = typedArray.getDimensionPixelSize(C2541l.f11312N3, 0);
        int m6259G = C1132w.m6259G(this.f18302b);
        int paddingTop = this.f18302b.getPaddingTop();
        int m6257F = C1132w.m6257F(this.f18302b);
        int paddingBottom = this.f18302b.getPaddingBottom();
        if (typedArray.hasValue(C2541l.f11221E3)) {
            mo16601s();
        } else {
            m20797F();
        }
        C1132w.m6252C0(this.f18302b, m6259G + this.f18304d, paddingTop + this.f18306f, m6257F + this.f18305e, paddingBottom + this.f18307g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void mo16600r(int i) {
        if (mo16590f() != null) {
            mo16590f().setTint(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void mo16601s() {
        this.f18316p = true;
        this.f18302b.setSupportBackgroundTintList(this.f18311k);
        this.f18302b.setSupportBackgroundTintMode(this.f18310j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void mo16602t(boolean z) {
        this.f18318r = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public void mo16603u(int i) {
        if (!this.f18317q || this.f18308h != i) {
            this.f18308h = i;
            this.f18317q = true;
            mo16607y(this.f18303c.mo9357w(i));
        }
    }

    /* renamed from: v */
    public void mo16604v(int i) {
        m20796E(this.f18306f, i);
    }

    /* renamed from: w */
    public void mo16605w(int i) {
        m20796E(i, this.f18307g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public void mo16606x(ColorStateList colorStateList) {
        if (this.f18313m != colorStateList) {
            this.f18313m = colorStateList;
            boolean z = f18301a;
            if (z && (this.f18302b.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f18302b.getBackground()).setColor(C2578b.m12805d(colorStateList));
            } else if (z || !(this.f18302b.getBackground() instanceof C2575a)) {
            } else {
                ((C2575a) this.f18302b.getBackground()).setTintList(C2578b.m12805d(colorStateList));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public void mo16607y(C2596m c2596m) {
        this.f18303c = c2596m;
        m20798G(c2596m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void mo16608z(boolean z) {
        this.f18315o = z;
        m20799I();
    }
}
