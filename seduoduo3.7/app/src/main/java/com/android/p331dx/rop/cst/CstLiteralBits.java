package com.android.p331dx.rop.cst;

/* renamed from: com.android.dx.rop.cst.CstLiteralBits */
/* loaded from: classes.dex */
public abstract class CstLiteralBits extends TypedConstant {
    /* renamed from: i */
    public boolean m33803i() {
        if (!mo33801k()) {
            return false;
        }
        int p = mo33800p();
        return ((short) p) == p;
    }

    /* renamed from: j */
    public boolean m33802j() {
        if (!mo33801k()) {
            return false;
        }
        int p = mo33800p();
        return ((byte) p) == p;
    }

    /* renamed from: k */
    public abstract boolean mo33801k();

    /* renamed from: p */
    public abstract int mo33800p();

    /* renamed from: q */
    public abstract long mo33799q();
}
