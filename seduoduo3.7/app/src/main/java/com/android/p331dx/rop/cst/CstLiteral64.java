package com.android.p331dx.rop.cst;

/* renamed from: com.android.dx.rop.cst.CstLiteral64 */
/* loaded from: classes.dex */
public abstract class CstLiteral64 extends CstLiteralBits {

    /* renamed from: a */
    public final long f10802a;

    public CstLiteral64(long j) {
        this.f10802a = j;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public final boolean mo33768a() {
        return true;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        long j = ((CstLiteral64) constant).f10802a;
        long j2 = this.f10802a;
        if (j2 < j) {
            return -1;
        }
        return j2 > j ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        return obj != null && getClass() == obj.getClass() && this.f10802a == ((CstLiteral64) obj).f10802a;
    }

    public final int hashCode() {
        long j = this.f10802a;
        return ((int) j) ^ ((int) (j >> 32));
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: k */
    public final boolean mo33801k() {
        long j = this.f10802a;
        return ((long) ((int) j)) == j;
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: p */
    public final int mo33800p() {
        return (int) this.f10802a;
    }

    @Override // com.android.p331dx.rop.cst.CstLiteralBits
    /* renamed from: q */
    public final long mo33799q() {
        return this.f10802a;
    }
}
