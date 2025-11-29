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
import androidx.core.graphics.drawable.C0485a;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p178w.C2596b;
import p063c.p118i.p119a.p166b.p180y.C2602d;
import p063c.p118i.p119a.p166b.p180y.C2603e;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2613l;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.card.a */
/* loaded from: classes.dex */
public class C4736a {

    /* renamed from: a */
    private static final int[] f18343a = {16842912};

    /* renamed from: b */
    private static final double f18344b = Math.cos(Math.toRadians(45.0d));

    /* renamed from: c */
    private final MaterialCardView f18345c;

    /* renamed from: e */
    private final C2606h f18347e;

    /* renamed from: f */
    private final C2606h f18348f;

    /* renamed from: g */
    private int f18349g;

    /* renamed from: h */
    private int f18350h;

    /* renamed from: i */
    private int f18351i;

    /* renamed from: j */
    private Drawable f18352j;

    /* renamed from: k */
    private Drawable f18353k;

    /* renamed from: l */
    private ColorStateList f18354l;

    /* renamed from: m */
    private ColorStateList f18355m;

    /* renamed from: n */
    private C2614m f18356n;

    /* renamed from: o */
    private ColorStateList f18357o;

    /* renamed from: p */
    private Drawable f18358p;

    /* renamed from: q */
    private LayerDrawable f18359q;

    /* renamed from: r */
    private C2606h f18360r;

    /* renamed from: s */
    private C2606h f18361s;

    /* renamed from: u */
    private boolean f18363u;

    /* renamed from: d */
    private final Rect f18346d = new Rect();

    /* renamed from: t */
    private boolean f18362t = false;

    /* renamed from: com.google.android.material.card.a$a */
    /* loaded from: classes.dex */
    public class C4737a extends InsetDrawable {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4737a(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
            C4736a.this = r7;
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

    public C4736a(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.f18345c = materialCardView;
        C2606h c2606h = new C2606h(materialCardView.getContext(), attributeSet, i, i2);
        this.f18347e = c2606h;
        c2606h.m16596P(materialCardView.getContext());
        c2606h.m16573g0(-12303292);
        C2614m.C2616b m16514v = c2606h.m16608D().m16514v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C2559l.f11245G0, i, C2558k.f11153a);
        int i3 = C2559l.f11255H0;
        if (obtainStyledAttributes.hasValue(i3)) {
            m16514v.m16486o(obtainStyledAttributes.getDimension(i3, 0.0f));
        }
        this.f18348f = new C2606h();
        m10072R(m16514v.m16488m());
        obtainStyledAttributes.recycle();
    }

    /* renamed from: B */
    private Drawable m10088B(Drawable drawable) {
        int ceil;
        int i;
        if ((Build.VERSION.SDK_INT < 21) || this.f18345c.getUseCompatPadding()) {
            int ceil2 = (int) Math.ceil(m10057d());
            ceil = (int) Math.ceil(m10059c());
            i = ceil2;
        } else {
            ceil = 0;
            i = 0;
        }
        return new C4737a(drawable, ceil, i, ceil, i);
    }

    /* renamed from: V */
    private boolean m10068V() {
        return this.f18345c.getPreventCornerOverlap() && !m10055e();
    }

    /* renamed from: W */
    private boolean m10067W() {
        return this.f18345c.getPreventCornerOverlap() && m10055e() && this.f18345c.getUseCompatPadding();
    }

    /* renamed from: a */
    private float m10063a() {
        return Math.max(Math.max(m10061b(this.f18356n.m16519q(), this.f18347e.m16603I()), m10061b(this.f18356n.m16517s(), this.f18347e.m16602J())), Math.max(m10061b(this.f18356n.m16525k(), this.f18347e.m16551t()), m10061b(this.f18356n.m16527i(), this.f18347e.m16552s())));
    }

    /* renamed from: a0 */
    private void m10062a0(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.f18345c.getForeground() instanceof InsetDrawable)) {
            this.f18345c.setForeground(m10088B(drawable));
        } else {
            ((InsetDrawable) this.f18345c.getForeground()).setDrawable(drawable);
        }
    }

    /* renamed from: b */
    private float m10061b(C2602d c2602d, float f) {
        if (c2602d instanceof C2613l) {
            return (float) ((1.0d - f18344b) * f);
        }
        if (!(c2602d instanceof C2603e)) {
            return 0.0f;
        }
        return f / 2.0f;
    }

    /* renamed from: c */
    private float m10059c() {
        return this.f18345c.getMaxCardElevation() + (m10067W() ? m10063a() : 0.0f);
    }

    /* renamed from: c0 */
    private void m10058c0() {
        Drawable drawable;
        if (C2596b.f11827a && (drawable = this.f18358p) != null) {
            ((RippleDrawable) drawable).setColor(this.f18354l);
            return;
        }
        C2606h c2606h = this.f18360r;
        if (c2606h == null) {
            return;
        }
        c2606h.m16585a0(this.f18354l);
    }

    /* renamed from: d */
    private float m10057d() {
        return (this.f18345c.getMaxCardElevation() * 1.5f) + (m10067W() ? m10063a() : 0.0f);
    }

    /* renamed from: e */
    private boolean m10055e() {
        return Build.VERSION.SDK_INT >= 21 && this.f18347e.m16593S();
    }

    /* renamed from: f */
    private Drawable m10054f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable = this.f18353k;
        if (drawable != null) {
            stateListDrawable.addState(f18343a, drawable);
        }
        return stateListDrawable;
    }

    /* renamed from: g */
    private Drawable m10053g() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        C2606h m10051i = m10051i();
        this.f18360r = m10051i;
        m10051i.m16585a0(this.f18354l);
        stateListDrawable.addState(new int[]{16842919}, this.f18360r);
        return stateListDrawable;
    }

    /* renamed from: h */
    private Drawable m10052h() {
        if (C2596b.f11827a) {
            this.f18361s = m10051i();
            return new RippleDrawable(this.f18354l, null, this.f18361s);
        }
        return m10053g();
    }

    /* renamed from: i */
    private C2606h m10051i() {
        return new C2606h(this.f18356n);
    }

    /* renamed from: r */
    private Drawable m10042r() {
        if (this.f18358p == null) {
            this.f18358p = m10052h();
        }
        if (this.f18359q == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f18358p, this.f18348f, m10054f()});
            this.f18359q = layerDrawable;
            layerDrawable.setId(2, C2553f.f11030O);
        }
        return this.f18359q;
    }

    /* renamed from: t */
    private float m10040t() {
        if (this.f18345c.getPreventCornerOverlap()) {
            if (Build.VERSION.SDK_INT >= 21 && !this.f18345c.getUseCompatPadding()) {
                return 0.0f;
            }
            return (float) ((1.0d - f18344b) * this.f18345c.getCardViewRadius());
        }
        return 0.0f;
    }

    /* renamed from: A */
    public Rect m10089A() {
        return this.f18346d;
    }

    /* renamed from: C */
    public boolean m10087C() {
        return this.f18362t;
    }

    /* renamed from: D */
    public boolean m10086D() {
        return this.f18363u;
    }

    /* renamed from: E */
    public void m10085E(TypedArray typedArray) {
        ColorStateList m16646a = C2587c.m16646a(this.f18345c.getContext(), typedArray, C2559l.f11217D4);
        this.f18357o = m16646a;
        if (m16646a == null) {
            this.f18357o = ColorStateList.valueOf(-1);
        }
        this.f18351i = typedArray.getDimensionPixelSize(C2559l.f11228E4, 0);
        boolean z = typedArray.getBoolean(C2559l.f11691w4, false);
        this.f18363u = z;
        this.f18345c.setLongClickable(z);
        this.f18355m = C2587c.m16646a(this.f18345c.getContext(), typedArray, C2559l.f11195B4);
        m10079K(C2587c.m16643d(this.f18345c.getContext(), typedArray, C2559l.f11713y4));
        m10077M(typedArray.getDimensionPixelSize(C2559l.f11184A4, 0));
        m10078L(typedArray.getDimensionPixelSize(C2559l.f11724z4, 0));
        ColorStateList m16646a2 = C2587c.m16646a(this.f18345c.getContext(), typedArray, C2559l.f11206C4);
        this.f18354l = m16646a2;
        if (m16646a2 == null) {
            this.f18354l = ColorStateList.valueOf(C2577a.m16675d(this.f18345c, C2549b.f10908n));
        }
        m10081I(C2587c.m16646a(this.f18345c.getContext(), typedArray, C2559l.f11702x4));
        m10058c0();
        m10064Z();
        m10056d0();
        this.f18345c.setBackgroundInternal(m10088B(this.f18347e));
        Drawable m10042r = this.f18345c.isClickable() ? m10042r() : this.f18348f;
        this.f18352j = m10042r;
        this.f18345c.setForeground(m10088B(m10042r));
    }

    /* renamed from: F */
    public void m10084F(int i, int i2) {
        int i3;
        int i4;
        if (this.f18359q != null) {
            int i5 = this.f18349g;
            int i6 = this.f18350h;
            int i7 = (i - i5) - i6;
            int i8 = (i2 - i5) - i6;
            if ((Build.VERSION.SDK_INT < 21) || this.f18345c.getUseCompatPadding()) {
                i8 -= (int) Math.ceil(m10057d() * 2.0f);
                i7 -= (int) Math.ceil(m10059c() * 2.0f);
            }
            int i9 = i8;
            int i10 = this.f18349g;
            if (C1150w.m21599B(this.f18345c) == 1) {
                i4 = i7;
                i3 = i10;
            } else {
                i3 = i7;
                i4 = i10;
            }
            this.f18359q.setLayerInset(2, i3, this.f18349g, i4, i9);
        }
    }

    /* renamed from: G */
    public void m10083G(boolean z) {
        this.f18362t = z;
    }

    /* renamed from: H */
    public void m10082H(ColorStateList colorStateList) {
        this.f18347e.m16585a0(colorStateList);
    }

    /* renamed from: I */
    public void m10081I(ColorStateList colorStateList) {
        C2606h c2606h = this.f18348f;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c2606h.m16585a0(colorStateList);
    }

    /* renamed from: J */
    public void m10080J(boolean z) {
        this.f18363u = z;
    }

    /* renamed from: K */
    public void m10079K(Drawable drawable) {
        this.f18353k = drawable;
        if (drawable != null) {
            Drawable m24537r = C0485a.m24537r(drawable.mutate());
            this.f18353k = m24537r;
            C0485a.m24540o(m24537r, this.f18355m);
        }
        if (this.f18359q != null) {
            this.f18359q.setDrawableByLayerId(C2553f.f11030O, m10054f());
        }
    }

    /* renamed from: L */
    public void m10078L(int i) {
        this.f18349g = i;
    }

    /* renamed from: M */
    public void m10077M(int i) {
        this.f18350h = i;
    }

    /* renamed from: N */
    public void m10076N(ColorStateList colorStateList) {
        this.f18355m = colorStateList;
        Drawable drawable = this.f18353k;
        if (drawable != null) {
            C0485a.m24540o(drawable, colorStateList);
        }
    }

    /* renamed from: O */
    public void m10075O(float f) {
        m10072R(this.f18356n.m16513w(f));
        this.f18352j.invalidateSelf();
        if (m10067W() || m10068V()) {
            m10065Y();
        }
        if (m10067W()) {
            m10060b0();
        }
    }

    /* renamed from: P */
    public void m10074P(float f) {
        this.f18347e.m16583b0(f);
        C2606h c2606h = this.f18348f;
        if (c2606h != null) {
            c2606h.m16583b0(f);
        }
        C2606h c2606h2 = this.f18361s;
        if (c2606h2 != null) {
            c2606h2.m16583b0(f);
        }
    }

    /* renamed from: Q */
    public void m10073Q(ColorStateList colorStateList) {
        this.f18354l = colorStateList;
        m10058c0();
    }

    /* renamed from: R */
    public void m10072R(C2614m c2614m) {
        this.f18356n = c2614m;
        this.f18347e.setShapeAppearanceModel(c2614m);
        C2606h c2606h = this.f18347e;
        c2606h.m16575f0(!c2606h.m16593S());
        C2606h c2606h2 = this.f18348f;
        if (c2606h2 != null) {
            c2606h2.setShapeAppearanceModel(c2614m);
        }
        C2606h c2606h3 = this.f18361s;
        if (c2606h3 != null) {
            c2606h3.setShapeAppearanceModel(c2614m);
        }
        C2606h c2606h4 = this.f18360r;
        if (c2606h4 != null) {
            c2606h4.setShapeAppearanceModel(c2614m);
        }
    }

    /* renamed from: S */
    public void m10071S(ColorStateList colorStateList) {
        if (this.f18357o == colorStateList) {
            return;
        }
        this.f18357o = colorStateList;
        m10056d0();
    }

    /* renamed from: T */
    public void m10070T(int i) {
        if (i == this.f18351i) {
            return;
        }
        this.f18351i = i;
        m10056d0();
    }

    /* renamed from: U */
    public void m10069U(int i, int i2, int i3, int i4) {
        this.f18346d.set(i, i2, i3, i4);
        m10065Y();
    }

    /* renamed from: X */
    public void m10066X() {
        Drawable drawable = this.f18352j;
        Drawable m10042r = this.f18345c.isClickable() ? m10042r() : this.f18348f;
        this.f18352j = m10042r;
        if (drawable != m10042r) {
            m10062a0(m10042r);
        }
    }

    /* renamed from: Y */
    public void m10065Y() {
        int m10063a = (int) ((m10068V() || m10067W() ? m10063a() : 0.0f) - m10040t());
        MaterialCardView materialCardView = this.f18345c;
        Rect rect = this.f18346d;
        materialCardView.m10091m(rect.left + m10063a, rect.top + m10063a, rect.right + m10063a, rect.bottom + m10063a);
    }

    /* renamed from: Z */
    public void m10064Z() {
        this.f18347e.m16586Z(this.f18345c.getCardElevation());
    }

    /* renamed from: b0 */
    public void m10060b0() {
        if (!m10087C()) {
            this.f18345c.setBackgroundInternal(m10088B(this.f18347e));
        }
        this.f18345c.setForeground(m10088B(this.f18352j));
    }

    /* renamed from: d0 */
    void m10056d0() {
        this.f18348f.m16565k0(this.f18351i, this.f18357o);
    }

    /* renamed from: j */
    public void m10050j() {
        Drawable drawable = this.f18358p;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.f18358p.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.f18358p.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    /* renamed from: k */
    public C2606h m10049k() {
        return this.f18347e;
    }

    /* renamed from: l */
    public ColorStateList m10048l() {
        return this.f18347e.m16547x();
    }

    /* renamed from: m */
    public ColorStateList m10047m() {
        return this.f18348f.m16547x();
    }

    /* renamed from: n */
    public Drawable m10046n() {
        return this.f18353k;
    }

    /* renamed from: o */
    public int m10045o() {
        return this.f18349g;
    }

    /* renamed from: p */
    public int m10044p() {
        return this.f18350h;
    }

    /* renamed from: q */
    public ColorStateList m10043q() {
        return this.f18355m;
    }

    /* renamed from: s */
    public float m10041s() {
        return this.f18347e.m16603I();
    }

    /* renamed from: u */
    public float m10039u() {
        return this.f18347e.m16546y();
    }

    /* renamed from: v */
    public ColorStateList m10038v() {
        return this.f18354l;
    }

    /* renamed from: w */
    public C2614m m10037w() {
        return this.f18356n;
    }

    /* renamed from: x */
    public int m10036x() {
        ColorStateList colorStateList = this.f18357o;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    /* renamed from: y */
    public ColorStateList m10035y() {
        return this.f18357o;
    }

    /* renamed from: z */
    public int m10034z() {
        return this.f18351i;
    }
}
