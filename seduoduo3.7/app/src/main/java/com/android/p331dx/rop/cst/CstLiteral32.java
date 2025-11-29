package com.android.p331dx.rop.cst;

/* renamed from: com.android.dx.rop.cst.CstLiteral32 */
/* loaded from: classes.dex */
public abstract class CstLiteral32 extends CstLiteralBits {

    /* renamed from: a */
    public final int f10801a;

    public CstLiteral32(int i) {
        this.f10801a = i;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public final boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        int i = ((CstLiteral32) constant).f10801a;
        int i2 = this.f10801a;
        if (i2 < i) {
            return -1;
        }
        return i2 > i ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        return obj != null && getClass() == obj.getClass() && this.f10801a == ((CstLiteral32) obj).f10801a;
    }

    public final int hashCode() {
        return this.f10801a;
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: k */
    public final boolean mo33801k() {
        return true;
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: p */
    public final int mo33800p() {
        return this.f10801a;
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: q */
    public final long mo33799q() {
        return this.f10801a;
    }
}
