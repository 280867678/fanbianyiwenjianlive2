package p006b.p007a.p010l.p011a;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import p006b.p007a.p010l.p011a.C0865b;

@SuppressLint({"RestrictedAPI"})
/* renamed from: b.a.l.a.d */
/* loaded from: classes.dex */
class C0870d extends C0865b {

    /* renamed from: m */
    private C0871a f4738m;

    /* renamed from: n */
    private boolean f4739n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.a.l.a.d$a */
    /* loaded from: classes.dex */
    public static class C0871a extends C0865b.AbstractC0868c {

        /* renamed from: J */
        int[][] f4740J;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0871a(C0871a c0871a, C0870d c0870d, Resources resources) {
            super(c0871a, c0870d, resources);
            if (c0871a != null) {
                this.f4740J = c0871a.f4740J;
            } else {
                this.f4740J = new int[mo5096f()];
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: A */
        public int mo5145A(int[] iArr) {
            int[][] iArr2 = this.f4740J;
            int mo5099h = mo5099h();
            for (int i = 0; i < mo5099h; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C0870d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C0870d(this, resources);
        }

        @Override // p006b.p007a.p010l.p011a.C0865b.AbstractC0868c
        /* renamed from: o */
        public void mo5106o(int i, int i2) {
            super.mo5106o(i, i2);
            int[][] iArr = new int[i2];
            System.arraycopy(this.f4740J, 0, iArr, 0, i);
            this.f4740J = iArr;
        }

        @Override // p006b.p007a.p010l.p011a.C0865b.AbstractC0868c
        /* renamed from: r */
        void mo5072r() {
            int[][] iArr = this.f4740J;
            int[][] iArr2 = new int[iArr.length];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.f4740J;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.f4740J = iArr2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: z */
        public int mo5146z(int[] iArr, Drawable drawable) {
            int mo5091a = mo5091a(drawable);
            this.f4740J[mo5091a] = iArr;
            return mo5091a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0870d(C0871a c0871a) {
        if (c0871a != null) {
            mo5041h(c0871a);
        }
    }

    C0870d(C0871a c0871a, Resources resources) {
        mo5041h(new C0871a(c0871a, this, resources));
        onStateChange(getState());
    }

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0865b
    /* renamed from: h */
    public void mo5041h(C0865b.AbstractC0868c abstractC0868c) {
        super.mo5041h(abstractC0868c);
        if (abstractC0868c instanceof C0871a) {
            this.f4738m = (C0871a) abstractC0868c;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p007a.p010l.p011a.C0865b
    /* renamed from: j */
    public C0871a mo5027b() {
        return new C0871a(this.f4738m, this, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int[] mo5144k(AttributeSet attributeSet) {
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

    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f4739n && super.mutate() == this) {
            this.f4738m.mo5072r();
            this.f4739n = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p006b.p007a.p010l.p011a.C0865b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        int mo5145A = this.f4738m.mo5145A(iArr);
        if (mo5145A < 0) {
            mo5145A = this.f4738m.mo5145A(StateSet.WILD_CARD);
        }
        return mo5080g(mo5145A) || onStateChange;
    }
}
