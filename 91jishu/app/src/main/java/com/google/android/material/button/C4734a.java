package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.internal.C4889s;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p178w.C2593a;
import p063c.p118i.p119a.p166b.p178w.C2596b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2630p;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.button.a */
/* loaded from: classes.dex */
public class C4734a {

    /* renamed from: a */
    private static final boolean f18314a;

    /* renamed from: b */
    private final MaterialButton f18315b;

    /* renamed from: c */
    private C2614m f18316c;

    /* renamed from: d */
    private int f18317d;

    /* renamed from: e */
    private int f18318e;

    /* renamed from: f */
    private int f18319f;

    /* renamed from: g */
    private int f18320g;

    /* renamed from: h */
    private int f18321h;

    /* renamed from: i */
    private int f18322i;

    /* renamed from: j */
    private PorterDuff.Mode f18323j;

    /* renamed from: k */
    private ColorStateList f18324k;

    /* renamed from: l */
    private ColorStateList f18325l;

    /* renamed from: m */
    private ColorStateList f18326m;

    /* renamed from: n */
    private Drawable f18327n;

    /* renamed from: o */
    private boolean f18328o = false;

    /* renamed from: p */
    private boolean f18329p = false;

    /* renamed from: q */
    private boolean f18330q = false;

    /* renamed from: r */
    private boolean f18331r;

    /* renamed from: s */
    private LayerDrawable f18332s;

    /* renamed from: t */
    private int f18333t;

    static {
        f18314a = Build.VERSION.SDK_INT >= 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4734a(MaterialButton materialButton, C2614m c2614m) {
        this.f18315b = materialButton;
        this.f18316c = c2614m;
    }

    /* renamed from: E */
    private void m10127E(int i, int i2) {
        int m21589G = C1150w.m21589G(this.f18315b);
        int paddingTop = this.f18315b.getPaddingTop();
        int m21591F = C1150w.m21591F(this.f18315b);
        int paddingBottom = this.f18315b.getPaddingBottom();
        int i3 = this.f18319f;
        int i4 = this.f18320g;
        this.f18320g = i2;
        this.f18319f = i;
        if (!this.f18329p) {
            m10126F();
        }
        C1150w.m21596C0(this.f18315b, m21589G, (paddingTop + i) - i3, m21591F, (paddingBottom + i2) - i4);
    }

    /* renamed from: F */
    private void m10126F() {
        this.f18315b.setInternalBackground(m10121a());
        C2606h m10116f = m10116f();
        if (m10116f != null) {
            m10116f.m16586Z(this.f18333t);
        }
    }

    /* renamed from: G */
    private void m10125G(C2614m c2614m) {
        if (m10116f() != null) {
            m10116f().setShapeAppearanceModel(c2614m);
        }
        if (m10108n() != null) {
            m10108n().setShapeAppearanceModel(c2614m);
        }
        if (m10117e() != null) {
            m10117e().setShapeAppearanceModel(c2614m);
        }
    }

    /* renamed from: I */
    private void m10123I() {
        C2606h m10116f = m10116f();
        C2606h m10108n = m10108n();
        if (m10116f != null) {
            m10116f.m16565k0(this.f18322i, this.f18325l);
            if (m10108n == null) {
                return;
            }
            m10108n.m16567j0(this.f18322i, this.f18328o ? C2577a.m16675d(this.f18315b, C2549b.f10913s) : 0);
        }
    }

    /* renamed from: J */
    private InsetDrawable m10122J(Drawable drawable) {
        return new InsetDrawable(drawable, this.f18317d, this.f18319f, this.f18318e, this.f18320g);
    }

    /* renamed from: a */
    private Drawable m10121a() {
        C2606h c2606h = new C2606h(this.f18316c);
        c2606h.m16596P(this.f18315b.getContext());
        C0485a.m24540o(c2606h, this.f18324k);
        PorterDuff.Mode mode = this.f18323j;
        if (mode != null) {
            C0485a.m24539p(c2606h, mode);
        }
        c2606h.m16565k0(this.f18322i, this.f18325l);
        C2606h c2606h2 = new C2606h(this.f18316c);
        c2606h2.setTint(0);
        c2606h2.m16567j0(this.f18322i, this.f18328o ? C2577a.m16675d(this.f18315b, C2549b.f10913s) : 0);
        if (f18314a) {
            C2606h c2606h3 = new C2606h(this.f18316c);
            this.f18327n = c2606h3;
            C0485a.m24541n(c2606h3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C2596b.m16618d(this.f18326m), m10122J(new LayerDrawable(new Drawable[]{c2606h2, c2606h})), this.f18327n);
            this.f18332s = rippleDrawable;
            return rippleDrawable;
        }
        C2593a c2593a = new C2593a(this.f18316c);
        this.f18327n = c2593a;
        C0485a.m24540o(c2593a, C2596b.m16618d(this.f18326m));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c2606h2, c2606h, this.f18327n});
        this.f18332s = layerDrawable;
        return m10122J(layerDrawable);
    }

    /* renamed from: g */
    private C2606h m10115g(boolean z) {
        LayerDrawable layerDrawable = this.f18332s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C2606h) (f18314a ? (LayerDrawable) ((InsetDrawable) this.f18332s.getDrawable(0)).getDrawable() : this.f18332s).getDrawable(!z ? 1 : 0);
    }

    /* renamed from: n */
    private C2606h m10108n() {
        return m10115g(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: A */
    public void m10131A(ColorStateList colorStateList) {
        if (this.f18325l != colorStateList) {
            this.f18325l = colorStateList;
            m10123I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public void m10130B(int i) {
        if (this.f18322i != i) {
            this.f18322i = i;
            m10123I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public void m10129C(ColorStateList colorStateList) {
        if (this.f18324k != colorStateList) {
            this.f18324k = colorStateList;
            if (m10116f() == null) {
                return;
            }
            C0485a.m24540o(m10116f(), this.f18324k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public void m10128D(PorterDuff.Mode mode) {
        if (this.f18323j != mode) {
            this.f18323j = mode;
            if (m10116f() == null || this.f18323j == null) {
                return;
            }
            C0485a.m24539p(m10116f(), this.f18323j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public void m10124H(int i, int i2) {
        Drawable drawable = this.f18327n;
        if (drawable != null) {
            drawable.setBounds(this.f18317d, this.f18319f, i2 - this.f18318e, i - this.f18320g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m10120b() {
        return this.f18321h;
    }

    /* renamed from: c */
    public int m10119c() {
        return this.f18320g;
    }

    /* renamed from: d */
    public int m10118d() {
        return this.f18319f;
    }

    /* renamed from: e */
    public AbstractC2630p m10117e() {
        LayerDrawable layerDrawable = this.f18332s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (AbstractC2630p) (this.f18332s.getNumberOfLayers() > 2 ? this.f18332s.getDrawable(2) : this.f18332s.getDrawable(1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C2606h m10116f() {
        return m10115g(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public ColorStateList m10114h() {
        return this.f18326m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C2614m m10113i() {
        return this.f18316c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public ColorStateList m10112j() {
        return this.f18325l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m10111k() {
        return this.f18322i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public ColorStateList m10110l() {
        return this.f18324k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public PorterDuff.Mode m10109m() {
        return this.f18323j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean m10107o() {
        return this.f18329p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public boolean m10106p() {
        return this.f18331r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m10105q(TypedArray typedArray) {
        this.f18317d = typedArray.getDimensionPixelOffset(C2559l.f11238F3, 0);
        this.f18318e = typedArray.getDimensionPixelOffset(C2559l.f11248G3, 0);
        this.f18319f = typedArray.getDimensionPixelOffset(C2559l.f11258H3, 0);
        this.f18320g = typedArray.getDimensionPixelOffset(C2559l.f11268I3, 0);
        int i = C2559l.f11308M3;
        if (typedArray.hasValue(i)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i, -1);
            this.f18321h = dimensionPixelSize;
            m10097y(this.f18316c.m16513w(dimensionPixelSize));
            this.f18330q = true;
        }
        this.f18322i = typedArray.getDimensionPixelSize(C2559l.f11408W3, 0);
        this.f18323j = C4889s.m9286i(typedArray.getInt(C2559l.f11298L3, -1), PorterDuff.Mode.SRC_IN);
        this.f18324k = C2587c.m16646a(this.f18315b.getContext(), typedArray, C2559l.f11288K3);
        this.f18325l = C2587c.m16646a(this.f18315b.getContext(), typedArray, C2559l.f11398V3);
        this.f18326m = C2587c.m16646a(this.f18315b.getContext(), typedArray, C2559l.f11388U3);
        this.f18331r = typedArray.getBoolean(C2559l.f11278J3, false);
        this.f18333t = typedArray.getDimensionPixelSize(C2559l.f11318N3, 0);
        int m21589G = C1150w.m21589G(this.f18315b);
        int paddingTop = this.f18315b.getPaddingTop();
        int m21591F = C1150w.m21591F(this.f18315b);
        int paddingBottom = this.f18315b.getPaddingBottom();
        if (typedArray.hasValue(C2559l.f11227E3)) {
            m10103s();
        } else {
            m10126F();
        }
        C1150w.m21596C0(this.f18315b, m21589G + this.f18317d, paddingTop + this.f18319f, m21591F + this.f18318e, paddingBottom + this.f18320g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m10104r(int i) {
        if (m10116f() != null) {
            m10116f().setTint(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m10103s() {
        this.f18329p = true;
        this.f18315b.setSupportBackgroundTintList(this.f18324k);
        this.f18315b.setSupportBackgroundTintMode(this.f18323j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void m10102t(boolean z) {
        this.f18331r = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public void m10101u(int i) {
        if (!this.f18330q || this.f18321h != i) {
            this.f18321h = i;
            this.f18330q = true;
            m10097y(this.f18316c.m16513w(i));
        }
    }

    /* renamed from: v */
    public void m10100v(int i) {
        m10127E(this.f18319f, i);
    }

    /* renamed from: w */
    public void m10099w(int i) {
        m10127E(i, this.f18320g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public void m10098x(ColorStateList colorStateList) {
        if (this.f18326m != colorStateList) {
            this.f18326m = colorStateList;
            boolean z = f18314a;
            if (z && (this.f18315b.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f18315b.getBackground()).setColor(C2596b.m16618d(colorStateList));
            } else if (z || !(this.f18315b.getBackground() instanceof C2593a)) {
            } else {
                ((C2593a) this.f18315b.getBackground()).setTintList(C2596b.m16618d(colorStateList));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public void m10097y(C2614m c2614m) {
        this.f18316c = c2614m;
        m10125G(c2614m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void m10096z(boolean z) {
        this.f18328o = z;
        m10123I();
    }
}
