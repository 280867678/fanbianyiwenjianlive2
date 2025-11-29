package p006b.p007a.p010l.p011a;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import p006b.p007a.p010l.p011a.C0883b;

@SuppressLint({"RestrictedAPI"})
/* renamed from: b.a.l.a.d */
/* loaded from: classes.dex */
class C0888d extends C0883b {

    /* renamed from: m */
    private C0889a f4744m;

    /* renamed from: n */
    private boolean f4745n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.d$a */
    /* loaded from: classes.dex */
    public static class C0889a extends C0883b.AbstractC0886c {

        /* renamed from: J */
        int[][] f4746J;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0889a(C0889a c0889a, C0888d c0888d, Resources resources) {
            super(c0889a, c0888d, resources);
            if (c0889a != null) {
                this.f4746J = c0889a.f4746J;
            } else {
                this.f4746J = new int[m22699f()];
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: A */
        public int m22675A(int[] iArr) {
            int[][] iArr2 = this.f4746J;
            int m22697h = m22697h();
            for (int i = 0; i < m22697h; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C0888d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C0888d(this, resources);
        }

        @Override // p006b.p007a.p010l.p011a.C0883b.AbstractC0886c
        /* renamed from: o */
        public void mo22674o(int i, int i2) {
            super.mo22674o(i, i2);
            int[][] iArr = new int[i2];
            System.arraycopy(this.f4746J, 0, iArr, 0, i);
            this.f4746J = iArr;
        }

        @Override // p006b.p007a.p010l.p011a.C0883b.AbstractC0886c
        /* renamed from: r */
        void mo22673r() {
            int[][] iArr = this.f4746J;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.f4746J;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.f4746J = iArr2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: z */
        public int m22672z(int[] iArr, Drawable drawable) {
            int m22704a = m22704a(drawable);
            this.f4746J[m22704a] = iArr;
            return m22704a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0888d(C0889a c0889a) {
        if (c0889a != null) {
            mo22678h(c0889a);
        }
    }

    C0888d(C0889a c0889a, Resources resources) {
        mo22678h(new C0889a(c0889a, this, resources));
        onStateChange(getState());
    }

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0883b
    /* renamed from: h */
    public void mo22678h(C0883b.AbstractC0886c abstractC0886c) {
        super.mo22678h(abstractC0886c);
        if (abstractC0886c instanceof C0889a) {
            this.f4744m = (C0889a) abstractC0886c;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0883b
    /* renamed from: j */
    public C0889a mo22679b() {
        return new C0889a(this.f4744m, this, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int[] m22676k(AttributeSet attributeSet) {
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

    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4745n && super.mutate() == this) {
            this.f4744m.mo22673r();
            this.f4745n = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p007a.p010l.p011a.C0883b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int m22675A = this.f4744m.m22675A(iArr);
        if (m22675A < 0) {
            m22675A = this.f4744m.m22675A(StateSet.WILD_CARD);
        }
        return m22708g(m22675A) || onStateChange;
    }
}
