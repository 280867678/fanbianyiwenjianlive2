package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.gz */
/* loaded from: classes5.dex */
public final class C1447gz extends e10<j10> implements AbstractC1412fz {
    public final AbstractC1481hz OooO0oo;

    public C1447gz(j10 j10Var, AbstractC1481hz hzVar) {
        super(j10Var);
        this.OooO0oo = hzVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1412fz
    public boolean OooO0O0(Throwable th) {
        return ((j10) this.OooO0oO).OooOo0(th);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1694nz
    public void OooOOo(Throwable th) {
        this.OooO0oo.OooO0o0((q10) this.OooO0oO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2015wv
    public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
        OooOOo(th);
        return C2122zs.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.c30
    public String toString() {
        return "ChildHandle[" + this.OooO0oo + ']';
    }
}
