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
import com.google.android.material.internal.C4962s;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p180w.C2617a;
import p063c.p120j.p121a.p168b.p180w.C2620b;
import p063c.p120j.p121a.p168b.p182y.AbstractC2654p;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.button.a */
/* loaded from: classes.dex */
public class C4807a {

    /* renamed from: a */
    private static final boolean f18487a;

    /* renamed from: b */
    private final MaterialButton f18488b;

    /* renamed from: c */
    private C2638m f18489c;

    /* renamed from: d */
    private int f18490d;

    /* renamed from: e */
    private int f18491e;

    /* renamed from: f */
    private int f18492f;

    /* renamed from: g */
    private int f18493g;

    /* renamed from: h */
    private int f18494h;

    /* renamed from: i */
    private int f18495i;

    /* renamed from: j */
    private PorterDuff.Mode f18496j;

    /* renamed from: k */
    private ColorStateList f18497k;

    /* renamed from: l */
    private ColorStateList f18498l;

    /* renamed from: m */
    private ColorStateList f18499m;

    /* renamed from: n */
    private Drawable f18500n;

    /* renamed from: o */
    private boolean f18501o = false;

    /* renamed from: p */
    private boolean f18502p = false;

    /* renamed from: q */
    private boolean f18503q = false;

    /* renamed from: r */
    private boolean f18504r;

    /* renamed from: s */
    private LayerDrawable f18505s;

    /* renamed from: t */
    private int f18506t;

    static {
        f18487a = Build.VERSION.SDK_INT >= 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4807a(MaterialButton materialButton, C2638m c2638m) {
        this.f18488b = materialButton;
        this.f18489c = c2638m;
    }

    /* renamed from: E */
    private void m11037E(int i, int i2) {
        int m22634G = C1158w.m22634G(this.f18488b);
        int paddingTop = this.f18488b.getPaddingTop();
        int m22636F = C1158w.m22636F(this.f18488b);
        int paddingBottom = this.f18488b.getPaddingBottom();
        int i3 = this.f18492f;
        int i4 = this.f18493g;
        this.f18493g = i2;
        this.f18492f = i;
        if (!this.f18502p) {
            m11036F();
        }
        C1158w.m22641C0(this.f18488b, m22634G, (paddingTop + i) - i3, m22636F, (paddingBottom + i2) - i4);
    }

    /* renamed from: F */
    private void m11036F() {
        this.f18488b.setInternalBackground(m11031a());
        C2630h m11026f = m11026f();
        if (m11026f != null) {
            m11026f.m17593Z(this.f18506t);
        }
    }

    /* renamed from: G */
    private void m11035G(C2638m c2638m) {
        if (m11026f() != null) {
            m11026f().setShapeAppearanceModel(c2638m);
        }
        if (m11018n() != null) {
            m11018n().setShapeAppearanceModel(c2638m);
        }
        if (m11027e() != null) {
            m11027e().setShapeAppearanceModel(c2638m);
        }
    }

    /* renamed from: I */
    private void m11033I() {
        C2630h m11026f = m11026f();
        C2630h m11018n = m11018n();
        if (m11026f != null) {
            m11026f.m17572k0(this.f18495i, this.f18498l);
            if (m11018n == null) {
                return;
            }
            m11018n.m17574j0(this.f18495i, this.f18501o ? C2601a.m17682d(this.f18488b, C2573b.f10941s) : 0);
        }
    }

    /* renamed from: J */
    private InsetDrawable m11032J(Drawable drawable) {
        return new InsetDrawable(drawable, this.f18490d, this.f18492f, this.f18491e, this.f18493g);
    }

    /* renamed from: a */
    private Drawable m11031a() {
        C2630h c2630h = new C2630h(this.f18489c);
        c2630h.m17603P(this.f18488b.getContext());
        C0485a.m25575o(c2630h, this.f18497k);
        PorterDuff.Mode mode = this.f18496j;
        if (mode != null) {
            C0485a.m25574p(c2630h, mode);
        }
        c2630h.m17572k0(this.f18495i, this.f18498l);
        C2630h c2630h2 = new C2630h(this.f18489c);
        c2630h2.setTint(0);
        c2630h2.m17574j0(this.f18495i, this.f18501o ? C2601a.m17682d(this.f18488b, C2573b.f10941s) : 0);
        if (f18487a) {
            C2630h c2630h3 = new C2630h(this.f18489c);
            this.f18500n = c2630h3;
            C0485a.m25576n(c2630h3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C2620b.m17625d(this.f18499m), m11032J(new LayerDrawable(new Drawable[]{c2630h2, c2630h})), this.f18500n);
            this.f18505s = rippleDrawable;
            return rippleDrawable;
        }
        C2617a c2617a = new C2617a(this.f18489c);
        this.f18500n = c2617a;
        C0485a.m25575o(c2617a, C2620b.m17625d(this.f18499m));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c2630h2, c2630h, this.f18500n});
        this.f18505s = layerDrawable;
        return m11032J(layerDrawable);
    }

    /* renamed from: g */
    private C2630h m11025g(boolean z) {
        LayerDrawable layerDrawable = this.f18505s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C2630h) (f18487a ? (LayerDrawable) ((InsetDrawable) this.f18505s.getDrawable(0)).getDrawable() : this.f18505s).getDrawable(!z ? 1 : 0);
    }

    /* renamed from: n */
    private C2630h m11018n() {
        return m11025g(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: A */
    public void m11041A(ColorStateList colorStateList) {
        if (this.f18498l != colorStateList) {
            this.f18498l = colorStateList;
            m11033I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public void m11040B(int i) {
        if (this.f18495i != i) {
            this.f18495i = i;
            m11033I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public void m11039C(ColorStateList colorStateList) {
        if (this.f18497k != colorStateList) {
            this.f18497k = colorStateList;
            if (m11026f() == null) {
                return;
            }
            C0485a.m25575o(m11026f(), this.f18497k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public void m11038D(PorterDuff.Mode mode) {
        if (this.f18496j != mode) {
            this.f18496j = mode;
            if (m11026f() == null || this.f18496j == null) {
                return;
            }
            C0485a.m25574p(m11026f(), this.f18496j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public void m11034H(int i, int i2) {
        Drawable drawable = this.f18500n;
        if (drawable != null) {
            drawable.setBounds(this.f18490d, this.f18492f, i2 - this.f18491e, i - this.f18493g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m11030b() {
        return this.f18494h;
    }

    /* renamed from: c */
    public int m11029c() {
        return this.f18493g;
    }

    /* renamed from: d */
    public int m11028d() {
        return this.f18492f;
    }

    /* renamed from: e */
    public AbstractC2654p m11027e() {
        LayerDrawable layerDrawable = this.f18505s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (AbstractC2654p) (this.f18505s.getNumberOfLayers() > 2 ? this.f18505s.getDrawable(2) : this.f18505s.getDrawable(1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C2630h m11026f() {
        return m11025g(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public ColorStateList m11024h() {
        return this.f18499m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C2638m m11023i() {
        return this.f18489c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public ColorStateList m11022j() {
        return this.f18498l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m11021k() {
        return this.f18495i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public ColorStateList m11020l() {
        return this.f18497k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public PorterDuff.Mode m11019m() {
        return this.f18496j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean m11017o() {
        return this.f18502p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public boolean m11016p() {
        return this.f18504r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m11015q(TypedArray typedArray) {
        this.f18490d = typedArray.getDimensionPixelOffset(C2583l.f11266F3, 0);
        this.f18491e = typedArray.getDimensionPixelOffset(C2583l.f11276G3, 0);
        this.f18492f = typedArray.getDimensionPixelOffset(C2583l.f11286H3, 0);
        this.f18493g = typedArray.getDimensionPixelOffset(C2583l.f11296I3, 0);
        int i = C2583l.f11336M3;
        if (typedArray.hasValue(i)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i, -1);
            this.f18494h = dimensionPixelSize;
            m11007y(this.f18489c.m17520w(dimensionPixelSize));
            this.f18503q = true;
        }
        this.f18495i = typedArray.getDimensionPixelSize(C2583l.f11436W3, 0);
        this.f18496j = C4962s.m10196i(typedArray.getInt(C2583l.f11326L3, -1), PorterDuff.Mode.SRC_IN);
        this.f18497k = C2611c.m17653a(this.f18488b.getContext(), typedArray, C2583l.f11316K3);
        this.f18498l = C2611c.m17653a(this.f18488b.getContext(), typedArray, C2583l.f11426V3);
        this.f18499m = C2611c.m17653a(this.f18488b.getContext(), typedArray, C2583l.f11416U3);
        this.f18504r = typedArray.getBoolean(C2583l.f11306J3, false);
        this.f18506t = typedArray.getDimensionPixelSize(C2583l.f11346N3, 0);
        int m22634G = C1158w.m22634G(this.f18488b);
        int paddingTop = this.f18488b.getPaddingTop();
        int m22636F = C1158w.m22636F(this.f18488b);
        int paddingBottom = this.f18488b.getPaddingBottom();
        if (typedArray.hasValue(C2583l.f11255E3)) {
            m11013s();
        } else {
            m11036F();
        }
        C1158w.m22641C0(this.f18488b, m22634G + this.f18490d, paddingTop + this.f18492f, m22636F + this.f18491e, paddingBottom + this.f18493g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m11014r(int i) {
        if (m11026f() != null) {
            m11026f().setTint(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void m11013s() {
        this.f18502p = true;
        this.f18488b.setSupportBackgroundTintList(this.f18497k);
        this.f18488b.setSupportBackgroundTintMode(this.f18496j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void m11012t(boolean z) {
        this.f18504r = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public void m11011u(int i) {
        if (!this.f18503q || this.f18494h != i) {
            this.f18494h = i;
            this.f18503q = true;
            m11007y(this.f18489c.m17520w(i));
        }
    }

    /* renamed from: v */
    public void m11010v(int i) {
        m11037E(this.f18492f, i);
    }

    /* renamed from: w */
    public void m11009w(int i) {
        m11037E(i, this.f18493g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public void m11008x(ColorStateList colorStateList) {
        if (this.f18499m != colorStateList) {
            this.f18499m = colorStateList;
            boolean z = f18487a;
            if (z && (this.f18488b.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f18488b.getBackground()).setColor(C2620b.m17625d(colorStateList));
            } else if (z || !(this.f18488b.getBackground() instanceof C2617a)) {
            } else {
                ((C2617a) this.f18488b.getBackground()).setTintList(C2620b.m17625d(colorStateList));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public void m11007y(C2638m c2638m) {
        this.f18489c = c2638m;
        m11035G(c2638m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void m11006z(boolean z) {
        this.f18501o = z;
        m11033I();
    }
}
