package com.google.android.material.card;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.C0474a;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p178w.C2578b;
import p063c.p118i.p119a.p166b.p180y.C2584d;
import p063c.p118i.p119a.p166b.p180y.C2585e;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2595l;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.card.a */
/* loaded from: classes.dex */
public class C4714a {

    /* renamed from: a */
    private static final int[] f18330a = {16842912};

    /* renamed from: b */
    private static final double f18331b = Math.cos(Math.toRadians(45.0d));

    /* renamed from: c */
    private final MaterialCardView f18332c;

    /* renamed from: e */
    private final C2588h f18334e;

    /* renamed from: f */
    private final C2588h f18335f;

    /* renamed from: g */
    private int f18336g;

    /* renamed from: h */
    private int f18337h;

    /* renamed from: i */
    private int f18338i;

    /* renamed from: j */
    private Drawable f18339j;

    /* renamed from: k */
    private Drawable f18340k;

    /* renamed from: l */
    private ColorStateList f18341l;

    /* renamed from: m */
    private ColorStateList f18342m;

    /* renamed from: n */
    private C2596m f18343n;

    /* renamed from: o */
    private ColorStateList f18344o;

    /* renamed from: p */
    private Drawable f18345p;

    /* renamed from: q */
    private LayerDrawable f18346q;

    /* renamed from: r */
    private C2588h f18347r;

    /* renamed from: s */
    private C2588h f18348s;

    /* renamed from: u */
    private boolean f18350u;

    /* renamed from: d */
    private final Rect f18333d = new Rect();

    /* renamed from: t */
    private boolean f18349t = false;

    /* renamed from: com.google.android.material.card.a$a */
    /* loaded from: classes.dex */
    public class C4715a extends InsetDrawable {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4715a(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
            C4714a.this = r7;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    public C4714a(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.f18332c = materialCardView;
        C2588h c2588h = new C2588h(materialCardView.getContext(), attributeSet, i, i2);
        this.f18334e = c2588h;
        c2588h.mo9296P(materialCardView.getContext());
        c2588h.mo9309g0(-12303292);
        C2596m.C2598b mo9356v = c2588h.mo9288D().mo9356v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C2541l.f11239G0, i, C2540k.f11147a);
        int i3 = C2541l.f11249H0;
        if (obtainStyledAttributes.hasValue(i3)) {
            mo9356v.mo9371o(obtainStyledAttributes.getDimension(i3, 0.0f));
        }
        this.f18335f = new C2588h();
        mo16669R(mo9356v.mo9370m());
        obtainStyledAttributes.recycle();
    }

    /* renamed from: B */
    private Drawable m20838B(Drawable drawable) {
        int ceil;
        int i;
        if ((Build.VERSION.SDK_INT < 21) || this.f18332c.getUseCompatPadding()) {
            int ceil2 = (int) Math.ceil(m20846d());
            ceil = (int) Math.ceil(m20844c());
            i = ceil2;
        } else {
            ceil = 0;
            i = 0;
        }
        return new C4715a(drawable, ceil, i, ceil, i);
    }

    /* renamed from: V */
    private boolean m20839V() {
        return this.f18332c.getPreventCornerOverlap() && !m20847e();
    }

    /* renamed from: W */
    private boolean m20840W() {
        return this.f18332c.getPreventCornerOverlap() && m20847e() && this.f18332c.getUseCompatPadding();
    }

    /* renamed from: a */
    private float m20841a() {
        return Math.max(Math.max(m20843b(this.f18343n.mo9351q(), this.f18334e.mo9292I()), m20843b(this.f18343n.mo9353s(), this.f18334e.mo9293J())), Math.max(m20843b(this.f18343n.mo9346k(), this.f18334e.mo9330t()), m20843b(this.f18343n.mo9344i(), this.f18334e.mo9327s())));
    }

    /* renamed from: a0 */
    private void m20842a0(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.f18332c.getForeground() instanceof InsetDrawable)) {
            this.f18332c.setForeground(m20838B(drawable));
        } else {
            ((InsetDrawable) this.f18332c.getForeground()).setDrawable(drawable);
        }
    }

    /* renamed from: b */
    private float m20843b(C2584d c2584d, float f) {
        if (c2584d instanceof C2595l) {
            return (float) ((1.0d - f18331b) * f);
        }
        if (!(c2584d instanceof C2585e)) {
            return 0.0f;
        }
        return f / 2.0f;
    }

    /* renamed from: c */
    private float m20844c() {
        return this.f18332c.getMaxCardElevation() + (m20840W() ? m20841a() : 0.0f);
    }

    /* renamed from: c0 */
    private void m20845c0() {
        Drawable drawable;
        if (C2578b.f11821a && (drawable = this.f18345p) != null) {
            ((RippleDrawable) drawable).setColor(this.f18341l);
            return;
        }
        C2588h c2588h = this.f18347r;
        if (c2588h == null) {
            return;
        }
        c2588h.mo9303a0(this.f18341l);
    }

    /* renamed from: d */
    private float m20846d() {
        return (this.f18332c.getMaxCardElevation() * 1.5f) + (m20840W() ? m20841a() : 0.0f);
    }

    /* renamed from: e */
    private boolean m20847e() {
        return Build.VERSION.SDK_INT >= 21 && this.f18334e.mo9298S();
    }

    /* renamed from: f */
    private Drawable m20848f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable = this.f18340k;
        if (drawable != null) {
            stateListDrawable.addState(f18330a, drawable);
        }
        return stateListDrawable;
    }

    /* renamed from: g */
    private Drawable m20849g() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        C2588h m20851i = m20851i();
        this.f18347r = m20851i;
        m20851i.mo9303a0(this.f18341l);
        stateListDrawable.addState(new int[]{16842919}, this.f18347r);
        return stateListDrawable;
    }

    /* renamed from: h */
    private Drawable m20850h() {
        if (C2578b.f11821a) {
            this.f18348s = m20851i();
            return new RippleDrawable(this.f18341l, null, this.f18348s);
        }
        return m20849g();
    }

    /* renamed from: i */
    private C2588h m20851i() {
        return new C2588h(this.f18343n);
    }

    /* renamed from: r */
    private Drawable m20852r() {
        if (this.f18345p == null) {
            this.f18345p = m20850h();
        }
        if (this.f18346q == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f18345p, this.f18335f, m20848f()});
            this.f18346q = layerDrawable;
            layerDrawable.setId(2, C2535f.f11024O);
        }
        return this.f18346q;
    }

    /* renamed from: t */
    private float m20853t() {
        if (this.f18332c.getPreventCornerOverlap()) {
            if (Build.VERSION.SDK_INT >= 21 && !this.f18332c.getUseCompatPadding()) {
                return 0.0f;
            }
            return (float) ((1.0d - f18331b) * this.f18332c.getCardViewRadius());
        }
        return 0.0f;
    }

    /* renamed from: A */
    public Rect mo16653A() {
        return this.f18333d;
    }

    /* renamed from: C */
    public boolean mo16654C() {
        return this.f18349t;
    }

    /* renamed from: D */
    public boolean mo16655D() {
        return this.f18350u;
    }

    /* renamed from: E */
    public void mo16656E(TypedArray typedArray) {
        ColorStateList m12773a = C2569c.m12773a(this.f18332c.getContext(), typedArray, C2541l.f11211D4);
        this.f18344o = m12773a;
        if (m12773a == null) {
            this.f18344o = ColorStateList.valueOf(-1);
        }
        this.f18338i = typedArray.getDimensionPixelSize(C2541l.f11222E4, 0);
        boolean z = typedArray.getBoolean(C2541l.f11685w4, false);
        this.f18350u = z;
        this.f18332c.setLongClickable(z);
        this.f18342m = C2569c.m12773a(this.f18332c.getContext(), typedArray, C2541l.f11189B4);
        mo16662K(C2569c.m12776d(this.f18332c.getContext(), typedArray, C2541l.f11707y4));
        mo16664M(typedArray.getDimensionPixelSize(C2541l.f11178A4, 0));
        mo16663L(typedArray.getDimensionPixelSize(C2541l.f11718z4, 0));
        ColorStateList m12773a2 = C2569c.m12773a(this.f18332c.getContext(), typedArray, C2541l.f11200C4);
        this.f18341l = m12773a2;
        if (m12773a2 == null) {
            this.f18341l = ColorStateList.valueOf(C2559a.m12741d(this.f18332c, C2531b.f10902n));
        }
        mo16660I(C2569c.m12773a(this.f18332c.getContext(), typedArray, C2541l.f11696x4));
        m20845c0();
        mo16675Z();
        mo16677d0();
        this.f18332c.setBackgroundInternal(m20838B(this.f18334e));
        Drawable m20852r = this.f18332c.isClickable() ? m20852r() : this.f18335f;
        this.f18339j = m20852r;
        this.f18332c.setForeground(m20838B(m20852r));
    }

    /* renamed from: F */
    public void mo16657F(int i, int i2) {
        int i3;
        int i4;
        if (this.f18346q != null) {
            int i5 = this.f18336g;
            int i6 = this.f18337h;
            int i7 = (i - i5) - i6;
            int i8 = (i2 - i5) - i6;
            if ((Build.VERSION.SDK_INT < 21) || this.f18332c.getUseCompatPadding()) {
                i8 -= (int) Math.ceil(m20846d() * 2.0f);
                i7 -= (int) Math.ceil(m20844c() * 2.0f);
            }
            int i9 = i8;
            int i10 = this.f18336g;
            if (C1132w.m6249B(this.f18332c) == 1) {
                i4 = i7;
                i3 = i10;
            } else {
                i3 = i7;
                i4 = i10;
            }
            this.f18346q.setLayerInset(2, i3, this.f18336g, i4, i9);
        }
    }

    /* renamed from: G */
    public void mo16658G(boolean z) {
        this.f18349t = z;
    }

    /* renamed from: H */
    public void mo16659H(ColorStateList colorStateList) {
        this.f18334e.mo9303a0(colorStateList);
    }

    /* renamed from: I */
    public void mo16660I(ColorStateList colorStateList) {
        C2588h c2588h = this.f18335f;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c2588h.mo9303a0(colorStateList);
    }

    /* renamed from: J */
    public void mo16661J(boolean z) {
        this.f18350u = z;
    }

    /* renamed from: K */
    public void mo16662K(Drawable drawable) {
        this.f18340k = drawable;
        if (drawable != null) {
            Drawable m2578r = C0474a.m2578r(drawable.mutate());
            this.f18340k = m2578r;
            C0474a.m2575o(m2578r, this.f18342m);
        }
        if (this.f18346q != null) {
            this.f18346q.setDrawableByLayerId(C2535f.f11024O, m20848f());
        }
    }

    /* renamed from: L */
    public void mo16663L(int i) {
        this.f18336g = i;
    }

    /* renamed from: M */
    public void mo16664M(int i) {
        this.f18337h = i;
    }

    /* renamed from: N */
    public void mo16665N(ColorStateList colorStateList) {
        this.f18342m = colorStateList;
        Drawable drawable = this.f18340k;
        if (drawable != null) {
            C0474a.m2575o(drawable, colorStateList);
        }
    }

    /* renamed from: O */
    public void mo16666O(float f) {
        mo16669R(this.f18343n.mo9357w(f));
        this.f18339j.invalidateSelf();
        if (m20840W() || m20839V()) {
            mo16674Y();
        }
        if (m20840W()) {
            mo16676b0();
        }
    }

    /* renamed from: P */
    public void mo16667P(float f) {
        this.f18334e.mo9304b0(f);
        C2588h c2588h = this.f18335f;
        if (c2588h != null) {
            c2588h.mo9304b0(f);
        }
        C2588h c2588h2 = this.f18348s;
        if (c2588h2 != null) {
            c2588h2.mo9304b0(f);
        }
    }

    /* renamed from: Q */
    public void mo16668Q(ColorStateList colorStateList) {
        this.f18341l = colorStateList;
        m20845c0();
    }

    /* renamed from: R */
    public void mo16669R(C2596m c2596m) {
        this.f18343n = c2596m;
        this.f18334e.setShapeAppearanceModel(c2596m);
        C2588h c2588h = this.f18334e;
        c2588h.mo9308f0(!c2588h.mo9298S());
        C2588h c2588h2 = this.f18335f;
        if (c2588h2 != null) {
            c2588h2.setShapeAppearanceModel(c2596m);
        }
        C2588h c2588h3 = this.f18348s;
        if (c2588h3 != null) {
            c2588h3.setShapeAppearanceModel(c2596m);
        }
        C2588h c2588h4 = this.f18347r;
        if (c2588h4 != null) {
            c2588h4.setShapeAppearanceModel(c2596m);
        }
    }

    /* renamed from: S */
    public void mo16670S(ColorStateList colorStateList) {
        if (this.f18344o == colorStateList) {
            return;
        }
        this.f18344o = colorStateList;
        mo16677d0();
    }

    /* renamed from: T */
    public void mo16671T(int i) {
        if (i == this.f18338i) {
            return;
        }
        this.f18338i = i;
        mo16677d0();
    }

    /* renamed from: U */
    public void mo16672U(int i, int i2, int i3, int i4) {
        this.f18333d.set(i, i2, i3, i4);
        mo16674Y();
    }

    /* renamed from: X */
    public void mo16673X() {
        Drawable drawable = this.f18339j;
        Drawable m20852r = this.f18332c.isClickable() ? m20852r() : this.f18335f;
        this.f18339j = m20852r;
        if (drawable != m20852r) {
            m20842a0(m20852r);
        }
    }

    /* renamed from: Y */
    public void mo16674Y() {
        int m20841a = (int) ((m20839V() || m20840W() ? m20841a() : 0.0f) - m20853t());
        MaterialCardView materialCardView = this.f18332c;
        Rect rect = this.f18333d;
        materialCardView.mo16624m(rect.left + m20841a, rect.top + m20841a, rect.right + m20841a, rect.bottom + m20841a);
    }

    /* renamed from: Z */
    public void mo16675Z() {
        this.f18334e.mo9302Z(this.f18332c.getCardElevation());
    }

    /* renamed from: b0 */
    public void mo16676b0() {
        if (!mo16654C()) {
            this.f18332c.setBackgroundInternal(m20838B(this.f18334e));
        }
        this.f18332c.setForeground(m20838B(this.f18339j));
    }

    /* renamed from: d0 */
    void mo16677d0() {
        this.f18335f.mo9321k0(this.f18338i, this.f18344o);
    }

    /* renamed from: j */
    public void mo16678j() {
        Drawable drawable = this.f18345p;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.f18345p.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.f18345p.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    /* renamed from: k */
    public C2588h mo16679k() {
        return this.f18334e;
    }

    /* renamed from: l */
    public ColorStateList mo16680l() {
        return this.f18334e.mo9333x();
    }

    /* renamed from: m */
    public ColorStateList mo16681m() {
        return this.f18335f.mo9333x();
    }

    /* renamed from: n */
    public Drawable mo16682n() {
        return this.f18340k;
    }

    /* renamed from: o */
    public int mo16683o() {
        return this.f18336g;
    }

    /* renamed from: p */
    public int mo16684p() {
        return this.f18337h;
    }

    /* renamed from: q */
    public ColorStateList mo16685q() {
        return this.f18342m;
    }

    /* renamed from: s */
    public float mo16686s() {
        return this.f18334e.mo9292I();
    }

    /* renamed from: u */
    public float mo16687u() {
        return this.f18334e.mo9334y();
    }

    /* renamed from: v */
    public ColorStateList mo16688v() {
        return this.f18341l;
    }

    /* renamed from: w */
    public C2596m mo16689w() {
        return this.f18343n;
    }

    /* renamed from: x */
    public int mo16690x() {
        ColorStateList colorStateList = this.f18344o;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    /* renamed from: y */
    public ColorStateList mo16691y() {
        return this.f18344o;
    }

    /* renamed from: z */
    public int mo16692z() {
        return this.f18338i;
    }
}
