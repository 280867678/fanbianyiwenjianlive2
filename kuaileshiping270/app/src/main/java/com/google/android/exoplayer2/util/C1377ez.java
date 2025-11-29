package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.ez */
/* loaded from: classes5.dex */
public final class C1377ez extends e10<c10> {
    public final C1267bz<?> OooO0oo;

    public C1377ez(c10 c10Var, C1267bz<?> bzVar) {
        super(c10Var);
        this.OooO0oo = bzVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1694nz
    public void OooOOo(Throwable th) {
        C1267bz<?> bzVar = this.OooO0oo;
        bzVar.OooOoo(bzVar.OooOOoo(this.OooO0oO));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2015wv
    public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
        OooOOo(th);
        return C2122zs.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.c30
    public String toString() {
        return "ChildContinuation[" + this.OooO0oo + ']';
    }
}
