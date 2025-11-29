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
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p180w.C2620b;
import p063c.p120j.p121a.p168b.p182y.C2626d;
import p063c.p120j.p121a.p168b.p182y.C2627e;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2637l;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.card.a */
/* loaded from: classes.dex */
public class C4809a {

    /* renamed from: a */
    private static final int[] f18516a = {16842912};

    /* renamed from: b */
    private static final double f18517b = Math.cos(Math.toRadians(45.0d));

    /* renamed from: c */
    private final MaterialCardView f18518c;

    /* renamed from: e */
    private final C2630h f18520e;

    /* renamed from: f */
    private final C2630h f18521f;

    /* renamed from: g */
    private int f18522g;

    /* renamed from: h */
    private int f18523h;

    /* renamed from: i */
    private int f18524i;

    /* renamed from: j */
    private Drawable f18525j;

    /* renamed from: k */
    private Drawable f18526k;

    /* renamed from: l */
    private ColorStateList f18527l;

    /* renamed from: m */
    private ColorStateList f18528m;

    /* renamed from: n */
    private C2638m f18529n;

    /* renamed from: o */
    private ColorStateList f18530o;

    /* renamed from: p */
    private Drawable f18531p;

    /* renamed from: q */
    private LayerDrawable f18532q;

    /* renamed from: r */
    private C2630h f18533r;

    /* renamed from: s */
    private C2630h f18534s;

    /* renamed from: u */
    private boolean f18536u;

    /* renamed from: d */
    private final Rect f18519d = new Rect();

    /* renamed from: t */
    private boolean f18535t = false;

    /* renamed from: com.google.android.material.card.a$a */
    /* loaded from: classes.dex */
    public class C4810a extends InsetDrawable {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4810a(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
            C4809a.this = r7;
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

    public C4809a(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.f18518c = materialCardView;
        C2630h c2630h = new C2630h(materialCardView.getContext(), attributeSet, i, i2);
        this.f18520e = c2630h;
        c2630h.m17603P(materialCardView.getContext());
        c2630h.m17580g0(-12303292);
        C2638m.C2640b m17521v = c2630h.m17615D().m17521v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C2583l.f11273G0, i, C2582k.f11181a);
        int i3 = C2583l.f11283H0;
        if (obtainStyledAttributes.hasValue(i3)) {
            m17521v.m17493o(obtainStyledAttributes.getDimension(i3, 0.0f));
        }
        this.f18521f = new C2630h();
        m10982R(m17521v.m17495m());
        obtainStyledAttributes.recycle();
    }

    /* renamed from: B */
    private Drawable m10998B(Drawable drawable) {
        int ceil;
        int i;
        if ((Build.VERSION.SDK_INT < 21) || this.f18518c.getUseCompatPadding()) {
            int ceil2 = (int) Math.ceil(m10967d());
            ceil = (int) Math.ceil(m10969c());
            i = ceil2;
        } else {
            ceil = 0;
            i = 0;
        }
        return new C4810a(drawable, ceil, i, ceil, i);
    }

    /* renamed from: V */
    private boolean m10978V() {
        return this.f18518c.getPreventCornerOverlap() && !m10965e();
    }

    /* renamed from: W */
    private boolean m10977W() {
        return this.f18518c.getPreventCornerOverlap() && m10965e() && this.f18518c.getUseCompatPadding();
    }

    /* renamed from: a */
    private float m10973a() {
        return Math.max(Math.max(m10971b(this.f18529n.m17526q(), this.f18520e.m17610I()), m10971b(this.f18529n.m17524s(), this.f18520e.m17609J())), Math.max(m10971b(this.f18529n.m17532k(), this.f18520e.m17558t()), m10971b(this.f18529n.m17534i(), this.f18520e.m17559s())));
    }

    /* renamed from: a0 */
    private void m10972a0(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.f18518c.getForeground() instanceof InsetDrawable)) {
            this.f18518c.setForeground(m10998B(drawable));
        } else {
            ((InsetDrawable) this.f18518c.getForeground()).setDrawable(drawable);
        }
    }

    /* renamed from: b */
    private float m10971b(C2626d c2626d, float f) {
        if (c2626d instanceof C2637l) {
            return (float) ((1.0d - f18517b) * f);
        }
        if (!(c2626d instanceof C2627e)) {
            return 0.0f;
        }
        return f / 2.0f;
    }

    /* renamed from: c */
    private float m10969c() {
        return this.f18518c.getMaxCardElevation() + (m10977W() ? m10973a() : 0.0f);
    }

    /* renamed from: c0 */
    private void m10968c0() {
        Drawable drawable;
        if (C2620b.f11855a && (drawable = this.f18531p) != null) {
            ((RippleDrawable) drawable).setColor(this.f18527l);
            return;
        }
        C2630h c2630h = this.f18533r;
        if (c2630h == null) {
            return;
        }
        c2630h.m17592a0(this.f18527l);
    }

    /* renamed from: d */
    private float m10967d() {
        return (this.f18518c.getMaxCardElevation() * 1.5f) + (m10977W() ? m10973a() : 0.0f);
    }

    /* renamed from: e */
    private boolean m10965e() {
        return Build.VERSION.SDK_INT >= 21 && this.f18520e.m17600S();
    }

    /* renamed from: f */
    private Drawable m10964f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable = this.f18526k;
        if (drawable != null) {
            stateListDrawable.addState(f18516a, drawable);
        }
        return stateListDrawable;
    }

    /* renamed from: g */
    private Drawable m10963g() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        C2630h m10961i = m10961i();
        this.f18533r = m10961i;
        m10961i.m17592a0(this.f18527l);
        stateListDrawable.addState(new int[]{16842919}, this.f18533r);
        return stateListDrawable;
    }

    /* renamed from: h */
    private Drawable m10962h() {
        if (C2620b.f11855a) {
            this.f18534s = m10961i();
            return new RippleDrawable(this.f18527l, null, this.f18534s);
        }
        return m10963g();
    }

    /* renamed from: i */
    private C2630h m10961i() {
        return new C2630h(this.f18529n);
    }

    /* renamed from: r */
    private Drawable m10952r() {
        if (this.f18531p == null) {
            this.f18531p = m10962h();
        }
        if (this.f18532q == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f18531p, this.f18521f, m10964f()});
            this.f18532q = layerDrawable;
            layerDrawable.setId(2, C2577f.f11058O);
        }
        return this.f18532q;
    }

    /* renamed from: t */
    private float m10950t() {
        if (this.f18518c.getPreventCornerOverlap()) {
            if (Build.VERSION.SDK_INT >= 21 && !this.f18518c.getUseCompatPadding()) {
                return 0.0f;
            }
            return (float) ((1.0d - f18517b) * this.f18518c.getCardViewRadius());
        }
        return 0.0f;
    }

    /* renamed from: A */
    public Rect m10999A() {
        return this.f18519d;
    }

    /* renamed from: C */
    public boolean m10997C() {
        return this.f18535t;
    }

    /* renamed from: D */
    public boolean m10996D() {
        return this.f18536u;
    }

    /* renamed from: E */
    public void m10995E(TypedArray typedArray) {
        ColorStateList m17653a = C2611c.m17653a(this.f18518c.getContext(), typedArray, C2583l.f11245D4);
        this.f18530o = m17653a;
        if (m17653a == null) {
            this.f18530o = ColorStateList.valueOf(-1);
        }
        this.f18524i = typedArray.getDimensionPixelSize(C2583l.f11256E4, 0);
        boolean z = typedArray.getBoolean(C2583l.f11719w4, false);
        this.f18536u = z;
        this.f18518c.setLongClickable(z);
        this.f18528m = C2611c.m17653a(this.f18518c.getContext(), typedArray, C2583l.f11223B4);
        m10989K(C2611c.m17650d(this.f18518c.getContext(), typedArray, C2583l.f11741y4));
        m10987M(typedArray.getDimensionPixelSize(C2583l.f11212A4, 0));
        m10988L(typedArray.getDimensionPixelSize(C2583l.f11752z4, 0));
        ColorStateList m17653a2 = C2611c.m17653a(this.f18518c.getContext(), typedArray, C2583l.f11234C4);
        this.f18527l = m17653a2;
        if (m17653a2 == null) {
            this.f18527l = ColorStateList.valueOf(C2601a.m17682d(this.f18518c, C2573b.f10936n));
        }
        m10991I(C2611c.m17653a(this.f18518c.getContext(), typedArray, C2583l.f11730x4));
        m10968c0();
        m10974Z();
        m10966d0();
        this.f18518c.setBackgroundInternal(m10998B(this.f18520e));
        Drawable m10952r = this.f18518c.isClickable() ? m10952r() : this.f18521f;
        this.f18525j = m10952r;
        this.f18518c.setForeground(m10998B(m10952r));
    }

    /* renamed from: F */
    public void m10994F(int i, int i2) {
        int i3;
        int i4;
        if (this.f18532q != null) {
            int i5 = this.f18522g;
            int i6 = this.f18523h;
            int i7 = (i - i5) - i6;
            int i8 = (i2 - i5) - i6;
            if ((Build.VERSION.SDK_INT < 21) || this.f18518c.getUseCompatPadding()) {
                i8 -= (int) Math.ceil(m10967d() * 2.0f);
                i7 -= (int) Math.ceil(m10969c() * 2.0f);
            }
            int i9 = i8;
            int i10 = this.f18522g;
            if (C1158w.m22644B(this.f18518c) == 1) {
                i4 = i7;
                i3 = i10;
            } else {
                i3 = i7;
                i4 = i10;
            }
            this.f18532q.setLayerInset(2, i3, this.f18522g, i4, i9);
        }
    }

    /* renamed from: G */
    public void m10993G(boolean z) {
        this.f18535t = z;
    }

    /* renamed from: H */
    public void m10992H(ColorStateList colorStateList) {
        this.f18520e.m17592a0(colorStateList);
    }

    /* renamed from: I */
    public void m10991I(ColorStateList colorStateList) {
        C2630h c2630h = this.f18521f;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c2630h.m17592a0(colorStateList);
    }

    /* renamed from: J */
    public void m10990J(boolean z) {
        this.f18536u = z;
    }

    /* renamed from: K */
    public void m10989K(Drawable drawable) {
        this.f18526k = drawable;
        if (drawable != null) {
            Drawable m25572r = C0485a.m25572r(drawable.mutate());
            this.f18526k = m25572r;
            C0485a.m25575o(m25572r, this.f18528m);
        }
        if (this.f18532q != null) {
            this.f18532q.setDrawableByLayerId(C2577f.f11058O, m10964f());
        }
    }

    /* renamed from: L */
    public void m10988L(int i) {
        this.f18522g = i;
    }

    /* renamed from: M */
    public void m10987M(int i) {
        this.f18523h = i;
    }

    /* renamed from: N */
    public void m10986N(ColorStateList colorStateList) {
        this.f18528m = colorStateList;
        Drawable drawable = this.f18526k;
        if (drawable != null) {
            C0485a.m25575o(drawable, colorStateList);
        }
    }

    /* renamed from: O */
    public void m10985O(float f) {
        m10982R(this.f18529n.m17520w(f));
        this.f18525j.invalidateSelf();
        if (m10977W() || m10978V()) {
            m10975Y();
        }
        if (m10977W()) {
            m10970b0();
        }
    }

    /* renamed from: P */
    public void m10984P(float f) {
        this.f18520e.m17590b0(f);
        C2630h c2630h = this.f18521f;
        if (c2630h != null) {
            c2630h.m17590b0(f);
        }
        C2630h c2630h2 = this.f18534s;
        if (c2630h2 != null) {
            c2630h2.m17590b0(f);
        }
    }

    /* renamed from: Q */
    public void m10983Q(ColorStateList colorStateList) {
        this.f18527l = colorStateList;
        m10968c0();
    }

    /* renamed from: R */
    public void m10982R(C2638m c2638m) {
        this.f18529n = c2638m;
        this.f18520e.setShapeAppearanceModel(c2638m);
        C2630h c2630h = this.f18520e;
        c2630h.m17582f0(!c2630h.m17600S());
        C2630h c2630h2 = this.f18521f;
        if (c2630h2 != null) {
            c2630h2.setShapeAppearanceModel(c2638m);
        }
        C2630h c2630h3 = this.f18534s;
        if (c2630h3 != null) {
            c2630h3.setShapeAppearanceModel(c2638m);
        }
        C2630h c2630h4 = this.f18533r;
        if (c2630h4 != null) {
            c2630h4.setShapeAppearanceModel(c2638m);
        }
    }

    /* renamed from: S */
    public void m10981S(ColorStateList colorStateList) {
        if (this.f18530o == colorStateList) {
            return;
        }
        this.f18530o = colorStateList;
        m10966d0();
    }

    /* renamed from: T */
    public void m10980T(int i) {
        if (i == this.f18524i) {
            return;
        }
        this.f18524i = i;
        m10966d0();
    }

    /* renamed from: U */
    public void m10979U(int i, int i2, int i3, int i4) {
        this.f18519d.set(i, i2, i3, i4);
        m10975Y();
    }

    /* renamed from: X */
    public void m10976X() {
        Drawable drawable = this.f18525j;
        Drawable m10952r = this.f18518c.isClickable() ? m10952r() : this.f18521f;
        this.f18525j = m10952r;
        if (drawable != m10952r) {
            m10972a0(m10952r);
        }
    }

    /* renamed from: Y */
    public void m10975Y() {
        int m10973a = (int) ((m10978V() || m10977W() ? m10973a() : 0.0f) - m10950t());
        MaterialCardView materialCardView = this.f18518c;
        Rect rect = this.f18519d;
        materialCardView.m11001m(rect.left + m10973a, rect.top + m10973a, rect.right + m10973a, rect.bottom + m10973a);
    }

    /* renamed from: Z */
    public void m10974Z() {
        this.f18520e.m17593Z(this.f18518c.getCardElevation());
    }

    /* renamed from: b0 */
    public void m10970b0() {
        if (!m10997C()) {
            this.f18518c.setBackgroundInternal(m10998B(this.f18520e));
        }
        this.f18518c.setForeground(m10998B(this.f18525j));
    }

    /* renamed from: d0 */
    void m10966d0() {
        this.f18521f.m17572k0(this.f18524i, this.f18530o);
    }

    /* renamed from: j */
    public void m10960j() {
        Drawable drawable = this.f18531p;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.f18531p.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.f18531p.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    /* renamed from: k */
    public C2630h m10959k() {
        return this.f18520e;
    }

    /* renamed from: l */
    public ColorStateList m10958l() {
        return this.f18520e.m17554x();
    }

    /* renamed from: m */
    public ColorStateList m10957m() {
        return this.f18521f.m17554x();
    }

    /* renamed from: n */
    public Drawable m10956n() {
        return this.f18526k;
    }

    /* renamed from: o */
    public int m10955o() {
        return this.f18522g;
    }

    /* renamed from: p */
    public int m10954p() {
        return this.f18523h;
    }

    /* renamed from: q */
    public ColorStateList m10953q() {
        return this.f18528m;
    }

    /* renamed from: s */
    public float m10951s() {
        return this.f18520e.m17610I();
    }

    /* renamed from: u */
    public float m10949u() {
        return this.f18520e.m17553y();
    }

    /* renamed from: v */
    public ColorStateList m10948v() {
        return this.f18527l;
    }

    /* renamed from: w */
    public C2638m m10947w() {
        return this.f18529n;
    }

    /* renamed from: x */
    public int m10946x() {
        ColorStateList colorStateList = this.f18530o;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    /* renamed from: y */
    public ColorStateList m10945y() {
        return this.f18530o;
    }

    /* renamed from: z */
    public int m10944z() {
        return this.f18524i;
    }
}
