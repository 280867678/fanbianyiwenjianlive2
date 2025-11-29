package p006b.p007a.p010l.p011a;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import p006b.p007a.p010l.p011a.C0891b;

@SuppressLint({"RestrictedAPI"})
/* renamed from: b.a.l.a.d */
/* loaded from: classes.dex */
class C0896d extends C0891b {

    /* renamed from: m */
    private C0897a f4729m;

    /* renamed from: n */
    private boolean f4730n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.d$a */
    /* loaded from: classes.dex */
    public static class C0897a extends C0891b.AbstractC0894c {

        /* renamed from: J */
        int[][] f4731J;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0897a(C0897a c0897a, C0896d c0896d, Resources resources) {
            super(c0897a, c0896d, resources);
            if (c0897a != null) {
                this.f4731J = c0897a.f4731J;
            } else {
                this.f4731J = new int[m23744f()];
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: A */
        public int m23720A(int[] iArr) {
            int[][] iArr2 = this.f4731J;
            int m23742h = m23742h();
            for (int i = 0; i < m23742h; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C0896d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C0896d(this, resources);
        }

        @Override // p006b.p007a.p010l.p011a.C0891b.AbstractC0894c
        /* renamed from: o */
        public void mo23719o(int i, int i2) {
            super.mo23719o(i, i2);
            int[][] iArr = new int[i2];
            System.arraycopy(this.f4731J, 0, iArr, 0, i);
            this.f4731J = iArr;
        }

        @Override // p006b.p007a.p010l.p011a.C0891b.AbstractC0894c
        /* renamed from: r */
        void mo23718r() {
            int[][] iArr = this.f4731J;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.f4731J;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.f4731J = iArr2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: z */
        public int m23717z(int[] iArr, Drawable drawable) {
            int m23749a = m23749a(drawable);
            this.f4731J[m23749a] = iArr;
            return m23749a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0896d(C0897a c0897a) {
        if (c0897a != null) {
            mo23723h(c0897a);
        }
    }

    C0896d(C0897a c0897a, Resources resources) {
        mo23723h(new C0897a(c0897a, this, resources));
        onStateChange(getState());
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0891b
    /* renamed from: h */
    public void mo23723h(C0891b.AbstractC0894c abstractC0894c) {
        super.mo23723h(abstractC0894c);
        if (abstractC0894c instanceof C0897a) {
            this.f4729m = (C0897a) abstractC0894c;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0891b
    /* renamed from: j */
    public C0897a mo23724b() {
        return new C0897a(this.f4729m, this, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int[] m23721k(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i3 = i + 1;
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
                i = i3;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4730n && super.mutate() == this) {
            this.f4729m.mo23718r();
            this.f4730n = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p007a.p010l.p011a.C0891b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int m23720A = this.f4729m.m23720A(iArr);
        if (m23720A < 0) {
            m23720A = this.f4729m.m23720A(StateSet.WILD_CARD);
        }
        return m23753g(m23720A) || onStateChange;
    }
}
